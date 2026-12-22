package com.cracked.app

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Matrix
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import androidx.core.graphics.PathParser
import java.io.ByteArrayOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

/**
 * Certificate of completion, 864 x 648 points (4:3 landscape).
 *
 * The layout follows the reference design: a navy sheet with a curved white page, a heading and the
 * language name at the top, a score badge, the recipient's name, one paragraph and two signature blocks.
 * Two things are filled in from the stored certificate: the language logo in the top-right cut-out, and
 * the real final-exam score (in the badge and in the paragraph).
 *
 * Everything is drawn from the stored [Certificate] record each time it is needed (preview, PDF, image,
 * Word), nothing is cached as a picture. So a certificate earned with an older version of the app is
 * shown in this design too. The certificate is always written in English.
 */
object CertRender {
    const val W = 864
    const val H = 648

    // The design is laid out on a 1152 x 864 grid (the reference image) and scaled to W x H.
    private const val GRID_W = 1152f
    private const val GRID_H = 864f

    /** Colour of the language logo in the corner cut-out. */
    private val LOGO = Color.parseColor("#FF13233C")
    private val NAVY = Color.parseColor("#FF132144")
    private val BLACK = Color.parseColor("#FF0A0A0A")
    private val GREY = Color.parseColor("#FF6E6E6E")
    private val RULE = Color.parseColor("#FFA9A9A9")

    // Outline of the shapes, as x,y pairs on the grid, traced from the reference and joined with smooth curves.
    /** Right edge of the navy strip along the left side of the sheet, top to bottom. */
    private val LEFT_EDGE = floatArrayOf(
        127f, 0f, 100f, 60f, 80f, 120f, 64f, 180f, 52f, 240f, 45f, 300f, 41f, 360f, 40f, 420f,
        42f, 480f, 47f, 540f, 56f, 600f, 67f, 660f, 82f, 720f, 101f, 780f, 124f, 840f, 134f, 864f
    )

    /** Left edge of the navy band at the top, from the top of the sheet down to the corner of its lower edge. */
    private val BAND_EDGE = floatArrayOf(
        426f, 0f, 408f, 48f, 395f, 96f, 383f, 144f, 374f, 192f, 367f, 240f, 361f, 288f, 360f, 300f
    )

    /** Left edge of the navy area on the right: it leaves the band's lower edge and curves down to the bottom. */
    private val RIGHT_EDGE = floatArrayOf(
        560f, 301f, 600f, 304f, 631f, 308f, 687f, 320f, 724f, 332f, 777f, 356f, 815f, 380f, 844f, 404f,
        868f, 428f, 887f, 452f, 903f, 476f, 917f, 500f, 928f, 524f, 937f, 548f, 944f, 572f, 950f, 596f,
        955f, 620f, 959f, 644f, 962f, 680f, 963f, 716f, 962f, 740f, 960f, 764f, 954f, 800f, 945f, 836f,
        936f, 860f, 934f, 864f
    )

    /** The rounded lower-left corner of the white cut-out in the top-right corner. */
    private val CUTOUT_CORNER = floatArrayOf(
        1049f, 124.5f, 1025f, 111f, 1001f, 91f, 988f, 71f, 981f, 51f, 978f, 31f, 977f, 0f
    )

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

