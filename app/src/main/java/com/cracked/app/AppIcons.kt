package com.cracked.app

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Simple line icons drawn in code, so the app needs no icon library. */
enum class AppIcon { LEARN, COMPILER, QUIZ, CERT, PEN, COVER, SYLLABUS, CHECK, LESSON, PROBLEM }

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

private data class LangBadge(val mono: String, val bg: Color, val fg: Color)

private fun badgeFor(courseId: String): LangBadge {
    val base = if (Courses.isCustom(courseId)) courseId.split("-").getOrElse(1) { courseId } else courseId
    return when (base) {
        "python" -> LangBadge("Py", Color(0xFF3776AB), Color(0xFFFFD43B))
        "java" -> LangBadge("Jv", Color(0xFFE76F00), Color.White)
        "javascript" -> LangBadge("JS", Color(0xFFF7DF1E), Color(0xFF1A1A1A))
        "html" -> LangBadge("</>", Color(0xFFE34F26), Color.White)
        "rust" -> LangBadge("Rs", Color(0xFF8A3B12), Color(0xFFFFE0C2))
        "kotlin" -> LangBadge("Kt", Color(0xFF7F52FF), Color.White)
        else -> LangBadge("</>", Color(0xFF444444), Color.White)
    }
}

/** A coloured monogram tile for a programming language (an original badge, not the official logo). */
@Composable
fun LangMark(courseId: String, size: Dp = 54.dp) {
    val b = badgeFor(courseId)
    val p = LocalPalette.current
    Box(
        Modifier
            .size(size)
            .background(b.bg, RoundedCornerShape(12.dp))
            .border(3.dp, p.fg, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        BText(b.mono, if (b.mono.length > 2) 15.sp else 20.sp, FontWeight.Black, color = b.fg)
    }
}
