package com.cracked.app

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Simple line icons drawn in code, so the app needs no icon library. */
enum class AppIcon { LEARN, COMPILER, QUIZ, CERT, PEN, COVER, SYLLABUS, CHECK, LESSON, PROBLEM, SNAKE, CUBE, BRACES, TAGS, GEAR, FACETS }

@Composable
fun LineIcon(icon: AppIcon, color: Color, size: Dp = 30.dp) {
    Canvas(Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val stroke = Stroke(width = w * 0.085f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        fun p(x: Float, y: Float) = Offset(w * x, h * y)
        when (icon) {
            AppIcon.LEARN -> {
                // open book
                val left = Path().apply {
                    moveTo(w * 0.5f, h * 0.25f); lineTo(w * 0.5f, h * 0.82f)
                    cubicTo(w * 0.35f, h * 0.7f, w * 0.2f, h * 0.7f, w * 0.1f, h * 0.74f)
                    lineTo(w * 0.1f, h * 0.2f)
                    cubicTo(w * 0.2f, h * 0.16f, w * 0.35f, h * 0.16f, w * 0.5f, h * 0.25f)
                }
                val right = Path().apply {
                    moveTo(w * 0.5f, h * 0.25f); lineTo(w * 0.5f, h * 0.82f)
                    cubicTo(w * 0.65f, h * 0.7f, w * 0.8f, h * 0.7f, w * 0.9f, h * 0.74f)
                    lineTo(w * 0.9f, h * 0.2f)
                    cubicTo(w * 0.8f, h * 0.16f, w * 0.65f, h * 0.16f, w * 0.5f, h * 0.25f)
                }
                drawPath(left, color, style = stroke)
                drawPath(right, color, style = stroke)
            }
            AppIcon.COMPILER -> {
                drawRoundRect(color, p(0.1f, 0.18f), Size(w * 0.8f, h * 0.64f), androidx.compose.ui.geometry.CornerRadius(w * 0.1f), style = stroke)
                val chevron = Path().apply {
                    moveTo(w * 0.28f, h * 0.38f); lineTo(w * 0.44f, h * 0.5f); lineTo(w * 0.28f, h * 0.62f)
                }
                drawPath(chevron, color, style = stroke)
                drawLine(color, p(0.52f, 0.64f), p(0.72f, 0.64f), stroke.width, StrokeCap.Round)
            }
            AppIcon.QUIZ -> {
                val bolt = Path().apply {
                    moveTo(w * 0.58f, h * 0.08f); lineTo(w * 0.25f, h * 0.55f); lineTo(w * 0.48f, h * 0.55f)
                    lineTo(w * 0.4f, h * 0.92f); lineTo(w * 0.76f, h * 0.4f); lineTo(w * 0.52f, h * 0.4f); close()
                }
                drawPath(bolt, color, style = stroke)
            }
            AppIcon.CERT -> {
                drawCircle(color, w * 0.26f, p(0.5f, 0.38f), style = stroke)
                val ribbonL = Path().apply { moveTo(w * 0.36f, h * 0.58f); lineTo(w * 0.28f, h * 0.92f); lineTo(w * 0.5f, h * 0.8f); lineTo(w * 0.72f, h * 0.92f); lineTo(w * 0.64f, h * 0.58f) }
                drawPath(ribbonL, color, style = stroke)
            }
            AppIcon.PEN -> {
                val pen = Path().apply {
                    moveTo(w * 0.16f, h * 0.84f); lineTo(w * 0.2f, h * 0.64f); lineTo(w * 0.68f, h * 0.16f)
                    lineTo(w * 0.84f, h * 0.32f); lineTo(w * 0.36f, h * 0.8f); close()
                }
                drawPath(pen, color, style = stroke)
                drawLine(color, p(0.58f, 0.26f), p(0.74f, 0.42f), stroke.width, StrokeCap.Round)
            }
            AppIcon.COVER -> {
                drawRoundRect(color, p(0.2f, 0.1f), Size(w * 0.6f, h * 0.8f), androidx.compose.ui.geometry.CornerRadius(w * 0.08f), style = stroke)
                drawCircle(color, w * 0.1f, p(0.5f, 0.34f), style = stroke)
                drawLine(color, p(0.34f, 0.56f), p(0.66f, 0.56f), stroke.width, StrokeCap.Round)
                drawLine(color, p(0.34f, 0.72f), p(0.58f, 0.72f), stroke.width, StrokeCap.Round)
            }
            AppIcon.SYLLABUS -> {
                for (i in 0..2) {
                    val y = 0.24f + i * 0.26f
                    val tick = Path().apply { moveTo(w * 0.12f, h * y); lineTo(w * 0.19f, h * (y + 0.06f)); lineTo(w * 0.3f, h * (y - 0.07f)) }
                    drawPath(tick, color, style = stroke)
                    drawLine(color, p(0.42f, y), p(0.88f, y), stroke.width, StrokeCap.Round)
                }
            }
            AppIcon.CHECK -> {
                val tick = Path().apply { moveTo(w * 0.18f, h * 0.54f); lineTo(w * 0.42f, h * 0.76f); lineTo(w * 0.84f, h * 0.26f) }
                drawPath(tick, color, style = Stroke(width = w * 0.12f, cap = StrokeCap.Round, join = StrokeJoin.Round))
            }
            AppIcon.LESSON -> {
                drawRoundRect(color, p(0.2f, 0.1f), Size(w * 0.6f, h * 0.8f), androidx.compose.ui.geometry.CornerRadius(w * 0.08f), style = stroke)
                for (i in 0..2) drawLine(color, p(0.34f, 0.32f + i * 0.18f), p(0.66f, 0.32f + i * 0.18f), stroke.width, StrokeCap.Round)
            }
            AppIcon.SNAKE -> {
                val body = Path().apply {
                    moveTo(w * 0.82f, h * 0.18f)
                    cubicTo(w * 0.5f, h * 0.0f, w * 0.18f, h * 0.2f, w * 0.34f, h * 0.4f)
                    cubicTo(w * 0.5f, h * 0.58f, w * 0.78f, h * 0.5f, w * 0.78f, h * 0.7f)
                    cubicTo(w * 0.78f, h * 0.92f, w * 0.4f, h * 1.0f, w * 0.16f, h * 0.82f)
                }
                drawPath(body, color, style = Stroke(width = w * 0.12f, cap = StrokeCap.Round, join = StrokeJoin.Round))
                drawCircle(color, w * 0.05f, p(0.7f, 0.2f))
            }
            AppIcon.CUBE -> {
                val top = Path().apply { moveTo(w * 0.5f, h * 0.1f); lineTo(w * 0.88f, h * 0.3f); lineTo(w * 0.5f, h * 0.5f); lineTo(w * 0.12f, h * 0.3f); close() }
                val left = Path().apply { moveTo(w * 0.12f, h * 0.3f); lineTo(w * 0.12f, h * 0.7f); lineTo(w * 0.5f, h * 0.9f); lineTo(w * 0.5f, h * 0.5f) }
                val right = Path().apply { moveTo(w * 0.88f, h * 0.3f); lineTo(w * 0.88f, h * 0.7f); lineTo(w * 0.5f, h * 0.9f) }
                drawPath(top, color, style = stroke)
                drawPath(left, color, style = stroke)
                drawPath(right, color, style = stroke)
            }
            AppIcon.BRACES -> {
                val l = Path().apply {
                    moveTo(w * 0.38f, h * 0.14f)
                    cubicTo(w * 0.22f, h * 0.14f, w * 0.3f, h * 0.46f, w * 0.14f, h * 0.5f)
                    cubicTo(w * 0.3f, h * 0.54f, w * 0.22f, h * 0.86f, w * 0.38f, h * 0.86f)
                }
                val r = Path().apply {
                    moveTo(w * 0.62f, h * 0.14f)
                    cubicTo(w * 0.78f, h * 0.14f, w * 0.7f, h * 0.46f, w * 0.86f, h * 0.5f)
                    cubicTo(w * 0.7f, h * 0.54f, w * 0.78f, h * 0.86f, w * 0.62f, h * 0.86f)
                }
                drawPath(l, color, style = stroke)
                drawPath(r, color, style = stroke)
            }
            AppIcon.TAGS -> {
                val l = Path().apply { moveTo(w * 0.32f, h * 0.24f); lineTo(w * 0.08f, h * 0.5f); lineTo(w * 0.32f, h * 0.76f) }
                val r = Path().apply { moveTo(w * 0.68f, h * 0.24f); lineTo(w * 0.92f, h * 0.5f); lineTo(w * 0.68f, h * 0.76f) }
                drawPath(l, color, style = stroke)
                drawPath(r, color, style = stroke)
                drawLine(color, p(0.56f, 0.2f), p(0.44f, 0.8f), stroke.width, StrokeCap.Round)
            }
            AppIcon.GEAR -> {
                drawCircle(color, w * 0.16f, p(0.5f, 0.5f), style = stroke)
                for (i in 0 until 8) {
                    val a = Math.toRadians(i * 45.0)
                    val c = Math.cos(a).toFloat()
                    val s = Math.sin(a).toFloat()
                    drawLine(color, p(0.5f + c * 0.3f, 0.5f + s * 0.3f), p(0.5f + c * 0.42f, 0.5f + s * 0.42f), w * 0.12f, StrokeCap.Round)
                }
                drawCircle(color, w * 0.3f, p(0.5f, 0.5f), style = stroke)
            }
            AppIcon.FACETS -> {
                val outer = Path().apply { moveTo(w * 0.12f, h * 0.12f); lineTo(w * 0.88f, h * 0.12f); lineTo(w * 0.5f, h * 0.5f); lineTo(w * 0.88f, h * 0.88f); lineTo(w * 0.12f, h * 0.88f); close() }
                drawPath(outer, color, style = stroke)
                drawLine(color, p(0.12f, 0.12f), p(0.5f, 0.5f), stroke.width, StrokeCap.Round)
            }
            AppIcon.PROBLEM -> {
                val q = Path().apply {
                    moveTo(w * 0.3f, h * 0.34f)
                    cubicTo(w * 0.3f, h * 0.1f, w * 0.7f, h * 0.1f, w * 0.7f, h * 0.34f)
                    cubicTo(w * 0.7f, h * 0.5f, w * 0.5f, h * 0.5f, w * 0.5f, h * 0.66f)
                }
                drawPath(q, color, style = stroke)
                drawCircle(color, w * 0.04f, p(0.5f, 0.86f))
            }
        }
    }
}

private data class LangBadge(val icon: AppIcon, val bg: Color, val fg: Color)

private fun badgeFor(courseId: String): LangBadge {
    val base = if (Courses.isCustom(courseId)) courseId.split("-").getOrElse(1) { courseId } else courseId
    return when (base) {
        "python" -> LangBadge(AppIcon.SNAKE, Color(0xFF3776AB), Color(0xFFFFD43B))
        "java" -> LangBadge(AppIcon.CUBE, Color(0xFFE76F00), Color.White)
        "javascript" -> LangBadge(AppIcon.BRACES, Color(0xFFF7DF1E), Color(0xFF1A1A1A))
        "html" -> LangBadge(AppIcon.TAGS, Color(0xFFE34F26), Color.White)
        "rust" -> LangBadge(AppIcon.GEAR, Color(0xFF8A3B12), Color(0xFFFFE0C2))
        "c" -> LangBadge(AppIcon.TAGS, Color(0xFF00599C), Color.White)
        "cpp" -> LangBadge(AppIcon.TAGS, Color(0xFF004482), Color.White)
        "kotlin" -> LangBadge(AppIcon.FACETS, Color(0xFF7F52FF), Color.White)
        else -> LangBadge(AppIcon.TAGS, Color(0xFF444444), Color.White)
    }
}

/** Loads assets/langlogos/<language>.png if the owner added one. Returns null when there is none. */
@Composable
private fun rememberLogoFile(courseId: String): androidx.compose.ui.graphics.ImageBitmap? {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    val base = if (Courses.isCustom(courseId)) courseId.split("-").getOrElse(1) { courseId } else courseId
    return androidx.compose.runtime.remember(base) {
        try {
            ctx.assets.open("langlogos/$base.png").use {
                android.graphics.BitmapFactory.decodeStream(it)?.asImageBitmap()
            }
        } catch (e: Exception) {
            null
        }
    }
}

/**
 * A tile for a programming language. It shows a logo picture when one is placed in
 * app/src/main/assets/langlogos/<language>.png, otherwise a coloured tile with a simple symbol.
 */
@Composable
fun LangMark(courseId: String, size: Dp = 54.dp) {
    val b = badgeFor(courseId)
    val p = LocalPalette.current
    val logo = rememberLogoFile(courseId)
    val st = LocalStyle.current
    val shape = st.shape(0.95f)
    // The logo artwork stays the same. Only the frame around it follows the active UI style:
    // hard offset shadow for the brutalist styles, soft depth, glass, clay or neon for the others.
    Box(Modifier.size(size + 6.dp)) {
        if (st.hard) {
            Box(
                Modifier
                    .padding(start = 5.dp, top = 5.dp)
                    .size(size)
                    .background(p.accent, shape)
                    .border(3.dp, p.fg, shape)
            )
        }
        Box(
            Modifier
                .size(size)
                .styledSurface(st, p, if (logo != null) Color.White else b.bg, shape, small = true),
            contentAlignment = Alignment.Center
        ) {
            if (logo != null) {
                androidx.compose.foundation.Image(logo, null, Modifier.size(size * 0.7f))
            } else {
                LineIcon(b.icon, b.fg, size * 0.58f)
            }
        }
    }
}
