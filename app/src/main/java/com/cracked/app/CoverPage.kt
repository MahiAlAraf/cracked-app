package com.cracked.app

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.net.URLEncoder

data class CoverInfo(
    val institution: String,
    val faculty: String,
    val subject: String,
    val topic: String,
    val coverage: String,
    val studentName: String,
    val studentId: String,
    val submittedTo: String,
    val date: String
)

class LogoResult(val bitmap: Bitmap, val matchedName: String)

/** Looks up an institution's official logo through Wikidata and Wikimedia Commons. */
object LogoFinder {
    private const val UA = "CrackedApp/1.0 (personal study app)"
    private val schoolWords = listOf("universit", "college", "school", "institute", "academy", "polytechnic")

    suspend fun find(name: String): LogoResult? = withContext(Dispatchers.IO) {
        val q = URLEncoder.encode(name.trim(), "UTF-8")
        val searchUrl = "https://www.wikidata.org/w/api.php?action=wbsearchentities&search=$q" +
            "&language=en&uselang=en&type=item&limit=7&format=json"
        val (code, body) = Http.send("GET", searchUrl, mapOf("User-Agent" to UA), null)
        if (code !in 200..299) return@withContext null
        val results = JSONObject(body).optJSONArray("search") ?: return@withContext null
        val candidates = (0 until results.length()).map { results.getJSONObject(it) }
        // Entries described as a university, college or school come first.
        val ordered = candidates.sortedByDescending { r ->
            val d = r.optString("description", "").lowercase()
            if (schoolWords.any { d.contains(it) }) 1 else 0
        }
        for (r in ordered) {
            val id = r.getString("id")
            val claimsUrl = "https://www.wikidata.org/w/api.php?action=wbgetclaims&entity=$id&property=P154&format=json"
            val (c2, b2) = Http.send("GET", claimsUrl, mapOf("User-Agent" to UA), null)
            if (c2 !in 200..299) continue
            val arr = JSONObject(b2).optJSONObject("claims")?.optJSONArray("P154") ?: continue
            if (arr.length() == 0) continue
            val file = arr.getJSONObject(0).optJSONObject("mainsnak")
                ?.optJSONObject("datavalue")?.optString("value") ?: continue
            val fileUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/" +
                URLEncoder.encode(file, "UTF-8").replace("+", "%20") + "?width=500"
            val bytes = HttpBytes.get(fileUrl) ?: continue
            val bmp = BitmapFactory.decodeByteArray(bytes, 0, bytes.size) ?: continue
            return@withContext LogoResult(bmp, r.optString("label", name))
        }
        null
    }
}

/** A4 portrait cover page: double frame, logo, institution, type of work, topic, student and date. */
object CoverRender {
    const val W = 595
    const val H = 842

    private fun paint(size: Float, face: Typeface, spacing: Float = 0f, color: Int = Color.BLACK): Paint =
        Paint(Paint.ANTI_ALIAS_FLAG).apply {
            textSize = size
            typeface = face
            letterSpacing = spacing
            this.color = color
            textAlign = Paint.Align.CENTER
        }

    fun draw(canvas: Canvas, info: CoverInfo, logo: Bitmap?, template: String = "classic") {
        if (template == "classic") drawClassic(canvas, info, logo) else CoverTemplates.draw(canvas, template, info, logo)
    }

    fun drawClassic(canvas: Canvas, info: CoverInfo, logo: Bitmap?) {
        val cx = W / 2f
        canvas.drawColor(Color.WHITE)

        val frame = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = Color.BLACK
            strokeWidth = 2.5f
        }
        canvas.drawRect(26f, 26f, W - 26f, H - 26f, frame)
        frame.strokeWidth = 0.8f
        canvas.drawRect(34f, 34f, W - 34f, H - 34f, frame)

        val serif = Fonts.timesRegular
        val serifBold = Fonts.timesBold
        val serifItalic = Fonts.timesItalic
        val sans = Fonts.heading

