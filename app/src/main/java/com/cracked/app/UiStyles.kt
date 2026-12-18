package com.cracked.app

import android.graphics.Paint as AndroidPaint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import kotlinx.coroutines.launch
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
    StyleDef("liquid", "Liquid Glass", "Ray-traced glass that bends the light behind it, with a bright rim. Press it and it swells under your finger. Full effect on Android 13 and newer.", 26.dp, false),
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
internal fun Modifier.softShadow(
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
    small: Boolean = false,
    /** Touch source of the element, so Liquid Glass can follow the finger. Other styles ignore it. */
    source: MutableInteractionSource? = null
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

        "liquid" -> this.liquidGlassSurface(p, face, shape, plain, k, source)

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

/** Height of the line under screen titles and above the dock. */
fun StyleDef.ruleHeight(): Dp = when (id) {
    "brutal", "maximal" -> 3.dp
    "cyber" -> 2.dp
    "minimal" -> 1.dp
    else -> 0.dp
}

fun StyleDef.ruleColor(p: Palette): Color = when (id) {
    "cyber" -> p.accent
    "brutal", "maximal" -> p.fg
    else -> p.fg.copy(alpha = 0.18f)
}

/**
 * Background of a full-width bar: the screen header ([top] = true) or the bottom dock.
 * Brutalist styles keep the plain look with a heavy rule. Other styles get their own surface,
 * depth, glass, glow or elevation, with rounded inner corners where the style uses them.
 */
fun Modifier.styledBar(st: StyleDef, p: Palette, top: Boolean): Modifier {
    val r = when (st.id) {
        "clay" -> 26.dp
        "bento" -> 22.dp
        "glass" -> 20.dp
        "liquid" -> 24.dp
        "neu" -> 20.dp
        else -> 0.dp
    }
    val shape: Shape = if (top) {
        RoundedCornerShape(topStart = 0.dp, topEnd = 0.dp, bottomStart = r, bottomEnd = r)
    } else {
        RoundedCornerShape(topStart = r, topEnd = r, bottomStart = 0.dp, bottomEnd = 0.dp)
    }
    val dy = if (top) 5.dp else (-5).dp
    return when (st.id) {
        "brutal", "maximal" -> if (top) this else this.background(p.surface)

        "minimal" -> this.background(p.bg)

        "flat" -> this.background(lerp(p.bg, p.fg, 0.07f))

        "glass" -> this
            .softShadow(shape, Color.Black.copy(alpha = 0.18f), 18.dp, 0.dp, dy, p.surface.copy(alpha = 0.4f))
            .background(
                Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.5f), Color.White.copy(alpha = 0.12f))),
                shape
            )
            .border(
                1.dp,
                Brush.linearGradient(listOf(Color.White.copy(alpha = 0.9f), Color.White.copy(alpha = 0.2f))),
                shape
            )

        "liquid" -> this.liquidGlassBar(p, shape, dy.value)

        "neu" -> {
            val lightBg = p.bg.luminance() > 0.5f
            val darkShade = if (lightBg) Color.Black.copy(alpha = 0.28f) else Color.Black.copy(alpha = 0.75f)
            val lightShade = if (lightBg) Color.White.copy(alpha = 0.95f) else Color.White.copy(alpha = 0.08f)
            this
                .softShadow(shape, darkShade, 12.dp, 0.dp, dy, p.bg)
                .softShadow(shape, lightShade, 12.dp, 0.dp, -dy, p.bg)
                .background(p.bg, shape)
        }

        "clay" -> this
            .softShadow(shape, lerp(p.surface, Color.Black, 0.5f).copy(alpha = 0.45f), 20.dp, 0.dp, dy, p.surface)
            .background(
                Brush.verticalGradient(listOf(lerp(p.surface, Color.White, 0.35f), p.surface, lerp(p.surface, Color.Black, 0.1f))),
                shape
            )
            .border(2.dp, Color.White.copy(alpha = 0.55f), shape)

        "bento" -> this
            .softShadow(shape, Color.Black.copy(alpha = 0.12f), 10.dp, 0.dp, 3.dp, p.surface)
            .background(p.surface, shape)
            .border(1.dp, p.fg.copy(alpha = 0.14f), shape)

        "material" -> this
            .softShadow(shape, Color.Black.copy(alpha = 0.32f), 8.dp, 0.dp, if (top) 4.dp else (-4).dp, p.surface)
            .background(p.surface, shape)

        "cyber" -> this
            .softShadow(shape, p.accent.copy(alpha = 0.7f), 16.dp, 0.dp, 0.dp, p.surface)
            .background(p.surface, shape)

        else -> this.background(p.surface, shape)
    }
}


/**
 * The earlier Liquid Glass drawing: a frosted, tinted surface with a bright edge. It is what phones
 * older than Android 13 get, and what the style falls back to if the glass shader ever fails.
 */
