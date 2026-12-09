package com.cracked.app

import android.content.Context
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
import kotlin.random.Random

enum class OutFormat(val label: String) {
    PDF("PDF"), IMAGE("Image"), DOCS("Docs"), EXCEL("Excel")
}

/** Renders text as pen-on-ruled-paper handwriting. Page size is A4 in points (595 x 842). */
object Handwriting {
    const val W = 595
    const val H = 842
    private const val LINE = 28f
    private const val TOP = 70f
    private const val LEFT = 66f
    private const val RIGHT_PAD = 28f
    private const val BOTTOM = 50f
    private val ROWS = ((H - TOP - BOTTOM) / LINE).toInt()
    private const val HEADER_ROWS = 2

    private val PAPER = Color.parseColor("#FFFDFBF5")
    private val RULE = Color.parseColor("#FFB7C9E8")
    private val MARGIN = Color.parseColor("#FFE57373")
    private val INK = Color.parseColor("#FF1B2A6B")

    /** Drop a handwriting font at app/src/main/assets/fonts/handwriting.ttf to override the default. */
    fun typeface(ctx: Context): Typeface {
        return try {
            Typeface.createFromAsset(ctx.assets, "fonts/handwriting.ttf")
        } catch (e: Exception) {
            Typeface.create("cursive", Typeface.NORMAL)
        }
    }

    private fun inkPaint(tf: Typeface): Paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = tf
        textSize = 19f
        color = INK
    }

    private fun wrap(text: String, paint: Paint, maxW: Float): List<String> {
        val out = mutableListOf<String>()
        for (raw in text.replace("\t", "    ").lines()) {
            val indent = raw.takeWhile { it == ' ' }.length
            val words = raw.trim().split(" ").filter { it.isNotEmpty() }
            if (words.isEmpty()) {
                out.add("")
                continue
            }
            val pad = " ".repeat(indent)
            var cur = pad
            for (word in words) {
                if (paint.measureText(word) > maxW) {
                    if (cur.isNotBlank()) out.add(cur)
                    var chunk = ""
                    for (ch in word) {
                        if (paint.measureText(chunk + ch) > maxW) {
                            out.add(chunk)
                            chunk = ""
                        }
                        chunk += ch
                    }
                    cur = pad + chunk
                    continue
                }
                val trial = if (cur.isBlank()) cur + word else "$cur $word"
                if (paint.measureText(trial) <= maxW) {
                    cur = trial
                } else {
                    out.add(cur)
                    cur = pad + word
                }
            }
            out.add(cur)
        }
        return out
    }

    /** Splits the text into pages of wrapped lines. The first page leaves room for the name/date header. */
    fun paginate(text: String, tf: Typeface): List<List<String>> {
        val paint = inkPaint(tf)
        val lines = wrap(text.trim(), paint, W - LEFT - RIGHT_PAD)
        val pages = mutableListOf<List<String>>()
        var i = 0
        var first = true
        while (i < lines.size || pages.isEmpty()) {
            val cap = if (first) ROWS - HEADER_ROWS else ROWS
            pages.add(lines.subList(i, minOf(lines.size, i + cap)))
            i += cap
            first = false
        }
        return pages
    }

    private fun hasBengali(s: String): Boolean = s.any { it in '\u0980'..'\u09FF' }

    /**
     * Writes one line in "ink". Latin letters get a tiny random tilt each. Bangla words are drawn
     * whole, because Bangla letters join into clusters and would break if drawn one by one.
     */
    private fun drawInk(canvas: Canvas, text: String, x: Float, baseline: Float, paint: Paint, rnd: Random) {
        var cx = x
        val bnPaint = Paint(paint).apply { typeface = Fonts.bengaliHand }
        for (m in Regex("\\S+|\\s+").findAll(text)) {
            val tok = m.value
            if (tok[0].isWhitespace()) {
                cx += paint.measureText(" ") * tok.length
                continue
            }
            if (hasBengali(tok)) {
                val w = bnPaint.measureText(tok)
                canvas.save()
                val dy = (rnd.nextFloat() - 0.5f) * 2.0f
                canvas.rotate((rnd.nextFloat() - 0.5f) * 2.5f, cx + w / 2, baseline)
                bnPaint.alpha = 215 + rnd.nextInt(40)
                canvas.drawText(tok, cx, baseline + dy, bnPaint)
                canvas.restore()
                cx += w
                continue
            }
            for (ch in tok) {
                val s = ch.toString()
                val w = paint.measureText(s)
                canvas.save()
                val dy = (rnd.nextFloat() - 0.5f) * 2.4f
                val rot = (rnd.nextFloat() - 0.5f) * 5f
                canvas.rotate(rot, cx + w / 2, baseline)
                paint.alpha = 215 + rnd.nextInt(40)
                canvas.drawText(s, cx, baseline + dy, paint)
                canvas.restore()
                cx += w + (rnd.nextFloat() - 0.5f) * 0.8f
            }
        }
    }

    fun drawPage(canvas: Canvas, pages: List<List<String>>, index: Int, tf: Typeface) {
        canvas.drawColor(PAPER)
        val line = Paint().apply { strokeWidth = 0.8f; color = RULE }
        for (k in 1..ROWS) {
            val y = TOP + k * LINE
            canvas.drawLine(0f, y, W.toFloat(), y, line)
        }
        val margin = Paint().apply { strokeWidth = 1.2f; color = MARGIN }
        canvas.drawLine(LEFT - 12f, 0f, LEFT - 12f, H.toFloat(), margin)

        val paint = inkPaint(tf)
        val rnd = Random(1234 + index)
        var startRow = 0
        if (index == 0) {
            val date = SimpleDateFormat("d MMM yyyy", Locale.ENGLISH).format(Date())
            drawInk(canvas, "Name: ${AppState.name}", LEFT, TOP + LINE - 5f, paint, rnd)
            val dateText = "Date: $date"
            drawInk(canvas, dateText, W - RIGHT_PAD - paint.measureText(dateText), TOP + LINE - 5f, paint, rnd)
            startRow = HEADER_ROWS
        }
        for ((i, text) in pages[index].withIndex()) {
            val row = startRow + i
            val baseline = TOP + (row + 1) * LINE - 5f + (rnd.nextFloat() - 0.5f) * 1.6f
            drawInk(canvas, text, LEFT + (rnd.nextFloat() - 0.5f) * 3f, baseline, paint, rnd)
        }
    }

    fun bitmap(pages: List<List<String>>, index: Int, tf: Typeface, scale: Float): Bitmap {
        val bmp = Bitmap.createBitmap((W * scale).toInt(), (H * scale).toInt(), Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        canvas.scale(scale, scale)
        drawPage(canvas, pages, index, tf)
        return bmp
    }

    fun png(pages: List<List<String>>, index: Int, tf: Typeface): ByteArray {
        val bmp = bitmap(pages, index, tf, 2f)
        val out = ByteArrayOutputStream()
        bmp.compress(Bitmap.CompressFormat.PNG, 100, out)
        bmp.recycle()
        return out.toByteArray()
    }

    fun pdf(pages: List<List<String>>, tf: Typeface): ByteArray {
        val doc = PdfDocument()
        for (i in pages.indices) {
            val page = doc.startPage(PdfDocument.PageInfo.Builder(W, H, i + 1).create())
            drawPage(page.canvas, pages, i, tf)
            doc.finishPage(page)
        }
        val out = ByteArrayOutputStream()
        doc.writeTo(out)
        doc.close()
        return out.toByteArray()
    }
}

