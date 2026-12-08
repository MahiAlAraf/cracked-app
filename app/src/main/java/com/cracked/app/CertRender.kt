package com.cracked.app

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import java.io.ByteArrayOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

/** Premium-minimal certificate: warm white, black type, one fine gold line. 842 x 595 points (A4 landscape). */
object CertRender {
    const val W = 842
    const val H = 595

    private val PAPER = Color.parseColor("#FFFCFBF7")
    private val GOLD = Color.parseColor("#FFB89B5E")
    private val GREY = Color.parseColor("#FF6B6B6B")

    fun newId(): String = "CR-" + UUID.randomUUID().toString().replace("-", "").take(8).uppercase()

    private fun paint(size: Float, color: Int, face: Typeface, spacing: Float = 0f): Paint =
        Paint(Paint.ANTI_ALIAS_FLAG).apply {
            textSize = size
            this.color = color
            typeface = face
            letterSpacing = spacing
            textAlign = Paint.Align.CENTER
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
        val cx = W / 2f
        canvas.drawColor(PAPER)

        val frame = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = Color.BLACK
            strokeWidth = 2.5f
        }
        canvas.drawRect(24f, 24f, W - 24f, H - 24f, frame)
        frame.strokeWidth = 0.8f
        frame.color = GOLD
        canvas.drawRect(34f, 34f, W - 34f, H - 34f, frame)

        val sans = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        val serif = Typeface.create(Typeface.SERIF, Typeface.NORMAL)
        val serifItalic = Typeface.create(Typeface.SERIF, Typeface.ITALIC)
        val serifBold = Typeface.create(Typeface.SERIF, Typeface.BOLD)

        canvas.drawText("CRACKED", cx, 90f, paint(11f, Color.BLACK, sans, 0.5f))
        canvas.drawText("CERTIFICATE", cx, 160f, paint(46f, Color.BLACK, serif, 0.3f))
        canvas.drawText("OF COMPLETION", cx, 190f, paint(12f, GOLD, sans, 0.6f))

        canvas.drawText("THIS CERTIFIES THAT", cx, 240f, paint(10f, GREY, sans, 0.4f))

        val namePaint = paint(44f, Color.BLACK, serifItalic)
        while (namePaint.measureText(c.holder) > 640f && namePaint.textSize > 18f) {
            namePaint.textSize = namePaint.textSize - 2f
        }
        canvas.drawText(c.holder, cx, 298f, namePaint)

        val rule = Paint().apply { color = Color.BLACK; strokeWidth = 0.8f }
        canvas.drawLine(cx - 200f, 314f, cx + 200f, 314f, rule)
        canvas.drawText(c.email, cx, 332f, paint(10f, GREY, serif, 0.05f))

        canvas.drawText("has successfully completed the course", cx, 368f, paint(13f, Color.BLACK, serif))
        canvas.drawText(c.courseName.uppercase(), cx, 402f, paint(24f, Color.BLACK, serifBold, 0.15f))
        canvas.drawText("with a final examination score of ${c.scorePercent}%", cx, 428f, paint(12f, Color.BLACK, serif))

        val citePaint = paint(11f, GREY, serifItalic)
        var y = 456f
        for (line in wrapLines(c.citation, citePaint, 560f).take(2)) {
            canvas.drawText(line, cx, y, citePaint)
            y += 15f
        }

        val date = SimpleDateFormat("d MMMM yyyy", Locale.ENGLISH).format(Date(c.issuedMillis))
        val left = paint(10f, Color.BLACK, serif, 0.1f).apply { textAlign = Paint.Align.LEFT }
        val right = paint(10f, Color.BLACK, serif, 0.1f).apply { textAlign = Paint.Align.RIGHT }
        canvas.drawText("ISSUED  $date", 80f, 520f, left)
        canvas.drawText("ID  ${c.id}", W - 80f, 520f, right)

        val seal = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = GOLD
            strokeWidth = 1.2f
        }
        canvas.drawCircle(cx, 510f, 26f, seal)
        canvas.drawCircle(cx, 510f, 22f, seal)
        canvas.drawText("C", cx, 519f, paint(26f, Color.BLACK, serif))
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