        var y = 70f
        if (logo != null) {
            val box = 130f
            val ratio = logo.width.toFloat() / logo.height.toFloat()
            val w = if (ratio >= 1f) box else box * ratio
            val h = if (ratio >= 1f) box / ratio else box
            val dest = RectF(cx - w / 2, y, cx + w / 2, y + h)
            canvas.drawBitmap(logo, null, dest, Paint(Paint.FILTER_BITMAP_FLAG or Paint.ANTI_ALIAS_FLAG))
            y += h + 26f
        } else {
            y += 20f
        }

        val instPaint = paint(22f, serifBold, 0.05f)
        for (line in CertRender.wrapLines(info.institution.uppercase(), instPaint, 470f).take(3)) {
            canvas.drawText(line, cx, y, instPaint)
            y += 28f
        }
        if (info.faculty.isNotBlank()) {
            y += 4f
            val facPaint = paint(15f, serif)
            for (line in CertRender.wrapLines(info.faculty, facPaint, 470f).take(2)) {
                canvas.drawText(line, cx, y, facPaint)
                y += 20f
            }
        }

        y += 18f
        val rule = Paint().apply { color = Color.BLACK; strokeWidth = 1f }
        canvas.drawLine(cx - 60f, y, cx + 60f, y, rule)

        y = maxOf(y + 80f, 360f)
        canvas.drawText(info.coverage.uppercase(), cx, y, paint(34f, serif, 0.2f))
        y += 46f

        if (info.topic.isNotBlank()) {
            canvas.drawText("TOPIC", cx, y, paint(10f, sans, 0.4f, Color.GRAY))
            y += 24f
            val topicPaint = paint(21f, serifItalic)
            for (line in CertRender.wrapLines(info.topic, topicPaint, 440f).take(4)) {
                canvas.drawText(line, cx, y, topicPaint)
                y += 28f
            }
        }
        if (info.subject.isNotBlank()) {
            y += 14f
            canvas.drawText("COURSE / SUBJECT", cx, y, paint(10f, sans, 0.4f, Color.GRAY))
            y += 22f
            val subPaint = paint(16f, serif)
            for (line in CertRender.wrapLines(info.subject, subPaint, 440f).take(2)) {
                canvas.drawText(line, cx, y, subPaint)
                y += 22f
            }
        }

        val left = paint(10f, sans, 0.4f, Color.GRAY).apply { textAlign = Paint.Align.LEFT }
        val body = paint(14f, serif).apply { textAlign = Paint.Align.LEFT }
        val by = 650f
        canvas.drawText("SUBMITTED BY", 70f, by, left)
        var ly = by + 22f
        canvas.drawText(info.studentName, 70f, ly, body)
        if (info.studentId.isNotBlank()) {
            ly += 20f
            canvas.drawText("ID: ${info.studentId}", 70f, ly, body)
        }
        if (info.submittedTo.isNotBlank()) {
            canvas.drawText("SUBMITTED TO", 330f, by, left)
            var ry = by + 22f
            for (line in CertRender.wrapLines(info.submittedTo, body, 200f).take(3)) {
                canvas.drawText(line, 330f, ry, body)
                ry += 20f
            }
        }
        canvas.drawText("Date: ${info.date}", cx, 782f, paint(13f, serif))
    }

    fun bitmap(info: CoverInfo, logo: Bitmap?, scale: Float, template: String = "classic"): Bitmap {
        val bmp = Bitmap.createBitmap((W * scale).toInt(), (H * scale).toInt(), Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        canvas.scale(scale, scale)
        draw(canvas, info, logo, template)
        return bmp
    }

    private fun pngBytes(bmp: Bitmap): ByteArray {
        val out = ByteArrayOutputStream()
        bmp.compress(Bitmap.CompressFormat.PNG, 100, out)
        return out.toByteArray()
    }

    /** format: "DOCS", "IMAGE" or "PDF". */
    fun file(info: CoverInfo, logo: Bitmap?, format: String, template: String = "classic"): OutFile {
        val base = "Cover_Page_" + info.coverage.replace(" ", "_")
        return when (format) {
            "DOCS" -> {
                val bytes = if (template == "classic") {
                    CoverDocx.build(info, logo?.let { pngBytes(it) }, logo?.let { Pair(it.width, it.height) })
                } else {
                    // The designed pages are pictures, so the Word file holds the page as a full-page image.
                    val page = bitmap(info, logo, 3f, template)
                    val png = pngBytes(page)
                    page.recycle()
                    CoverDocx.buildImagePage(png)
                }
                OutFile("$base.docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", bytes)
            }
            "PDF" -> {
                val doc = PdfDocument()
                val page = doc.startPage(PdfDocument.PageInfo.Builder(W, H, 1).create())
                draw(page.canvas, info, logo, template)
                doc.finishPage(page)
                val out = ByteArrayOutputStream()
                doc.writeTo(out)
                doc.close()
                OutFile("$base.pdf", "application/pdf", out.toByteArray())
            }
            else -> {
                val bmp = bitmap(info, logo, 3f, template)
                val bytes = pngBytes(bmp)
                bmp.recycle()
                OutFile("$base.png", "image/png", bytes)
            }
        }
    }
}