    /** Continues [path] from its current point (the first pair of [pts]) through all the points with a smooth curve. */
    private fun smoothThrough(path: Path, pts: FloatArray) {
        val n = pts.size / 2
        for (i in 0 until n - 1) {
            val before = maxOf(i - 1, 0)
            val after = minOf(i + 2, n - 1)
            val x1 = pts[i * 2]
            val y1 = pts[i * 2 + 1]
            val x2 = pts[(i + 1) * 2]
            val y2 = pts[(i + 1) * 2 + 1]
            path.cubicTo(
                x1 + (x2 - pts[before * 2]) / 6f, y1 + (y2 - pts[before * 2 + 1]) / 6f,
                x2 - (pts[after * 2] - x1) / 6f, y2 - (pts[after * 2 + 1] - y1) / 6f,
                x2, y2
            )
        }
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

    /** Shrinks [p]'s text size until [text] fits in [maxW], but not below [minSize]. */
    private fun fitSize(p: Paint, text: String, maxW: Float, minSize: Float) {
        while (p.measureText(text) > maxW && p.textSize > minSize) p.textSize = p.textSize - 1f
    }

    // ---- what the certificate says ----------------------------------------------------------

    /** The language id behind a course id ("my-python-0-1" is a custom syllabus of python). */
    internal fun baseLanguageId(courseId: String): String =
        if (Courses.isCustom(courseId)) courseId.split("-").getOrElse(1) { courseId } else courseId

    private fun isCustomSyllabus(c: Certificate): Boolean =
        Courses.isCustom(c.courseId) || c.courseName.contains("My Syllabus")

    /**
     * "Java Programming Language". HTML is a markup language, and a syllabus the student built from some
     * of the topics is named as such, because it does not cover the whole language.
     */
    internal fun courseTitle(c: Certificate): String {
        val name = c.courseName.substringBefore(" - ").replace("My Syllabus", "").trim().ifEmpty { c.courseName }
        return when {
            isCustomSyllabus(c) -> "$name Custom Syllabus"
            baseLanguageId(c.courseId) == "html" -> "$name Markup Language"
            else -> "$name Programming Language"
        }
    }

    internal fun bodyText(c: Certificate): String =
        "For successfully completing the comprehensive examination and demonstrating mastery in the " +
            "${courseTitle(c)} with ${c.scorePercent}% qualification score."

    private val logoCache = HashMap<String, Path?>()

    /**
     * The language's logo as a single-colour outline, read from assets/langlogos/svg/<id>.svg (traced from the
     * logo PNG of the same name, 256 x 256 view box). Null when the app has no logo for the language.
     */
    private fun logoFor(courseId: String): Path? {
        val base = baseLanguageId(courseId)
        if (logoCache.containsKey(base)) return logoCache[base]
        val path = try {
            val svg = Fonts.appContext()?.assets?.open("langlogos/svg/$base.svg")?.use { it.readBytes().toString(Charsets.UTF_8) }
            val d = svg?.let { Regex(" d=\"([^\"]+)\"").find(it)?.groupValues?.get(1) }
            if (d == null) null else PathParser.createPathFromPathData(d)
        } catch (e: Exception) {
            null
        }
        logoCache[base] = path
        return path
    }

    private fun monogram(base: String): String = when (base) {
        "kotlin" -> "Kt"
        "rust" -> "Rs"
        "cpp" -> "C++"
        "javascript" -> "JS"
        else -> base.take(2).replaceFirstChar { it.uppercase() }
    }

    // ---- drawing --------------------------------------------------------------------------------

    /**
     * The name on the certificate is the profile's current name, so a changed or corrected name shows on
     * certificates earned earlier too. A certificate that is not in the open profile keeps its saved name.
     */
    private fun holderName(c: Certificate): String {
        val current = AppState.name.trim()
        return if (current.isNotEmpty() && AppState.certs.any { it.id == c.id }) current else c.holder
    }

    private fun holderEmail(c: Certificate): String {
        val current = AppState.email.trim()
        return if (current.isNotEmpty() && AppState.certs.any { it.id == c.id }) current else c.email
    }

    private var sigCache: Triple<String, Long, Bitmap?>? = null

    /** The uploaded signature for this certificate, when the holder turned it on. Null means "write the name in script". */
    private fun signatureBitmap(c: Certificate): Bitmap? {
        if (!AppState.sigEnabled || AppState.certs.none { it.id == c.id }) return null
        val ctx = Fonts.appContext() ?: return null
        val f = signatureFile(ctx)
        if (!f.exists()) return null
        val cached = sigCache
        if (cached != null && cached.first == f.absolutePath && cached.second == f.lastModified()) return cached.third
        val bmp = try {
            BitmapFactory.decodeFile(f.absolutePath)
        } catch (e: Exception) {
            null
        }
        sigCache = Triple(f.absolutePath, f.lastModified(), bmp)
        return bmp
    }

    private fun drawSheet(canvas: Canvas) {
        canvas.drawColor(Color.WHITE)
        val navy = fill(NAVY)

        // The navy strip down the left side.
        val strip = Path()
        strip.moveTo(0f, 0f)
        strip.lineTo(LEFT_EDGE[0], LEFT_EDGE[1])
        smoothThrough(strip, LEFT_EDGE)
        strip.lineTo(0f, GRID_H)
        strip.close()
        canvas.drawPath(strip, navy)

        // The navy band across the top that sweeps down the right side.
        val band = Path()
        band.moveTo(BAND_EDGE[0], BAND_EDGE[1])
        smoothThrough(band, BAND_EDGE)
        band.lineTo(RIGHT_EDGE[0], RIGHT_EDGE[1])
        smoothThrough(band, RIGHT_EDGE)
        band.lineTo(GRID_W, GRID_H)
        band.lineTo(GRID_W, 0f)
        band.close()
        canvas.drawPath(band, navy)

        // The white cut-out in the top-right corner that holds the language logo.
        val cut = Path()
        cut.moveTo(977f, 0f)
        cut.lineTo(GRID_W, 0f)
        cut.lineTo(GRID_W, 212f)
        cut.lineTo(1116f, 212f)
        cut.lineTo(1135f, 125f)
        cut.lineTo(CUTOUT_CORNER[0], CUTOUT_CORNER[1])
        smoothThrough(cut, CUTOUT_CORNER)
        cut.close()
        canvas.drawPath(cut, fill(Color.WHITE))
    }

    private fun drawLogo(canvas: Canvas, c: Certificate) {
        val box = RectF(1032f, 16f, 1116f, 100f)
        val logo = logoFor(c.courseId)
        if (logo != null) {
            val scaled = Path(logo)
            val m = Matrix()
            m.setScale(box.width() / 256f, box.height() / 256f)
            m.postTranslate(box.left, box.top)
            scaled.transform(m)
            canvas.drawPath(scaled, fill(LOGO))
            return
        }
        // No logo file for this language: a navy tile with its short name.
        canvas.drawRoundRect(box, 18f, 18f, fill(LOGO))
        val text = monogram(baseLanguageId(c.courseId))
        val p = paint(40f, Color.WHITE, Fonts.robotoBold, 0f, Paint.Align.CENTER)
        fitSize(p, text, 66f, 14f)
        canvas.drawText(text, box.centerX(), box.centerY() + p.textSize * 0.355f, p)
    }

    private fun drawBadge(canvas: Canvas, percent: Int) {
        val cx = 221f
        val cy = 194f
        val navy = fill(NAVY)
        val white = fill(Color.WHITE)

        // Two ribbon tails under the badge, angled outwards.
        for (side in intArrayOf(-1, 1)) {
            canvas.save()
            val pivotX = cx + side * 22f
            canvas.rotate(-side * 14f, pivotX, cy + 44f)
            val tail = Path()
            tail.moveTo(pivotX - 20f, cy + 40f)
            tail.lineTo(pivotX + 20f, cy + 40f)
            tail.lineTo(pivotX + 20f, cy + 106f)
            tail.lineTo(pivotX, cy + 90f)
            tail.lineTo(pivotX - 20f, cy + 106f)
            tail.close()
            canvas.drawPath(tail, navy)
            val stripe = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.WHITE
                strokeWidth = 2.2f
                style = Paint.Style.STROKE
            }
            canvas.drawLine(pivotX - 9f, cy + 58f, pivotX - 9f, cy + 92f, stripe)
            canvas.restore()
        }

        // The scalloped disc.
        val disc = Path()
        val steps = 360
        for (i in 0..steps) {
            val a = Math.PI * 2 * i / steps
            val r = 64.0 + 2.6 * Math.cos(a * 22)
            val x = cx + (r * Math.cos(a)).toFloat()
            val y = cy + (r * Math.sin(a)).toFloat()
            if (i == 0) disc.moveTo(x, y) else disc.lineTo(x, y)
        }
        disc.close()
        canvas.drawPath(disc, navy)

        // A thin ring, laurel leaves on both sides, three stars on top and one below.
        val ring = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            style = Paint.Style.STROKE
            strokeWidth = 1.5f
        }
        canvas.drawCircle(cx, cy, 57f, ring)
        for (side in intArrayOf(-1, 1)) {
            for (k in 0 until 9) {
                val deg = 118.0 + k * 15.0
                val phi = if (side < 0) deg else 180.0 - deg
                val rad = Math.toRadians(phi)
                canvas.save()
                canvas.translate(cx + (47.0 * Math.cos(rad)).toFloat(), cy + (47.0 * Math.sin(rad)).toFloat())
                canvas.rotate((phi + 90.0 + side * -25.0).toFloat())
                canvas.drawOval(RectF(-2.7f, -6.2f, 2.7f, 6.2f), white)
                canvas.restore()
            }
        }
        star(canvas, cx, cy - 50f, 6.5f, Color.WHITE)
        star(canvas, cx - 19f, cy - 46f, 5f, Color.WHITE)
        star(canvas, cx + 19f, cy - 46f, 5f, Color.WHITE)
        star(canvas, cx, cy + 50f, 6f, Color.WHITE)

