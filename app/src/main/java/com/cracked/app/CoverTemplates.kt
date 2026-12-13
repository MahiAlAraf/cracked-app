package com.cracked.app

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.sin

/** One selectable cover page design. */
class CoverTemplate(val id: String, val name: String)

/**
 * The cover page designs. Every one is drawn with plain canvas code from the student's own details,
 * so the institution, name, topic and date always come from what was typed in.
 * The first design, "classic", is drawn by CoverRender itself.
 */
object CoverTemplates {
    val all = listOf(
        CoverTemplate("classic", "Classic"),
        CoverTemplate("boxed", "Boxed"),
        CoverTemplate("navy", "Navy banner"),
        CoverTemplate("lines", "Minimal lines"),
        CoverTemplate("editorial", "Editorial"),
        CoverTemplate("elegant", "Elegant"),
        CoverTemplate("swoosh", "Red swoosh"),
        CoverTemplate("olive", "Olive"),
        CoverTemplate("wave", "Blue wave"),
        CoverTemplate("geo", "Navy and gold"),
        CoverTemplate("lime", "Lime")
    )

    private const val W = 595f
    private const val H = 842f

    // ----------------------------------------------------------------- helpers

    private fun paint(
        size: Float, face: Typeface, color: Int = Color.BLACK,
        align: Paint.Align = Paint.Align.LEFT, spacing: Float = 0f
    ): Paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = size
        typeface = face
        this.color = color
        textAlign = align
        letterSpacing = spacing
    }

    private fun fill(color: Int): Paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        this.color = color
    }

    private fun stroke(color: Int, width: Float): Paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        this.color = color
        strokeWidth = width
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }

    /** The biggest size (down to [min]) at which [text] fits on one line of [maxW]. */
    private fun fitSize(text: String, face: Typeface, start: Float, min: Float, maxW: Float, spacing: Float = 0f): Float {
        var s = start
        val p = paint(s, face, spacing = spacing)
        while (s > min) {
            p.textSize = s
            if (p.measureText(text) <= maxW) break
            s -= 1f
        }
        return s
    }

    private fun one(c: Canvas, s: String, x: Float, y: Float, p: Paint) {
        if (s.isNotEmpty()) c.drawText(s, x, y, p)
    }

    /** Draws wrapped lines and returns the baseline for whatever comes next. */
    private fun lines(c: Canvas, s: String, x: Float, y: Float, maxW: Float, p: Paint, lead: Float, maxLines: Int): Float {
        var yy = y
        if (s.isBlank()) return y
        for (line in CertRender.wrapLines(s.trim(), p, maxW).take(maxLines)) {
            c.drawText(line, x, yy, p)
            yy += lead
        }
        return yy
    }

    private fun initials(name: String): String {
        val skip = setOf("of", "the", "and", "for", "&")
        val words = name.trim().split(" ").filter { it.isNotEmpty() && it.lowercase() !in skip }
        val letters = words.take(3).joinToString("") { firstGlyph(it) }
        return letters.ifEmpty { "C" }.uppercase()
    }

    /** The logo fitted into the box, or a simple monogram of the institution when there is no logo. */
    private fun logoIn(c: Canvas, logo: Bitmap?, info: CoverInfo, l: Float, t: Float, r: Float, b: Float, ink: Int) {
        if (logo != null) {
            val bw = r - l
            val bh = b - t
            val ratio = logo.width.toFloat() / logo.height.toFloat()
            val w = if (ratio >= bw / bh) bw else bh * ratio
            val h = if (ratio >= bw / bh) bw / ratio else bh
            val cx = (l + r) / 2
            val cy = (t + b) / 2
            c.drawBitmap(
                logo, null, RectF(cx - w / 2, cy - h / 2, cx + w / 2, cy + h / 2),
                Paint(Paint.FILTER_BITMAP_FLAG or Paint.ANTI_ALIAS_FLAG)
            )
        } else {
            val cx = (l + r) / 2
            val cy = (t + b) / 2
            val rad = minOf(r - l, b - t) / 2
            c.drawCircle(cx, cy, rad, stroke(ink, 2f))
            val text = initials(info.institution)
            val size = fitSize(text, Fonts.timesBold, rad * 0.9f, 8f, rad * 1.5f)
            c.drawText(text, cx, cy + size * 0.33f, paint(size, Fonts.timesBold, ink, Paint.Align.CENTER))
        }
    }

    private fun year(date: String): String = Regex("(19|20)\\d{2}").find(date)?.value ?: ""

    private fun pageBg(c: Canvas, color: Int) {
        c.drawColor(Color.WHITE)
        c.drawRect(0f, 0f, W, H, fill(color))
    }

    // ----------------------------------------------------------------- dispatcher

    fun draw(c: Canvas, id: String, info: CoverInfo, logo: Bitmap?) {
        when (id) {
            "boxed" -> boxed(c, info, logo)
            "navy" -> navy(c, info, logo)
            "lines" -> minimalLines(c, info)
            "editorial" -> editorial(c, info)
            "elegant" -> elegant(c, info)
            "swoosh" -> swoosh(c, info, logo)
            "olive" -> olive(c, info)
            "wave" -> wave(c, info, logo)
            "geo" -> geo(c, info, logo)
            "lime" -> lime(c, info)
            else -> CoverRender.drawClassic(c, info, logo)
        }
    }

    // ----------------------------------------------------------------- 1. boxed assignment

    private fun boxed(c: Canvas, i: CoverInfo, logo: Bitmap?) {
        c.drawColor(Color.WHITE)
        c.drawRect(18f, 18f, W - 18f, H - 18f, stroke(Color.BLACK, 3f))
        c.drawRect(25f, 25f, W - 25f, H - 25f, stroke(Color.BLACK, 1f))
        logoIn(c, logo, i, 58f, 58f, 128f, 128f, Color.BLACK)
        val instSize = fitSize(i.institution, Fonts.timesRegular, 26f, 14f, 380f)
        val ip = paint(instSize, Fonts.timesRegular)
        var y = lines(c, i.institution, 148f, 86f, 400f, ip, instSize + 4f, 2)
        lines(c, i.faculty, 148f, y, 400f, paint(14f, Fonts.timesRegular), 18f, 2)

        val tp = paint(30f, Fonts.timesBold, align = Paint.Align.CENTER)
        c.drawText(i.coverage, W / 2, 200f, tp)
        val tw = tp.measureText(i.coverage) / 2 + 12f
        c.drawLine(W / 2 - tw, 208f, W / 2 + tw, 208f, stroke(Color.BLACK, 2f))

        val label = paint(16f, Fonts.timesBold)
        val value = paint(16f, Fonts.timesRegular)
        y = 262f
        if (i.subject.isNotBlank()) {
            c.drawText("Course", 70f, y, label); c.drawText(":", 190f, y, label)
            y = lines(c, i.subject, 205f, y, 330f, value, 21f, 2) + 8f
        }
        if (i.topic.isNotBlank()) {
            c.drawText("Topic", 70f, y, label); c.drawText(":", 190f, y, label)
            lines(c, i.topic, 205f, y, 330f, value, 21f, 3)
        }

        val box = stroke(Color.BLACK, 1.2f)
        val l = RectF(40f, 395f, 296f, 575f)
        val r = RectF(304f, 395f, 560f, 575f)
        c.drawRoundRect(l, 34f, 34f, box)
        c.drawRoundRect(r, 34f, 34f, box)
        val head = paint(19f, Fonts.timesRegular, align = Paint.Align.CENTER)
        c.drawText("Submitted By:", l.centerX(), l.top + 30f, head)
        c.drawText("Submitted To:", r.centerX(), r.top + 30f, head)
        c.drawLine(l.centerX() - 62f, l.top + 35f, l.centerX() + 62f, l.top + 35f, stroke(Color.BLACK, 1f))
        c.drawLine(r.centerX() - 62f, r.top + 35f, r.centerX() + 62f, r.top + 35f, stroke(Color.BLACK, 1f))
        val small = paint(14.5f, Fonts.timesRegular)
        var ly = l.top + 66f
        ly = lines(c, "Name: " + i.studentName, l.left + 22f, ly, 215f, small, 21f, 2)
        if (i.studentId.isNotBlank()) ly = lines(c, "ID: " + i.studentId, l.left + 22f, ly, 215f, small, 21f, 1)
        if (i.faculty.isNotBlank()) lines(c, "Department: " + i.faculty, l.left + 22f, ly, 215f, small, 21f, 3)
        var ry = r.top + 66f
        if (i.submittedTo.isNotBlank()) ry = lines(c, "Name: " + i.submittedTo, r.left + 22f, ry, 215f, small, 21f, 2)
        lines(c, i.institution, r.left + 22f, ry + 8f, 215f, small, 21f, 3)

        val foot = paint(15f, Fonts.timesRegular)
        c.drawText("Date of Submission: " + i.date, 70f, 650f, foot)
        val dash = stroke(Color.BLACK, 1f).apply { pathEffect = android.graphics.DashPathEffect(floatArrayOf(5f, 4f), 0f) }
        c.drawLine(360f, 715f, 545f, 715f, dash)
        c.drawText("Signature of Teacher", 452f, 735f, paint(15f, Fonts.timesRegular, align = Paint.Align.CENTER))
    }

    // ----------------------------------------------------------------- 2. navy banner

    private fun navy(c: Canvas, i: CoverInfo, logo: Bitmap?) {
        val navy = Color.parseColor("#1B365D")
        val blue = Color.parseColor("#2B4C9B")
        c.drawColor(Color.WHITE)
        c.drawRect(14f, 14f, W - 14f, H - 14f, stroke(blue, 1.6f))
        logoIn(c, logo, i, 70f, 56f, 140f, 126f, navy)
        val size = fitSize(i.institution.uppercase(), Fonts.timesBold, 24f, 13f, 340f)
        val ip = paint(size, Fonts.timesBold, navy)
        val y = lines(c, i.institution.uppercase(), 158f, 86f, 370f, ip, size + 4f, 2)
        lines(c, i.faculty, 158f, y, 370f, paint(13f, Fonts.timesItalic, navy), 17f, 2)

        val banner = RectF(60f, 178f, W - 60f, 244f)
        c.drawRoundRect(banner, 10f, 10f, fill(navy))
        val bs = fitSize(i.coverage.uppercase(), Fonts.poppinsRegular, 26f, 14f, 440f, 0.1f)
        c.drawText(i.coverage.uppercase(), W / 2, banner.centerY() + bs * 0.35f, paint(bs, Fonts.poppinsRegular, Color.WHITE, Paint.Align.CENTER, 0.1f))

        var yy = 292f
        if (i.subject.isNotBlank()) {
            yy = lines(c, "Course : " + i.subject, W / 2, yy, 440f, paint(14f, Fonts.poppinsBold, Color.BLACK, Paint.Align.CENTER), 20f, 2)
        }
        if (i.topic.isNotBlank()) {
            lines(c, i.topic, W / 2, yy + 4f, 420f, paint(14f, Fonts.timesItalic, Color.DKGRAY, Paint.Align.CENTER), 19f, 3)
        }

        val bx = stroke(blue, 1.6f)
        val byBox = RectF(86f, 372f, 420f, 500f)
        c.drawRoundRect(byBox, 18f, 18f, bx)
        c.drawText("Submitted By", byBox.centerX(), byBox.top + 30f, paint(19f, Fonts.poppinsRegular, navy, Paint.Align.CENTER))
        val small = paint(11.5f, Fonts.poppinsRegular)
        var ly = byBox.top + 58f
        ly = lines(c, "Student name : " + i.studentName, byBox.left + 20f, ly, 290f, small, 17f, 2)
        if (i.studentId.isNotBlank()) ly = lines(c, "Student ID : " + i.studentId, byBox.left + 20f, ly, 290f, small, 17f, 1)
        if (i.faculty.isNotBlank()) lines(c, i.faculty, byBox.left + 20f, ly, 290f, small, 17f, 2)

        val to = RectF(190f, 536f, 520f, 650f)
        c.drawRoundRect(to, 18f, 18f, bx)
        c.drawText("Submitted To", to.centerX(), to.top + 30f, paint(19f, Fonts.poppinsRegular, navy, Paint.Align.CENTER))
        var ry = to.top + 58f
        if (i.submittedTo.isNotBlank()) ry = lines(c, i.submittedTo, to.left + 20f, ry, 290f, small, 17f, 2)
        lines(c, i.institution, to.left + 20f, ry, 290f, small, 17f, 2)

        val foot = RectF(86f, 722f, W - 86f, 782f)
        c.drawRoundRect(foot, 10f, 10f, fill(navy))
        c.drawText("Submitted on " + i.date, W / 2, foot.centerY() + 6f, paint(16f, Fonts.poppinsBold, Color.WHITE, Paint.Align.CENTER))
    }

    // ----------------------------------------------------------------- 3. minimal lines

    private fun minimalLines(c: Canvas, i: CoverInfo) {
        val ink = Color.parseColor("#1A1A1A")
        c.drawColor(Color.WHITE)
        val top = (i.subject.ifBlank { i.institution }).uppercase()
        val tp = paint(12.5f, Fonts.poppinsRegular, ink, Paint.Align.CENTER, 0.55f)
        lines(c, top, W / 2, 105f, 480f, tp, 18f, 2)

        val ln = stroke(ink, 1.3f)
        c.drawLine(0f, 292f, 292f, 292f, ln)
        c.drawCircle(297f, 292f, 5.5f, stroke(ink, 1.3f))
        c.drawCircle(307f, 536f, 5.5f, stroke(ink, 1.3f))
        c.drawLine(313f, 536f, W, 536f, ln)

        val title = i.coverage.uppercase()
        val size = fitSize(title, Fonts.poppinsRegular, 62f, 22f, 500f, 0.22f)
        c.drawText(title, W / 2, 425f, paint(size, Fonts.poppinsRegular, ink, Paint.Align.CENTER, 0.22f))
        lines(c, i.topic, W / 2, 462f, 440f, paint(14f, Fonts.poppinsRegular, Color.DKGRAY, Paint.Align.CENTER, 0.12f), 21f, 3)

        val bp = paint(11.5f, Fonts.poppinsRegular, ink, Paint.Align.CENTER, 0.4f)
        c.drawText(i.studentName.uppercase(), W / 2, 668f, bp)
        if (i.studentId.isNotBlank()) c.drawText(i.studentId, W / 2, 688f, bp)
        c.drawText(i.date.uppercase(), W / 2, 736f, paint(12.5f, Fonts.poppinsRegular, ink, Paint.Align.CENTER, 0.6f))
    }

    // ----------------------------------------------------------------- 4. editorial

    private fun editorial(c: Canvas, i: CoverInfo) {
        val ink = Color.parseColor("#1F1F1F")
        pageBg(c, Color.parseColor("#F4F3EF"))
        val row = { y: Float ->
            val sp = paint(11.5f, Fonts.poppinsRegular, ink)
            val shortInst = if (i.institution.length > 24) initials(i.institution) else i.institution
            c.drawText(shortInst, 36f, y, sp)
            c.drawText("(" + i.date + ")", W / 2, y, paint(11.5f, Fonts.poppinsRegular, ink, Paint.Align.CENTER))
            c.drawText(i.studentName, W - 36f, y, paint(11.5f, Fonts.poppinsRegular, ink, Paint.Align.RIGHT))
        }
        row(66f)
        row(H - 62f)

        val title = i.coverage.uppercase()
        val face = Fonts.poppinsBold
        var size = 150f
        val tp = paint(size, face, ink, Paint.Align.CENTER).apply { textScaleX = 0.66f }
        while (size > 30f && tp.measureText(title) > 470f) {
            size -= 2f
            tp.textSize = size
        }
        c.drawText(title, W / 2, 392f, tp)

        val body = paint(11.5f, Fonts.poppinsRegular, Color.parseColor("#2B2B2B"), Paint.Align.CENTER, 0.32f)
        var y = lines(c, i.topic, W / 2, 432f, 340f, body, 15.5f, 8)
        if (i.subject.isNotBlank()) {
            y = lines(c, i.subject, W / 2, y + 10f, 340f, body, 15.5f, 2)
        }
        if (i.studentId.isNotBlank()) lines(c, "ID " + i.studentId, W / 2, y + 6f, 340f, body, 15.5f, 1)
    }

    // ----------------------------------------------------------------- 5. elegant

    private fun notchedFrame(c: Canvas, l: Float, t: Float, r: Float, b: Float, rad: Float, p: Paint) {
        val path = Path()
        path.moveTo(l + rad, t)
        path.lineTo(r - rad, t)
        path.arcTo(RectF(r - rad, t - rad, r + rad, t + rad), 180f, -90f)
        path.lineTo(r, b - rad)
        path.arcTo(RectF(r - rad, b - rad, r + rad, b + rad), 270f, -90f)
        path.lineTo(l + rad, b)
        path.arcTo(RectF(l - rad, b - rad, l + rad, b + rad), 0f, -90f)
        path.lineTo(l, t + rad)
        path.arcTo(RectF(l - rad, t - rad, l + rad, t + rad), 90f, -90f)
        path.close()
        c.drawPath(path, p)
    }

    private fun leaf(c: Canvas, cx: Float, cy: Float, len: Float, wid: Float, angle: Float, p: Paint) {
        c.save()
        c.translate(cx, cy)
        c.rotate(angle)
        c.drawOval(RectF(-len / 2, -wid / 2, len / 2, wid / 2), p)
        c.restore()
    }

    private fun elegant(c: Canvas, i: CoverInfo) {
        val gold = Color.parseColor("#C4A068")
        val navy = Color.parseColor("#0F2540")
        pageBg(c, Color.parseColor("#FBF8F2"))
        notchedFrame(c, 26f, 26f, W - 26f, H - 26f, 22f, stroke(gold, 1.4f))
        notchedFrame(c, 34f, 34f, W - 34f, H - 34f, 16f, stroke(gold, 0.7f))

        // Dark leaves on a stem in the lower left corner.
        val dark = fill(Color.parseColor("#1B2736"))
        val sage = fill(Color.parseColor("#33445A"))
        val stem = Path().apply {
            moveTo(36f, 806f)
            cubicTo(70f, 720f, 110f, 640f, 150f, 560f)
        }
        c.drawPath(stem, stroke(gold, 1.2f))
        for (k in 0..6) {
            val t = k / 6f
            val x = 36f + 114f * t
            val y = 806f - 246f * t
            val len = 78f - 28f * t
            leaf(c, x + 26f, y - 6f, len, len * 0.38f, -30f - 20f * t, if (k % 2 == 0) dark else sage)
            leaf(c, x - 14f, y - 20f, len * 0.9f, len * 0.34f, -135f + 15f * t, if (k % 2 == 0) sage else dark)
        }
        for (k in 0..9) {
            val t = k / 9f
            c.drawCircle(120f + 40f * t, 575f - 70f * sin(t * 3f), 2.2f, fill(gold))
        }

        // Laurel monogram.
        val cx = W / 2
        val cy = 112f
        val mono = initials(i.institution).take(2)
        c.drawText(mono, cx, cy + 9f, paint(30f, Fonts.timesRegular, gold, Paint.Align.CENTER, 0.05f))
        for (side in intArrayOf(-1, 1)) {
            for (k in 0..8) {
                val a = (PI * (0.62 + 0.42 * k / 8.0)).toFloat()
                val px = cx + side * 40f * sin(a)
                val py = cy - 4f - 40f * cos(a) * 0.95f
                leaf(c, px, py, 15f, 6f, side * (25f + 160f * k / 8f) - 90f * side, fill(gold))
            }
        }

        val big = i.subject.ifBlank { i.coverage }.uppercase()
        val size = fitSize(big, Fonts.timesRegular, 74f, 24f, 470f, 0.04f)
        c.drawText(big, cx, 238f, paint(size, Fonts.timesRegular, navy, Paint.Align.CENTER, 0.04f))
        c.drawLine(70f, 262f, cx - 14f, 262f, stroke(gold, 1f))
        c.drawLine(cx + 14f, 262f, W - 70f, 262f, stroke(gold, 1f))
        val dia = Path().apply { moveTo(cx - 9f, 262f); lineTo(cx, 255f); lineTo(cx + 9f, 262f); lineTo(cx, 269f); close() }
        c.drawPath(dia, fill(gold))
        c.drawText(i.coverage.uppercase(), cx, 316f, paint(21f, Fonts.timesRegular, navy, Paint.Align.CENTER, 0.42f))
        c.drawLine(cx - 70f, 340f, cx + 70f, 340f, stroke(gold, 0.8f))
        lines(c, i.topic, cx, 388f, 400f, paint(17f, Fonts.timesItalic, navy, Paint.Align.CENTER), 24f, 3)

        val lab = paint(10.5f, Fonts.timesRegular, navy, spacing = 0.18f)
        val val1 = paint(14f, Fonts.timesRegular, navy)
        val rows = listOf(
            "NAME" to i.studentName, "ID" to i.studentId, "TO" to i.submittedTo,
            "DEPT." to i.faculty, "DATE" to i.date
        )
        var y = 520f
        for ((k, v) in rows) {
            c.drawText(k, 215f, y, lab)
            c.drawLine(285f, y + 5f, 548f, y + 5f, stroke(gold, 0.8f))
            val fitted = fitSize(v, Fonts.timesRegular, 14f, 8f, 255f)
            val vp = val1.apply { textSize = fitted }
            one(c, v, 288f, y - 2f, vp)
            y += 44f
        }
        c.drawLine(cx - 80f, 770f, cx + 80f, 770f, stroke(gold, 0.8f))
        lines(c, i.institution, cx, 796f, 380f, paint(13f, Fonts.timesItalic, navy, Paint.Align.CENTER), 17f, 1)
    }

    // ----------------------------------------------------------------- 6. red swoosh

    private fun swoosh(c: Canvas, i: CoverInfo, logo: Bitmap?) {
        val red = Color.parseColor("#D8281E")
        val dark = Color.parseColor("#2B2B2B")
        c.drawColor(Color.WHITE)
        val ringPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(W - 240f, 0f, W, 200f, Color.parseColor("#F0463A"), Color.parseColor("#B01B14"), Shader.TileMode.CLAMP)
        }
        c.drawCircle(W + 10f, -30f, 215f, ringPaint)
        c.drawCircle(W + 10f, -30f, 160f, fill(Color.WHITE))
        val ring2 = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(0f, H - 200f, 160f, H, Color.parseColor("#E4382C"), Color.parseColor("#B01B14"), Shader.TileMode.CLAMP)
        }
        c.drawCircle(-50f, H + 30f, 160f, ring2)
        c.drawCircle(-20f, H + 10f, 118f, fill(Color.WHITE))

        logoIn(c, logo, i, 48f, 48f, 108f, 108f, red)
        val sz = fitSize(i.institution.uppercase(), Fonts.poppinsBold, 13f, 8f, 210f)
        lines(c, i.institution.uppercase(), 120f, 74f, 215f, paint(sz, Fonts.poppinsBold, dark), sz + 3f, 2)

        val frame = Path().apply {
            moveTo(300f, 140f); lineTo(122f, 140f)
            quadTo(66f, 140f, 66f, 196f)
            lineTo(66f, 500f)
            quadTo(66f, 556f, 122f, 556f)
            lineTo(474f, 556f)
            quadTo(532f, 556f, 532f, 498f)
            lineTo(532f, 326f)
        }
        c.drawPath(frame, stroke(dark, 5f))

        val rx = 500f
        lines(c, i.institution, rx, 372f, 330f, paint(17f, Fonts.poppinsRegular, red, Paint.Align.RIGHT), 22f, 2)
        val ts = fitSize(i.topic.ifBlank { i.coverage }, Fonts.timesBold, 34f, 18f, 380f)
        var y = lines(c, i.topic.ifBlank { i.coverage }, rx, 424f, 390f, paint(ts, Fonts.timesBold, Color.BLACK, Paint.Align.RIGHT), ts + 6f, 2)
        lines(c, i.coverage + (if (i.subject.isNotBlank()) "  |  " + i.subject else ""), rx, y + 4f, 380f, paint(14f, Fonts.poppinsRegular, dark, Paint.Align.RIGHT), 19f, 2)

        val cx = W / 2
        c.drawText(i.studentName, cx, 622f, paint(18f, Fonts.poppinsRegular, Color.BLACK, Paint.Align.CENTER))
        val course = i.subject.ifBlank { i.coverage }
        val cs = fitSize(course, Fonts.poppinsRegular, 30f, 16f, 470f)
        lines(c, course, cx, 664f, 480f, paint(cs, Fonts.poppinsRegular, Color.BLACK, Paint.Align.CENTER), cs + 4f, 1)
        lines(c, i.submittedTo, cx, 698f, 440f, paint(18f, Fonts.poppinsRegular, Color.BLACK, Paint.Align.CENTER), 22f, 1)
        c.drawLine(cx - 100f, 736f, cx - 14f, 736f, stroke(red, 1.2f))
        c.drawLine(cx + 14f, 736f, cx + 100f, 736f, stroke(red, 1.2f))
        val d = Path().apply { moveTo(cx - 8f, 736f); lineTo(cx, 729f); lineTo(cx + 8f, 736f); lineTo(cx, 743f); close() }
        c.drawPath(d, fill(red))
        c.drawText(i.date, cx, 780f, paint(17f, Fonts.poppinsRegular, Color.BLACK, Paint.Align.CENTER))
    }

    // ----------------------------------------------------------------- 7. olive proposal

    private fun olive(c: Canvas, i: CoverInfo) {
        val olive = Color.parseColor("#5C6650")
        val cream = Color.parseColor("#E8E5D6")
        c.drawColor(Color.WHITE)
        c.drawRoundRect(RectF(14f, 14f, W - 14f, H - 14f), 40f, 40f, fill(olive))
        val line = Path().apply {
            moveTo(40f, 52f); lineTo(W - 128f, 52f)
            quadTo(W - 40f, 52f, W - 40f, 140f)
            lineTo(W - 40f, H - 20f)
        }
        c.drawPath(line, stroke(cream, 1.2f))

        val inst = paint(13f, Fonts.poppinsRegular, cream)
        lines(c, i.institution.uppercase(), 58f, 98f, 260f, inst, 16f, 2)

        c.drawText(i.coverage.uppercase(), 58f, 300f, paint(fitSize(i.coverage.uppercase(), Fonts.poppinsRegular, 46f, 20f, 440f), Fonts.poppinsRegular, cream))
        val topic = i.topic.ifBlank { i.subject }.uppercase()
        val ts = fitSize(topic.split(" ").maxByOrNull { it.length } ?: topic, Fonts.poppinsBold, 62f, 24f, 460f)
        lines(c, topic, 56f, 300f + ts + 2f, 470f, paint(ts, Fonts.poppinsBold, cream), ts + 6f, 3)

        c.drawText("prepared by", 58f, 662f, paint(13f, Fonts.poppinsRegular, cream))
        lines(c, i.studentName.uppercase(), 58f, 692f, 440f, paint(22f, Fonts.poppinsBold, cream), 26f, 2)
        val small = paint(12f, Fonts.poppinsRegular, cream)
        var y = 770f
        for (s in listOf(i.subject, i.studentId, i.submittedTo, i.date)) {
            if (s.isNotBlank() && y < 806f) {
                one(c, s.take(48), 58f, y, small)
                y += 16f
            }
        }
    }

    // ----------------------------------------------------------------- 8. blue wave

    private fun wave(c: Canvas, i: CoverInfo, logo: Bitmap?) {
        val blue = Color.parseColor("#0B6BC0")
        val deep = Color.parseColor("#1F4E8C")
        c.drawColor(Color.WHITE)
        c.drawRoundRect(RectF(14f, 14f, W - 14f, H - 14f), 28f, 28f, stroke(Color.parseColor("#DADFE6"), 1.5f))

        for (row in 0 until 9) {
            for (col in 0 until 16) {
                val d = (row * 11f + col * 9f)
                val r = 3.4f - d / 60f
                if (r > 0.4f) {
                    val tone = if ((row + col) % 2 == 0) Color.parseColor("#5B7DB8") else Color.parseColor("#6CC4DC")
                    c.drawCircle(30f + col * 11f, 30f + row * 11f, r, fill(tone))
                }
            }
        }

        logoIn(c, logo, i, W - 104f, 50f, W - 48f, 106f, blue)
        val sz = fitSize(i.institution, Fonts.poppinsBold, 15f, 9f, 170f)
        lines(c, i.institution, W - 116f, 74f, 180f, paint(sz, Fonts.poppinsBold, blue, Paint.Align.RIGHT), sz + 3f, 2)

        val waveLine = stroke(Color.parseColor("#B9DDF0"), 0.8f)
        for (k in 0 until 16) {
            val p = Path()
            val base = 230f + k * 4f
            p.moveTo(0f, base + 60f)
            var x = 0f
            while (x <= W) {
                val y = base + 80f * sin((x / W * 2.2f + k * 0.05f) * PI.toFloat()) + 90f * cos(x / W * 3f)
                p.lineTo(x, y)
                x += 12f
            }
            c.drawPath(p, waveLine)
        }

        val cx = W / 2
        val cov = i.coverage.uppercase()
        val cs = fitSize(cov, Fonts.poppinsBold, 62f, 24f, 470f)
        c.drawText(cov, cx, 330f, paint(cs, Fonts.poppinsBold, blue, Paint.Align.CENTER))
        val topic = i.topic.ifBlank { i.subject }.uppercase()
        val ts = fitSize(topic.split(" ").maxByOrNull { it.length } ?: topic, Fonts.poppinsRegular, 52f, 20f, 470f)
        var y = lines(c, topic, cx, 330f + ts + 10f, 480f, paint(ts, Fonts.poppinsRegular, deep, Paint.Align.CENTER), ts + 8f, 3)
        val yr = year(i.date).ifEmpty { i.date }
        c.drawText(yr, cx, y + 6f, paint(38f, Fonts.poppinsBold, blue, Paint.Align.CENTER))

        c.drawText("Prepared by :", 68f, 668f, paint(14f, Fonts.poppinsRegular, deep))
        lines(c, i.studentName, 68f, 692f, 360f, paint(18f, Fonts.poppinsBold, deep), 22f, 1)
        if (i.submittedTo.isNotBlank()) {
            c.drawText("Prepared For :", 68f, 730f, paint(14f, Fonts.poppinsRegular, deep))
            lines(c, i.submittedTo, 68f, 754f, 330f, paint(18f, Fonts.poppinsBold, deep), 22f, 1)
        }

        val shade = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(W - 300f, H - 40f, W - 20f, H - 200f, Color.parseColor("#A9C8F0"), Color.parseColor("#0A3D9E"), Shader.TileMode.CLAMP)
        }
        val poly1 = Path().apply { moveTo(W - 300f, H - 14f); lineTo(W - 70f, H - 190f); lineTo(W - 14f, H - 190f); lineTo(W - 14f, H - 14f); close() }
        c.drawPath(poly1, shade)
        val cyan = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(W - 200f, H - 14f, W - 20f, H - 130f, Color.parseColor("#2BC4EB"), Color.parseColor("#0A5FC8"), Shader.TileMode.CLAMP)
        }
        val poly2 = Path().apply { moveTo(W - 200f, H - 14f); lineTo(W - 40f, H - 140f); lineTo(W - 14f, H - 140f); lineTo(W - 14f, H - 14f); close() }
        c.drawPath(poly2, cyan)
        val ac = stroke(Color.parseColor("#2BA8D8"), 1.6f)
        c.drawLine(W - 360f, H - 40f, W - 250f, H - 100f, ac)
        c.drawLine(W - 330f, H - 20f, W - 235f, H - 72f, ac)
        c.drawLine(W - 150f, H - 230f, W - 40f, H - 290f, ac)
    }

    // ----------------------------------------------------------------- 9. navy and gold

    private fun hexagon(c: Canvas, cx: Float, cy: Float, r: Float, p: Paint) {
        val path = Path()
        for (k in 0 until 6) {
            val a = (PI / 3.0 * k + PI / 6.0).toFloat()
            val x = cx + r * cos(a)
            val y = cy + r * sin(a)
            if (k == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
        c.drawPath(path, p)
    }

    private fun geo(c: Canvas, i: CoverInfo, logo: Bitmap?) {
        val navy = Color.parseColor("#0B2A55")
        val gold = Color.parseColor("#E8C21A")
        val mid = Color.parseColor("#1D4E8F")
        c.drawColor(Color.WHITE)
        c.drawRoundRect(RectF(14f, 14f, W - 14f, H - 14f), 26f, 26f, stroke(Color.parseColor("#E1E4E9"), 1.5f))

        c.drawPath(Path().apply { moveTo(26f, 26f); lineTo(300f, 26f); lineTo(165f, 165f); lineTo(26f, 140f); close() }, fill(navy))
        c.drawPath(Path().apply { moveTo(240f, 26f); lineTo(262f, 26f); lineTo(140f, 150f); lineTo(118f, 150f); close() }, fill(Color.WHITE))
        c.drawPath(Path().apply { moveTo(250f, 26f); lineTo(330f, 26f); lineTo(220f, 138f); lineTo(142f, 138f); close() }, fill(gold))
        c.drawPath(Path().apply { moveTo(26f, 100f); lineTo(80f, 150f); lineTo(26f, 200f); close() }, fill(mid))
        c.drawPath(Path().apply { moveTo(26f, 60f); lineTo(88f, 26f); lineTo(70f, 26f); lineTo(26f, 40f); close() }, fill(gold))

        logoIn(c, logo, i, W - 175f, 62f, W - 115f, 122f, navy)
        val sz = fitSize(i.institution, Fonts.poppinsBold, 12f, 8f, 160f)
        lines(c, i.institution, W - 145f, 146f, 170f, paint(sz, Fonts.poppinsBold, Color.BLACK, Paint.Align.CENTER), sz + 3f, 2)

        val cx = W / 2
        val cov = i.coverage.uppercase()
        val cs = fitSize(cov, Fonts.poppinsBold, 66f, 26f, 460f)
        c.drawText(cov, cx, 330f, paint(cs, Fonts.poppinsBold, navy, Paint.Align.CENTER))
        val topic = i.topic.ifBlank { i.subject }.uppercase()
        val ts = fitSize(topic.split(" ").maxByOrNull { it.length } ?: topic, Fonts.poppinsBold, 62f, 22f, 460f)
        val y = lines(c, topic, cx, 330f + ts + 4f, 470f, paint(ts, Fonts.poppinsBold, gold, Paint.Align.CENTER), ts + 6f, 3)
        lines(c, "Prepared by : " + i.studentName, cx, y + 16f, 440f, paint(16f, Fonts.poppinsRegular, navy, Paint.Align.CENTER), 20f, 2)

        val hex = listOf(
            Triple(W - 70f, 474f, 28f), Triple(W - 112f, 500f, 14f), Triple(W - 40f, 548f, 24f),
            Triple(W - 92f, 560f, 26f), Triple(W - 138f, 546f, 10f), Triple(W - 62f, 620f, 30f)
        )
        hex.forEachIndexed { k, (hx, hy, hr) -> hexagon(c, hx, hy, hr, fill(if (k % 2 == 0) gold else navy)) }

        val ic = stroke(navy, 1.5f)
        val tx = paint(12.5f, Fonts.poppinsBold, navy)
        var ry = 672f
        for (s in listOf(i.studentId, i.subject, i.institution, i.date)) {
            if (s.isNotBlank() && ry < 760f) {
                c.drawCircle(98f, ry - 4f, 9f, ic)
                one(c, s.take(40), 120f, ry, tx)
                ry += 28f
            }
        }

        c.drawPath(Path().apply { moveTo(26f, H - 70f); lineTo(W - 120f, H - 26f); lineTo(W - 110f, H - 26f); lineTo(26f, H - 52f); close() }, fill(gold))
        c.drawPath(Path().apply { moveTo(W - 290f, H - 26f); lineTo(W - 26f, H - 160f); lineTo(W - 26f, H - 26f); close() }, fill(navy))
    }

    // ----------------------------------------------------------------- 10. lime

    private fun lime(c: Canvas, i: CoverInfo) {
        val red = Color.parseColor("#DC3A16")
        val ink = Color.parseColor("#141414")
        c.drawColor(Color.WHITE)
        val card = RectF(12f, 12f, W - 12f, H - 12f)
        c.drawRoundRect(card, 36f, 36f, fill(Color.parseColor("#E2E8C3")))
        c.drawRoundRect(card, 36f, 36f, stroke(Color.parseColor("#CBD3A6"), 1.5f))

        val tp = paint(11.5f, Fonts.poppinsBold, ink)
        lines(c, i.institution.uppercase(), 40f, 62f, 330f, tp, 14f, 2)
        c.drawText(year(i.date).ifEmpty { i.date.take(12) }, W - 40f, 62f, paint(12f, Fonts.poppinsBold, ink, Paint.Align.RIGHT))
        lines(c, i.topic, 40f, 100f, 190f, paint(13f, Fonts.poppinsRegular, ink), 18f, 5)
        c.drawCircle(54f, 214f, 14f, fill(red))
        lines(c, i.faculty, W - 40f, 224f, 150f, paint(12.5f, Fonts.poppinsRegular, ink, Paint.Align.RIGHT), 17f, 4)

        val word = i.coverage.lowercase()
        val parts = if (word.length > 6 && !word.contains(" ")) listOf(word.substring(0, word.length / 2 + word.length % 2), word.substring(word.length / 2 + word.length % 2)) else word.split(" ").take(2)
        val longest = parts.maxByOrNull { it.length } ?: word
        val size = fitSize(longest, Fonts.poppinsBold, 168f, 40f, 440f, -0.02f)
        val glow = paint(size, Fonts.poppinsBold, red, Paint.Align.CENTER, -0.02f).apply {
            setShadowLayer(18f, 0f, 0f, Color.parseColor("#F26A3C"))
        }
        var y = 430f
        for (part in parts) {
            c.drawText(part, W / 2, y, glow)
            y += size * 0.86f
        }

        val byY = y + 16f
        val sm = paint(12.5f, Fonts.poppinsRegular, red)
        c.drawText("by " + i.studentName.take(28), 150f, byY, sm)
        one(c, i.subject.take(24), 352f, byY, sm)

        c.drawCircle(W - 54f, 706f, 14f, fill(red))
        val bl = paint(12.5f, Fonts.poppinsRegular, ink)
        var ly = 778f
        for (s in listOf(i.studentId, i.submittedTo, i.date)) {
            if (s.isNotBlank() && ly < 812f) {
                one(c, s.take(32), 40f, ly, bl)
                ly += 17f
            }
        }
        val br = paint(12.5f, Fonts.poppinsRegular, ink, Paint.Align.RIGHT)
        var ry = 778f
        for (s in listOf(i.coverage, i.subject, i.institution)) {
            if (s.isNotBlank() && ry < 812f) {
                one(c, s.take(34), W - 40f, ry, br)
                ry += 17f
            }
        }
    }
}
