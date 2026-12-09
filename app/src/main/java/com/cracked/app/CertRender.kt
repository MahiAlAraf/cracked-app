package com.cracked.app

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import java.io.ByteArrayOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

/**
 * Certificate of completion, 842 x 595 points (A4 landscape).
 * Light sheet with a navy and gold ribbon, a navy corner, a script name and a gold seal.
 * The certificate is always written in English, whatever language the app interface is set to.
 */
object CertRender {
    const val W = 842
    const val H = 595

    private val SHEET = Color.parseColor("#FFF4F5F8")
    private val FRAME = Color.parseColor("#FFC7CAD6")
    private val NAVY = Color.parseColor("#FF12294D")
    private val GOLD = Color.parseColor("#FFF2A71B")
    private val YELLOW = Color.parseColor("#FFF5B724")
    private val CYAN = Color.parseColor("#FF1FA3D8")
    private val INK = Color.parseColor("#FF1C1C1C")
    private val GREY = Color.parseColor("#FF5A5F6B")
    private val BLUE_INK = Color.parseColor("#FF2B5AA8")

    fun newId(): String = "CR-" + UUID.randomUUID().toString().replace("-", "").take(8).uppercase()

    private fun paint(size: Float, color: Int, face: Typeface, spacing: Float = 0f, align: Paint.Align = Paint.Align.LEFT): Paint =
        Paint(Paint.ANTI_ALIAS_FLAG).apply {
            textSize = size
            this.color = color
            typeface = face
            letterSpacing = spacing
            textAlign = align
        }

