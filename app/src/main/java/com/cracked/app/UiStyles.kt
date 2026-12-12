package com.cracked.app

import android.graphics.Paint as AndroidPaint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * One visual design style. The style changes how surfaces are drawn (cards, buttons, chips, fields):
 * corner shape, border, shadow and depth. Colours still come from the chosen theme.
 */
class StyleDef(
    val id: String,
    val label: String,
    val blurb: String,
    val corner: Dp,
    /** True when the style draws a hard offset shadow behind a card (the brutalist look). */
    val hard: Boolean
)

val UI_STYLES: List<StyleDef> = listOf(
    StyleDef("minimal", "Minimalism", "Clean hairlines, lots of air, no shadows.", 6.dp, false),
    StyleDef("maximal", "Maximalism", "Thick borders, double colour shadows, round and loud.", 20.dp, true),
    StyleDef("glass", "Glassmorphism", "Frosted see-through cards floating over a colour glow.", 18.dp, false),
    StyleDef("neu", "Neumorphism", "Soft cards that look pushed out of the background.", 18.dp, false),
    StyleDef("clay", "Claymorphism", "Puffy, very round 3D clay with soft depth.", 28.dp, false),
    StyleDef("brutal", "Neo-Brutalism", "Thick ink borders and hard offset shadows. The original look.", 12.dp, true),
    StyleDef("flat", "Flat Design", "Solid colour blocks. No borders and no shadows.", 8.dp, false),
    StyleDef("bento", "Bento UI", "Big rounded tiles with soft outlines.", 24.dp, false),
    StyleDef("material", "Material Design", "Cards lifted off the page with soft shadows.", 12.dp, false),
    StyleDef("cyber", "Cyberpunk", "Dark neon theme, glowing outlines and cut corners.", 4.dp, false)
)

fun styleById(id: String): StyleDef = UI_STYLES.firstOrNull { it.id == id } ?: UI_STYLES.first { it.id == "brutal" }

val LocalStyle = staticCompositionLocalOf { UI_STYLES.first { it.id == "brutal" } }

/** The shape of cards. [k] makes it smaller for small things such as chips. */
fun StyleDef.shape(k: Float = 1f): Shape =
    if (id == "cyber") {
        CutCornerShape(topStart = 12.dp * k, topEnd = 0.dp, bottomEnd = 12.dp * k, bottomStart = 0.dp)
    } else {
        RoundedCornerShape(corner * k)
    }

/** The cyberpunk style always uses its own neon colours, whatever theme is picked. */
fun cyberPalette(): Palette = Palette(
    bg = Color(0xFF07071A),
    fg = Color(0xFFE6F7FF),
    dim = Color(0xFF8A96BD),
    surface = Color(0xFF11112B),
    accent = Color(0xFF00F0FF),
    accent2 = Color(0xFFFF2BD6),
    onAccent = Color(0xFF001018),
    onAccent2 = Color(0xFF1A0016)
)

/** Draws [shape] filled with [fill], with a blurred shadow behind it. Used by the soft styles. */
private fun Modifier.softShadow(
    shape: Shape,
    shadowColor: Color,
    blur: Dp,
    dx: Dp,
    dy: Dp,
    fill: Color
): Modifier = this.drawBehind {
    val outline = shape.createOutline(size, layoutDirection, this)
    val path = Path()
    when (outline) {
        is Outline.Generic -> path.addPath(outline.path)
        is Outline.Rounded -> path.addRoundRect(outline.roundRect)
        is Outline.Rectangle -> path.addRect(outline.rect)
    }
    val paint = AndroidPaint(AndroidPaint.ANTI_ALIAS_FLAG)
    paint.color = fill.toArgb()
    paint.setShadowLayer(blur.toPx(), dx.toPx(), dy.toPx(), shadowColor.toArgb())
    drawIntoCanvas { it.nativeCanvas.drawPath(path.asAndroidPath(), paint) }
}

/**
 * Paints a surface (face, border and shadow) for the current style.
 * [face] is the fill colour. [p] is the palette outside the surface. [small] softens shadows for chips and tiles.
 */
fun Modifier.styledSurface(
    st: StyleDef,
    p: Palette,
    face: Color,
    shape: Shape,
    small: Boolean = false
): Modifier {
    val plain = face == p.surface
    val k = if (small) 0.45f else 1f
    return when (st.id) {
        "brutal", "maximal" -> this.background(face, shape).border(3.dp, p.fg, shape)

        "minimal" -> this.background(face, shape).border(1.dp, p.fg.copy(alpha = 0.25f), shape)

        "flat" -> this.background(if (plain) lerp(p.bg, p.fg, 0.07f) else face, shape)

        "bento" -> this
            .softShadow(shape, Color.Black.copy(alpha = 0.12f), 10.dp * k, 0.dp, 3.dp * k, face)
            .background(face, shape)
            .border(1.dp, p.fg.copy(alpha = 0.14f), shape)

        "material" -> this
            .softShadow(shape, Color.Black.copy(alpha = 0.32f), 8.dp * k, 0.dp, 4.dp * k, face)
            .background(face, shape)

        "glass" -> {
            val glassFace = face.copy(alpha = if (plain) 0.42f else 0.72f)
            this
                .softShadow(shape, Color.Black.copy(alpha = 0.22f), 22.dp * k, 0.dp, 8.dp * k, glassFace)
                .background(
                    Brush.linearGradient(listOf(Color.White.copy(alpha = 0.42f), Color.White.copy(alpha = 0.06f))),
                    shape
                )
                .border(
                    1.dp,
                    Brush.linearGradient(listOf(Color.White.copy(alpha = 0.95f), Color.White.copy(alpha = 0.18f))),
                    shape
                )
        }

        "neu" -> {
            val base = if (plain) p.bg else face
            val lightBg = p.bg.luminance() > 0.5f
            val darkShade = if (lightBg) Color.Black.copy(alpha = 0.30f) else Color.Black.copy(alpha = 0.75f)
            val lightShade = if (lightBg) Color.White.copy(alpha = 0.95f) else Color.White.copy(alpha = 0.08f)
            this
                .softShadow(shape, darkShade, 12.dp * k, 6.dp * k, 6.dp * k, base)
                .softShadow(shape, lightShade, 12.dp * k, (-6).dp * k, (-6).dp * k, base)
                .background(base, shape)
        }

        "clay" -> this
            .softShadow(shape, lerp(face, Color.Black, 0.5f).copy(alpha = 0.5f), 22.dp * k, 0.dp, 10.dp * k, face)
            .background(
                Brush.verticalGradient(
                    listOf(lerp(face, Color.White, 0.38f), face, lerp(face, Color.Black, 0.12f))
                ),
                shape
            )
            .border(2.dp, Color.White.copy(alpha = 0.55f), shape)

        "cyber" -> this
            .softShadow(shape, p.accent.copy(alpha = 0.75f), 14.dp * k, 0.dp, 0.dp, face)
            .background(face, shape)
            .border(2.dp, p.accent, shape)

        else -> this.background(face, shape).border(3.dp, p.fg, shape)
    }
}

/** Height of the line under screen titles. */
fun StyleDef.ruleHeight(): Dp = when (id) {
    "brutal", "maximal" -> 3.dp
    "cyber" -> 2.dp
    "minimal" -> 1.dp
    else -> 1.dp
}