        // The real score.
        val score = "$percent%"
        val big = paint(31f, Color.WHITE, Fonts.robotoBold, 0f, Paint.Align.CENTER)
        fitSize(big, score, 80f, 18f)
        canvas.drawText(score, cx, 203f, big)
        canvas.drawText("SCORE", cx, 220f, paint(15.5f, Color.WHITE, Fonts.robotoRegular, 0.05f, Paint.Align.CENTER))
    }

    fun draw(canvas: Canvas, c: Certificate) {
        canvas.save()
        canvas.scale(W / GRID_W, H / GRID_H)
        drawSheet(canvas)
        drawLogo(canvas, c)
        drawBadge(canvas, c.scorePercent)

        // Heading and language, white on the navy band.
        val heading = paint(41f, Color.WHITE, Fonts.robotoBold, 0.215f)
        canvas.drawText("CERTIFICATE", 489f, 129f, heading)
        canvas.drawText("OF COMPLETION", 489f, 171f, heading)
        val subtitle = paint(23f, Color.WHITE, Fonts.robotoRegular)
        val language = courseTitle(c).uppercase()
        fitSize(subtitle, language, 450f, 12f)
        canvas.drawText(language, 489f, 209f, subtitle)

        // Recipient.
        val small = paint(16.5f, BLACK, Fonts.robotoRegular)
        canvas.drawText("THIS IS", 184f, 469f, small)
        canvas.drawText("PROUDLY PRESENTED TO", 184f, 493f, small)
        val name = holderName(c).uppercase()
        val namePaint = paint(63f, NAVY, Fonts.robotoBold)
        fitSize(namePaint, name, 700f, 26f)
        canvas.drawText(name, 183f, 571f, namePaint)

        val body = paint(15.5f, BLACK, Fonts.robotoRegular)
        var y = 609f
        for (line in wrapLines(bodyText(c), body, 590f).take(3)) {
            canvas.drawText(line, 184f, y, body)
            y += 23f
        }

        // Left block: the holder's signature (an uploaded image, or the name in script), the email and the date.
        val sig = signatureBitmap(c)
        if (sig != null) {
            val scale = minOf(185f / sig.width, 54f / sig.height)
            val w = sig.width * scale
            val h = sig.height * scale
            val dst = RectF(185f, 768f - h, 185f + w, 768f)
            canvas.drawBitmap(sig, null, dst, Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG))
        } else {
            val nameScript = paint(44f, BLACK, Fonts.script)
            val signName = holderName(c)
            fitSize(nameScript, signName, 182f, 16f)
            canvas.drawText(signName, 185f, 762f, nameScript)
        }
        val leftRule = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = RULE
            strokeWidth = 1.6f
        }
        canvas.drawLine(185f, 774.5f, 370f, 774.5f, leftRule)
        val emailPaint = paint(14.8f, BLACK, Fonts.poppinsBold)
        val email = holderEmail(c)
        fitSize(emailPaint, email, 260f, 8f)
        canvas.drawText(email, 184f, 798f, emailPaint)
        val label = paint(11f, BLACK, Fonts.poppinsBold)
        val dateLabel = "Certified Date:"
        canvas.drawText(dateLabel, 184f, 819f, label)
        val dateText = SimpleDateFormat("d MMM yyyy", Locale.ENGLISH).format(Date(c.issuedMillis))
        canvas.drawText(dateText, 184f + label.measureText(dateLabel) + 4f, 819f, paint(11f, BLACK, Fonts.poppinsRegular))

        // Right block: the Cracked signature.
        canvas.drawText("Cracked", 463f, 764f, paint(46f, BLACK, Fonts.script))
        val rule = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = RULE
            strokeWidth = 1.6f
        }
        canvas.drawLine(462f, 774.5f, 648f, 774.5f, rule)
        canvas.drawText("Cracked Learning", 463f, 798f, paint(14.8f, BLACK, Fonts.poppinsBold))
        canvas.drawText("Course Authority", 463f, 819f, paint(12f, GREY, Fonts.poppinsRegular))
        canvas.restore()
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