/** Editable Word version of the cover page (real text, so the student can adjust it). */
object CoverDocx {
    /** A Word file whose single page is one full-page picture (used by the designed templates). */
    fun buildImagePage(png: ByteArray): ByteArray {
        val cx = 7560310L
        val cy = 10692130L
        val body = "<w:p><w:pPr><w:spacing w:before=\"0\" w:after=\"0\"/></w:pPr><w:r><w:drawing>" +
            "<wp:inline distT=\"0\" distB=\"0\" distL=\"0\" distR=\"0\"><wp:extent cx=\"$cx\" cy=\"$cy\"/>" +
            "<wp:docPr id=\"1\" name=\"Cover\"/>" +
            "<a:graphic xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\">" +
            "<a:graphicData uri=\"http://schemas.openxmlformats.org/drawingml/2006/picture\">" +
            "<pic:pic xmlns:pic=\"http://schemas.openxmlformats.org/drawingml/2006/picture\">" +
            "<pic:nvPicPr><pic:cNvPr id=\"1\" name=\"cover.png\"/><pic:cNvPicPr/></pic:nvPicPr>" +
            "<pic:blipFill><a:blip r:embed=\"rId1\"/><a:stretch><a:fillRect/></a:stretch></pic:blipFill>" +
            "<pic:spPr><a:xfrm><a:off x=\"0\" y=\"0\"/><a:ext cx=\"$cx\" cy=\"$cy\"/></a:xfrm>" +
            "<a:prstGeom prst=\"rect\"><a:avLst/></a:prstGeom></pic:spPr></pic:pic>" +
            "</a:graphicData></a:graphic></wp:inline></w:drawing></w:r></w:p>"
        val document = Office.XML +
            "<w:document xmlns:w=\"http://schemas.openxmlformats.org/wordprocessingml/2006/main\" " +
            "xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" " +
            "xmlns:wp=\"http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing\">" +
            "<w:body>$body<w:sectPr><w:pgSz w:w=\"11906\" w:h=\"16838\"/>" +
            "<w:pgMar w:top=\"0\" w:right=\"0\" w:bottom=\"0\" w:left=\"0\" w:header=\"0\" w:footer=\"0\" w:gutter=\"0\"/>" +
            "</w:sectPr></w:body></w:document>"
        val contentTypes = Office.XML +
            "<Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\">" +
            "<Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/>" +
            "<Default Extension=\"xml\" ContentType=\"application/xml\"/>" +
            "<Default Extension=\"png\" ContentType=\"image/png\"/>" +
            "<Override PartName=\"/word/document.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml\"/>" +
            "</Types>"
        val rootRels = Office.XML +
            "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">" +
            "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"word/document.xml\"/>" +
            "</Relationships>"
        val docRels = Office.XML +
            "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">" +
            "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/image\" Target=\"media/cover.png\"/>" +
            "</Relationships>"
        return Office.zip(
            listOf(
                "[Content_Types].xml" to contentTypes.toByteArray(Charsets.UTF_8),
                "_rels/.rels" to rootRels.toByteArray(Charsets.UTF_8),
                "word/document.xml" to document.toByteArray(Charsets.UTF_8),
                "word/_rels/document.xml.rels" to docRels.toByteArray(Charsets.UTF_8),
                "word/media/cover.png" to png
            )
        )
    }