internal fun Modifier.legacyLiquidSurface(p: Palette, face: Color, shape: Shape, plain: Boolean, k: Float): Modifier {
    val lightBg = p.bg.luminance() > 0.5f
    val tint = if (plain) lerp(face, p.accent, 0.12f) else face
    val glassFace = tint.copy(alpha = if (plain) 0.30f else 0.72f)
    return this
        .softShadow(
            shape, Color.Black.copy(alpha = if (lightBg) 0.20f else 0.50f),
            26.dp * k, 0.dp, 10.dp * k, glassFace
        )
        .background(
            Brush.verticalGradient(
                listOf(
                    Color.White.copy(alpha = if (lightBg) 0.62f else 0.30f),
                    Color.White.copy(alpha = 0.05f),
                    tint.copy(alpha = 0.22f)
                )
            ),
            shape
        )
        .border(
            1.2.dp,
            Brush.linearGradient(
                listOf(
                    Color.White.copy(alpha = 1f), Color.White.copy(alpha = 0.10f),
                    Color.White.copy(alpha = 0.04f), Color.White.copy(alpha = 0.70f)
                )
            ),
            shape
        )
        .drawBehind {
            // The bright specular streak along the top edge and a faint one along the bottom.
            val top = 3.dp.toPx()
            drawLine(
                Brush.horizontalGradient(
                    listOf(Color.Transparent, Color.White.copy(alpha = 0.95f), Color.Transparent),
                    startX = size.width * 0.10f, endX = size.width * 0.90f
                ),
                Offset(size.width * 0.10f, top), Offset(size.width * 0.90f, top),
                strokeWidth = 1.6.dp.toPx(), cap = StrokeCap.Round
            )
            drawLine(
                Brush.horizontalGradient(
                    listOf(Color.Transparent, Color.White.copy(alpha = 0.35f), Color.Transparent),
                    startX = size.width * 0.25f, endX = size.width * 0.75f
                ),
                Offset(size.width * 0.25f, size.height - top), Offset(size.width * 0.75f, size.height - top),
                strokeWidth = 1.dp.toPx(), cap = StrokeCap.Round
            )
        }
}

/** The earlier Liquid Glass bar drawing; see [legacyLiquidSurface]. */
internal fun Modifier.legacyLiquidBar(p: Palette, shape: Shape, dy: Dp): Modifier {
    return this
        .softShadow(shape, Color.Black.copy(alpha = 0.22f), 22.dp, 0.dp, dy, p.surface.copy(alpha = 0.30f))
        .background(
            Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.46f), Color.White.copy(alpha = 0.06f))),
            shape
        )
        .border(
            1.2.dp,
            Brush.linearGradient(listOf(Color.White.copy(alpha = 1f), Color.White.copy(alpha = 0.08f), Color.White.copy(alpha = 0.6f))),
            shape
        )
}

/**
 * Liquid Glass touch effect: rings spread from the finger like a droplet landing on water,
 * clipped to the surface. Does nothing unless [wanted] is true and the glass scene is not running.
 */
@Composable
fun Modifier.liquidRipple(source: MutableInteractionSource, wanted: Boolean, corner: Dp = 26.dp): Modifier {
    // The real glass has its own press response; the droplet rings are only for the fallback look.
    val on = wanted && LocalGlassScene.current == null
    var at by remember { mutableStateOf(Offset.Zero) }
    val t = remember { Animatable(1f) }
    LaunchedEffect(source, on) {
        if (on) {
            source.interactions.collect { i ->
                if (i is PressInteraction.Press) {
                    at = i.pressPosition
                    t.snapTo(0f)
                    launch { t.animateTo(1f, tween(760, easing = LinearOutSlowInEasing)) }
                }
            }
        }
    }
    if (!on) return this
    return this.drawWithContent {
        drawContent()
        val v = t.value
        if (v < 1f) {
            val reach = size.maxDimension * 0.9f
            val clip = Path().apply {
                addRoundRect(RoundRect(0f, 0f, size.width, size.height, CornerRadius(corner.toPx())))
            }
            clipPath(clip) {
                val r1 = reach * v
                drawCircle(Color.White.copy(alpha = 0.22f * (1f - v)), r1, at)
                drawCircle(Color.White.copy(alpha = 0.85f * (1f - v)), r1, at, style = Stroke(width = 2.4.dp.toPx() * (1f - v) + 0.6f))
                if (v > 0.18f) {
                    val r2 = reach * (v - 0.18f) * 0.8f
                    drawCircle(Color.White.copy(alpha = 0.5f * (1f - v)), r2, at, style = Stroke(width = 1.6.dp.toPx() * (1f - v) + 0.5f))
                }
            }
        }
    }
}