    private fun fill(color: Int): Paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        this.color = color
    }

    private fun poly(canvas: Canvas, color: Int, vararg pts: Float) {
        val path = Path()
        path.moveTo(pts[0], pts[1])
        var i = 2
        while (i < pts.size) {
            path.lineTo(pts[i], pts[i + 1])
            i += 2
        }
        path.close()
        canvas.drawPath(path, fill(color))
    }

    private fun star(canvas: Canvas, cx: Float, cy: Float, r: Float, color: Int) {
        val path = Path()
        for (k in 0 until 10) {
            val ang = Math.PI / 5 * k - Math.PI / 2
            val rad = if (k % 2 == 0) r else r * 0.42f
            val x = cx + (rad * Math.cos(ang)).toFloat()
            val y = cy + (rad * Math.sin(ang)).toFloat()
            if (k == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
        canvas.drawPath(path, fill(color))
    }

    internal fun wrapLines(text: String, p: Paint, maxW: Float): List<String> {
        val out = mutableListOf<String>()
        var cur = ""
        for (word in text.split(" ")) {
            val trial = if (cur.isEmpty()) word else "$cur $word"
            if (p.measureText(trial) <= maxW) {
                cur = trial
            } else {
                out.add(cur)
                cur = word
            }
        }
        if (cur.isNotEmpty()) out.add(cur)
        return out
    }

    fun draw(canvas: Canvas, c: Certificate) {
        canvas.drawColor(SHEET)

        // Thin frame.
        val frame = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = FRAME
            strokeWidth = 1.4f
        }
        canvas.drawRect(22f, 22f, W - 22f, H - 22f, frame)

        // Top-left corner: navy block edged with yellow and cyan.
        poly(canvas, CYAN, 0f, 0f, 168f, 0f, 0f, 96f)
        poly(canvas, YELLOW, 0f, 0f, 156f, 0f, 0f, 88f)
        poly(canvas, NAVY, 0f, 0f, 138f, 0f, 0f, 78f)

        // Gold corner brackets, bottom left and bottom right.
        val bracket = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = GOLD
            strokeWidth = 4f
            strokeCap = Paint.Cap.SQUARE
        }
        canvas.drawLine(22f, H - 22f, 22f, H - 58f, bracket)
        canvas.drawLine(22f, H - 22f, 58f, H - 22f, bracket)
        canvas.drawLine(W - 22f, H - 22f, W - 22f, H - 58f, bracket)
        canvas.drawLine(W - 22f, H - 22f, W - 58f, H - 22f, bracket)

        // Right ribbon with gold edge lines.
        val rx1 = W - 172f
        val rx2 = W - 98f
        val sealX = (rx1 + rx2) / 2f
        val sealY = H - 128f
        canvas.drawRect(rx1, 0f, rx2, sealY, fill(NAVY))
        val edge = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = GOLD; strokeWidth = 1.6f }
        canvas.drawLine(rx1 + 7f, 0f, rx1 + 7f, sealY, edge)
        canvas.drawLine(rx2 - 7f, 0f, rx2 - 7f, sealY, edge)
        // Ribbon tails under the seal.
        poly(canvas, NAVY, sealX - 30f, sealY + 20f, sealX - 4f, sealY + 20f, sealX - 4f, H - 6f, sealX - 17f, H - 24f, sealX - 30f, H - 6f)
        poly(canvas, NAVY, sealX + 4f, sealY + 20f, sealX + 30f, sealY + 20f, sealX + 30f, H - 6f, sealX + 17f, H - 24f, sealX + 4f, H - 6f)

        // Gold seal.
        val gold = fill(GOLD)
        for (k in 0 until 28) {
            val ang = Math.PI * 2 / 28 * k
            canvas.drawCircle(sealX + (47 * Math.cos(ang)).toFloat(), sealY + (47 * Math.sin(ang)).toFloat(), 6.5f, gold)
        }
        canvas.drawCircle(sealX, sealY, 46f, gold)
        canvas.drawCircle(sealX, sealY, 35f, fill(NAVY))
        val ring = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = GOLD
            strokeWidth = 1.8f
        }
        canvas.drawCircle(sealX, sealY, 31f, ring)
        star(canvas, sealX, sealY - 15f, 6.5f, GOLD)
        canvas.drawText("CRACKED", sealX, sealY + 6f, paint(9.5f, Color.WHITE, Fonts.poppinsBold, 0.08f, Paint.Align.CENTER))
        canvas.drawText("VERIFIED", sealX, sealY + 19f, paint(6.5f, GOLD, Fonts.poppinsMedium, 0.25f, Paint.Align.CENTER))

        // Faint "verified" stamp behind the text.
        canvas.save()
        canvas.rotate(-16f, 380f, 452f)
        val stamp = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = Color.parseColor("#33789BB5")
            strokeWidth = 3f
        }
        canvas.drawCircle(380f, 452f, 52f, stamp)
        canvas.drawCircle(380f, 452f, 44f, stamp.apply { strokeWidth = 1.2f })
        canvas.drawText("VERIFIED", 380f, 462f, paint(26f, Color.parseColor("#33789BB5"), Fonts.poppinsBold, 0.05f, Paint.Align.CENTER))
        canvas.restore()

        val left = 64f

        // Heading: small caps line over a large serif word, as in the reference.
        canvas.drawText("CERTIFICATE OF", left, 118f, paint(22f, GREY, Fonts.timesRegular, 0.04f))
        canvas.drawText("COMPLETION", left, 174f, paint(54f, INK, Fonts.timesRegular, 0.01f))

        // Recipient in blue script on a dotted line.
        val namePaint = paint(52f, BLUE_INK, Fonts.script)
        while (namePaint.measureText(c.holder) > 500f && namePaint.textSize > 20f) {
            namePaint.textSize = namePaint.textSize - 2f
        }
        canvas.drawText(c.holder, left, 238f, namePaint)
        val dots = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#FF9AA0AE")
            strokeWidth = 1.4f
            style = Paint.Style.STROKE
            pathEffect = DashPathEffect(floatArrayOf(2f, 4f), 0f)
        }
        canvas.drawLine(left, 262f, left + 520f, 262f, dots)
        canvas.drawText(c.email, left, 280f, paint(10f, GREY, Fonts.poppinsRegular))

        canvas.drawText("has successfully completed the course:", left, 314f, paint(13.5f, GREY, Fonts.poppinsRegular))
        val coursePaint = paint(23f, INK, Fonts.poppinsMedium, 0.02f)
        val courseText = c.courseName.replace("My Syllabus", "Custom Syllabus").uppercase()
        while (coursePaint.measureText(courseText) > 520f && coursePaint.textSize > 12f) {
            coursePaint.textSize = coursePaint.textSize - 1f
        }
        canvas.drawText(courseText, left, 348f, coursePaint)
        canvas.drawText(
            "Final examination score: ${c.scorePercent}%",
            left, 372f, paint(12.5f, BLUE_INK, Fonts.poppinsMedium)
        )

        val citePaint = paint(11.5f, GREY, Fonts.poppinsRegular)
        var y = 398f
        for (line in wrapLines(c.citation.replace("My Syllabus", "Custom Syllabus"), citePaint, 500f).take(3)) {
            canvas.drawText(line, left, y, citePaint)
            y += 17f
        }

        // Footer: date and code on the left, signature on the right.
        val date = SimpleDateFormat("d MMMM yyyy", Locale.ENGLISH).format(Date(c.issuedMillis))
        val small = paint(11f, GREY, Fonts.poppinsRegular)
        canvas.drawText("Date: $date", left, H - 62f, small)
        canvas.drawText("Certificate Code: ${c.id}", left, H - 44f, small)

        val sigX = 470f
        canvas.drawText("Cracked", sigX, H - 70f, paint(34f, INK, Fonts.script))
        val sigLine = Paint().apply { color = Color.parseColor("#FF9AA0AE"); strokeWidth = 1f }
        canvas.drawLine(sigX - 6f, H - 60f, sigX + 170f, H - 60f, sigLine)
        canvas.drawText("Cracked Learning", sigX, H - 44f, paint(11f, INK, Fonts.poppinsBold))
        canvas.drawText("Course Authority", sigX, H - 30f, paint(10f, GREY, Fonts.poppinsRegular))
    }

    fun bitmap(c: Certificate, scale: Float): Bitmap {
        val bmp = Bitmap.createBitmap((W * scale).toInt(), (H * scale).toInt(), Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        canvas.scale(scale, scale)
        draw(canvas, c)
        return bmp
    }

    private fun pdf(c: Certificate): ByteArray {
        val doc = PdfDocument()
        val page = doc.startPage(PdfDocument.PageInfo.Builder(W, H, 1).create())
        draw(page.canvas, c)
        doc.finishPage(page)
        val out = ByteArrayOutputStream()
        doc.writeTo(out)
        doc.close()
        return out.toByteArray()
    }

    private fun png(c: Certificate, scale: Float): ByteArray {
        val bmp = bitmap(c, scale)
        val out = ByteArrayOutputStream()
        bmp.compress(Bitmap.CompressFormat.PNG, 100, out)
        bmp.recycle()
        return out.toByteArray()
    }

    /** format is "PDF", "DOCS" or "IMAGE". */
    fun file(c: Certificate, format: String): OutFile {
        val base = "Cracked_Certificate_" + c.courseName.replace(" ", "_")
        return when (format) {
            "PDF" -> OutFile("$base.pdf", "application/pdf", pdf(c))
            "DOCS" -> {
                val scale = 3f
                OutFile(
                    "$base.docx",
                    "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                    Office.docxWithImages(
                        listOf(png(c, scale)),
                        listOf(Pair((W * scale).toInt(), (H * scale).toInt())),
                        true
                    )
                )
            }
            else -> OutFile("$base.png", "image/png", png(c, 3f))
        }
    }
}