    private fun para(
        text: String,
        sizePt: Int,
        bold: Boolean = false,
        italic: Boolean = false,
        align: String = "center",
        afterPt: Int = 6,
        letterSpacing: Int = 0
    ): String {
        val rpr = StringBuilder("<w:rFonts w:ascii=\"Times New Roman\" w:hAnsi=\"Times New Roman\" w:cs=\"Nirmala UI\" w:eastAsia=\"Nirmala UI\"/>")
        if (bold) rpr.append("<w:b/>")
        if (italic) rpr.append("<w:i/>")
        if (letterSpacing != 0) rpr.append("<w:spacing w:val=\"$letterSpacing\"/>")
        rpr.append("<w:sz w:val=\"${sizePt * 2}\"/><w:szCs w:val=\"${sizePt * 2}\"/><w:lang w:val=\"en-US\" w:bidi=\"bn-BD\"/>")
        return "<w:p><w:pPr><w:jc w:val=\"$align\"/><w:spacing w:before=\"0\" w:after=\"${afterPt * 20}\"/></w:pPr>" +
            "<w:r><w:rPr>$rpr</w:rPr><w:t xml:space=\"preserve\">${Office.esc(text)}</w:t></w:r></w:p>"
    }

    private fun blank(afterPt: Int) = para("", 10, afterPt = afterPt)