object Writer {
    class Built(val files: List<OutFile>, val preview: Bitmap)

    fun build(ctx: Context, text: String, format: OutFormat): Built {
        val tf = Handwriting.typeface(ctx)
        val pages = Handwriting.paginate(text, tf)
        val preview = Handwriting.bitmap(pages, 0, tf, 1f)
        val files: List<OutFile> = when (format) {
            OutFormat.PDF -> listOf(
                OutFile("handwritten_assignment.pdf", "application/pdf", Handwriting.pdf(pages, tf))
            )
            OutFormat.IMAGE -> pages.indices.map {
                OutFile("handwritten_page_${it + 1}.png", "image/png", Handwriting.png(pages, it, tf))
            }
            OutFormat.DOCS -> {
                val pngs = pages.indices.map { Handwriting.png(pages, it, tf) }
                val sizes = pages.indices.map { Pair(Handwriting.W * 2, Handwriting.H * 2) }
                listOf(
                    OutFile(
                        "handwritten_assignment.docx",
                        "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                        Office.docxWithImages(pngs, sizes, false)
                    )
                )
            }
            OutFormat.EXCEL -> listOf(
                OutFile(
                    "handwritten_assignment.xlsx",
                    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                    Office.xlsxFromLines(text.trim().lines())
                )
            )
        }
        return Built(files, preview)
    }
}