    fun build(info: CoverInfo, logoPng: ByteArray?, logoSize: Pair<Int, Int>?): ByteArray {
        val body = StringBuilder()
        body.append(blank(20))
        if (logoPng != null && logoSize != null) {
            val box = 1_250_000L
            val ratio = logoSize.first.toDouble() / logoSize.second.toDouble()
            val cx = if (ratio >= 1.0) box else (box * ratio).toLong()
            val cy = if (ratio >= 1.0) (box / ratio).toLong() else box
            body.append(
                "<w:p><w:pPr><w:jc w:val=\"center\"/><w:spacing w:before=\"0\" w:after=\"240\"/></w:pPr><w:r><w:drawing>" +
                    "<wp:inline distT=\"0\" distB=\"0\" distL=\"0\" distR=\"0\"><wp:extent cx=\"$cx\" cy=\"$cy\"/>" +
                    "<wp:docPr id=\"1\" name=\"Logo\"/>" +
                    "<a:graphic xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\">" +
                    "<a:graphicData uri=\"http://schemas.openxmlformats.org/drawingml/2006/picture\">" +
                    "<pic:pic xmlns:pic=\"http://schemas.openxmlformats.org/drawingml/2006/picture\">" +
                    "<pic:nvPicPr><pic:cNvPr id=\"1\" name=\"logo.png\"/><pic:cNvPicPr/></pic:nvPicPr>" +
                    "<pic:blipFill><a:blip r:embed=\"rId1\"/><a:stretch><a:fillRect/></a:stretch></pic:blipFill>" +
                    "<pic:spPr><a:xfrm><a:off x=\"0\" y=\"0\"/><a:ext cx=\"$cx\" cy=\"$cy\"/></a:xfrm>" +
                    "<a:prstGeom prst=\"rect\"><a:avLst/></a:prstGeom></pic:spPr></pic:pic>" +
                    "</a:graphicData></a:graphic></wp:inline></w:drawing></w:r></w:p>"
            )
        }
        body.append(para(info.institution.uppercase(), 20, bold = true, afterPt = 4))
        if (info.faculty.isNotBlank()) body.append(para(info.faculty, 14, afterPt = 4))
        body.append(blank(60))
        body.append(para(info.coverage.uppercase(), 30, afterPt = 24, letterSpacing = 40))
        if (info.topic.isNotBlank()) {
            body.append(para("TOPIC", 9, bold = true, afterPt = 2, letterSpacing = 30))
            body.append(para(info.topic, 20, italic = true, afterPt = 14))
        }
        if (info.subject.isNotBlank()) {
            body.append(para("COURSE / SUBJECT", 9, bold = true, afterPt = 2, letterSpacing = 30))
            body.append(para(info.subject, 15, afterPt = 14))
        }
        body.append(blank(70))
        body.append(para("SUBMITTED BY", 9, bold = true, align = "left", afterPt = 2, letterSpacing = 30))
        body.append(para(info.studentName, 14, align = "left", afterPt = 2))
        if (info.studentId.isNotBlank()) body.append(para("ID: ${info.studentId}", 14, align = "left", afterPt = 12))
        if (info.submittedTo.isNotBlank()) {
            body.append(para("SUBMITTED TO", 9, bold = true, align = "left", afterPt = 2, letterSpacing = 30))
            body.append(para(info.submittedTo, 14, align = "left", afterPt = 12))
        }
        body.append(para("Date: ${info.date}", 13, afterPt = 0))

        val border = "w:val=\"single\" w:sz=\"18\" w:space=\"24\" w:color=\"000000\""
        val document = Office.XML +
            "<w:document xmlns:w=\"http://schemas.openxmlformats.org/wordprocessingml/2006/main\" " +
            "xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" " +
            "xmlns:wp=\"http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing\">" +
            "<w:body>$body<w:sectPr><w:pgSz w:w=\"11906\" w:h=\"16838\"/>" +
            "<w:pgMar w:top=\"1134\" w:right=\"1134\" w:bottom=\"1134\" w:left=\"1134\" w:header=\"0\" w:footer=\"0\" w:gutter=\"0\"/>" +
            "<w:pgBorders w:offsetFrom=\"page\"><w:top $border/><w:left $border/><w:bottom $border/><w:right $border/></w:pgBorders>" +
            "</w:sectPr></w:body></w:document>"
        val contentTypes = Office.XML +
            "<Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\">" +
            "<Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/>" +
            "<Default Extension=\"xml\" ContentType=\"application/xml\"/>" +
            "<Default Extension=\"png\" ContentType=\"image/png\"/>" +
            "<Override PartName=\"/word/document.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml\"/>" +
            "</Types>"
        val rootRels = Office.XML +
            "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">" +
            "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"word/document.xml\"/>" +
            "</Relationships>"
        val imageRel = if (logoPng != null) {
            "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/image\" Target=\"media/logo.png\"/>"
        } else {
            ""
        }
        val docRels = Office.XML +
            "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">$imageRel</Relationships>"

        val entries = mutableListOf<Pair<String, ByteArray>>()
        entries.add("[Content_Types].xml" to contentTypes.toByteArray(Charsets.UTF_8))
        entries.add("_rels/.rels" to rootRels.toByteArray(Charsets.UTF_8))
        entries.add("word/document.xml" to document.toByteArray(Charsets.UTF_8))
        entries.add("word/_rels/document.xml.rels" to docRels.toByteArray(Charsets.UTF_8))
        if (logoPng != null) entries.add("word/media/logo.png" to logoPng)
        return Office.zip(entries)
    }
}
