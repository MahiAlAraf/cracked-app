package com.cracked.app

import android.content.Context
import android.graphics.BitmapFactory
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.PointMode
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.io.File
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class Palette(
    /** Page background. */
    val bg: Color,
    /** Ink: text, borders and hard shadows. */
    val fg: Color,
    /** Secondary text. */
    val dim: Color,
    /** Card and field background. */
    val surface: Color,
    /** Main bright colour: filled buttons, selected chips, progress. */
    val accent: Color,
    /** Second bright colour: number tiles, stat boxes, labels. */
    val accent2: Color,
    /** Text colour that is readable on [accent]. */
    val onAccent: Color,
    /** Text colour that is readable on [accent2]. */
    val onAccent2: Color
)

class ThemeDef(
    val id: String,
    val label: String,
    val bg: Color,
    val fg: Color,
    val dim: Color,
    val surface: Color,
    val accent: Color,
    val accent2: Color,
    val onAccent: Color,
    val onAccent2: Color
)

private fun c(hex: Long) = Color(0xFF000000 or hex)

/** Noir and Paper are the classic pair. The others borrow their colours from neo-brutalist UI kits. */
val THEMES: List<ThemeDef> = listOf(
    ThemeDef("noir", "Noir", c(0x0A0A0A), c(0xFFFFFF), c(0x9A9A9A), c(0x141414), c(0xFFFFFF), c(0x3A3A3A), c(0x000000), c(0xFFFFFF)),
    ThemeDef("paper", "Paper", c(0xFAFAF7), c(0x000000), c(0x5A5A5A), c(0xFFFFFF), c(0x000000), c(0xE6E6E0), c(0xFFFFFF), c(0x000000)),
    ThemeDef("pop", "Pop", c(0xFFF8E1), c(0x000000), c(0x5E5A4A), c(0xFFFFFF), c(0xFE90E8), c(0x99E885), c(0x000000), c(0x000000)),
    ThemeDef("sky", "Sky", c(0xC0F7FE), c(0x000000), c(0x3F6A70), c(0xFFFFFF), c(0xF7CB46), c(0xFE90E8), c(0x000000), c(0x000000)),
    ThemeDef("mint", "Mint", c(0xE9FBE2), c(0x000000), c(0x4A6A44), c(0xFFFFFF), c(0x99E885), c(0xFFDC8B), c(0x000000), c(0x000000)),
    ThemeDef("coral", "Coral", c(0xFBF9F4), c(0x111111), c(0x666666), c(0xFFFFFF), c(0xE57F7F), c(0x6FD3C6), c(0x111111), c(0x111111)),
    ThemeDef("acid", "Acid", c(0xF4F1EA), c(0x0A0A0A), c(0x5E5C55), c(0xFFFFFF), c(0xE8FF00), c(0xDADAD0), c(0x0A0A0A), c(0x0A0A0A)),
    ThemeDef("acidnight", "Acid Night", c(0x0A0A0A), c(0xF4F1EA), c(0x8E8C85), c(0x161616), c(0xE8FF00), c(0xFE90E8), c(0x0A0A0A), c(0x0A0A0A)),
    ThemeDef("news", "Newsroom", c(0xF2F2F2), c(0x1A1A1A), c(0x666666), c(0xFFFFFF), c(0xF2542D), c(0xFFC93C), c(0x1A1A1A), c(0x1A1A1A)),
    ThemeDef("lemon", "Lemon", c(0xFFFFFF), c(0x1A1A1A), c(0x666666), c(0xFFFFFF), c(0xFFD23F), c(0x29B6E3), c(0x1A1A1A), c(0x1A1A1A)),
    ThemeDef("grape", "Grape", c(0xE9D5F7), c(0x1E0A2B), c(0x6B4A80), c(0xFFFFFF), c(0x5B1A7A), c(0xF4B6C9), c(0xFFFFFF), c(0x1E0A2B)),
    ThemeDef("navy", "Navy Gold", c(0xEEF1F7), c(0x0F1B33), c(0x56627D), c(0xFFFFFF), c(0xF5B82E), c(0x8DB2E8), c(0x0F1B33), c(0x0F1B33))
)

fun themeById(id: String): ThemeDef = THEMES.firstOrNull { it.id == id } ?: THEMES[0]

val LocalPalette = staticCompositionLocalOf {
    Palette(Color.Black, Color.White, Color.Gray, Color.Black, Color.White, Color.Gray, Color.Black, Color.White)
}

/** True inside code views and the terminal, where text is shown in a monospace font. */
val LocalMono = compositionLocalOf { false }

val BrutalShape = RoundedCornerShape(12.dp)

@Composable
fun CrackedTheme(themeId: String, styleId: String = "brutal", content: @Composable () -> Unit) {
    val t = themeById(themeId)
    val palette = remember(themeId, styleId) {
        if (styleId == "cyber") cyberPalette()
        else Palette(t.bg, t.fg, t.dim, t.surface, t.accent, t.accent2, t.onAccent, t.onAccent2)
    }
    val style = remember(styleId) { styleById(styleId) }
    CompositionLocalProvider(LocalPalette provides palette, LocalStyle provides style) {
        content()
    }
}

private var bengaliFamilyCache: FontFamily? = null

/**
 * Bundled Bangla font, so Bangla text shows correctly even on phones that have no Bangla system font.
 * Returns null if the font cannot be loaded, in which case the system font is used.
 */
fun bengaliFamily(ctx: Context): FontFamily? {
    bengaliFamilyCache?.let { return it }
    return try {
        val f = FontFamily(
            Font("fonts/hindsiliguri_regular.ttf", ctx.assets, FontWeight.Normal),
            Font("fonts/hindsiliguri_bold.ttf", ctx.assets, FontWeight.Bold)
        )
        bengaliFamilyCache = f
        f
    } catch (e: Exception) {
        null
    }
}

/** Opens the profile page. Provided only on the three main tabs, so it never opens from inside a lesson or exam. */
val LocalOpenProfile = compositionLocalOf<(() -> Unit)?> { null }

private var poppinsCache: FontFamily? = null

/** Bundled Poppins (SIL OFL): the bold geometric sans used across the app. */
fun poppinsFamily(ctx: Context): FontFamily? {
    selectedAppFamily(ctx, AppState.fontId)?.let { return it }
    poppinsCache?.let { return it }
    return try {
        val f = FontFamily(
            Font("fonts/poppins_regular.ttf", ctx.assets, FontWeight.Normal),
            Font("fonts/poppins_medium.ttf", ctx.assets, FontWeight.Medium),
            Font("fonts/poppins_bold.ttf", ctx.assets, FontWeight.Bold),
            Font("fonts/poppins_black.ttf", ctx.assets, FontWeight.Black)
        )
        poppinsCache = f
        f
    } catch (e: Exception) {
        null
    }
}

@Composable
fun BText(
    text: String,
    size: TextUnit = 15.sp,
    weight: FontWeight = FontWeight.Bold,
    color: Color? = null,
    modifier: Modifier = Modifier,
    lineHeight: TextUnit = TextUnit.Unspecified
) {
    val p = LocalPalette.current
    val ctx = LocalContext.current
    val mono = LocalMono.current
    val shown = Tr.t(text)
    val family = when {
        Tr.hasBengali(shown) -> bengaliFamily(ctx)
        mono -> FontFamily.Monospace
        else -> poppinsFamily(ctx)
    } ?: if (mono) FontFamily.Monospace else FontFamily.SansSerif
    BasicText(
        text = shown,
        modifier = modifier,
        style = TextStyle(
            color = color ?: p.fg,
            fontSize = size,
            fontWeight = weight,
            fontFamily = family,
            lineHeight = lineHeight
        )
    )
}

/**
 * Rounded card with a thick ink border and a hard offset shadow. Pressing it sinks it onto the shadow.
 * [filled] uses the accent colour; [color] picks any other face colour (text then uses the matching "on" colour).
 */
@Composable
fun BrutalBox(
    modifier: Modifier = Modifier,
    filled: Boolean = false,
    shadow: Dp = 5.dp,
    onClick: (() -> Unit)? = null,
    color: Color? = null,
    pad: Dp = 14.dp,
    fill: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    val p = LocalPalette.current
    val st = LocalStyle.current
    val shape = st.shape()
    val reserve = when {
        st.id == "maximal" -> shadow * 2
        st.hard -> shadow
        else -> 6.dp
    }
    val faceTarget = color ?: if (filled) p.accent else p.surface
    val textOnFace = when {
        color != null && color == p.accent2 -> p.onAccent2
        color != null && color == p.accent -> p.onAccent
        color != null -> p.fg
        filled -> p.onAccent
        else -> p.fg
    }
    val inner = if (faceTarget == p.surface) p else Palette(
        bg = faceTarget, fg = textOnFace, dim = textOnFace.copy(alpha = 0.7f),
        surface = p.surface, accent = p.accent, accent2 = p.accent2,
        onAccent = p.onAccent, onAccent2 = p.onAccent2
    )
    val source = remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val scope = rememberCoroutineScope()
    val latest by rememberUpdatedState(onClick)
    var flash by remember { mutableStateOf(false) }
    val down = (pressed || flash) && onClick != null
    val shift by animateDpAsState(
        if (down && st.hard) shadow else 0.dp,
        spring(dampingRatio = 0.55f, stiffness = Spring.StiffnessMedium),
        label = "shift"
    )
    // Press feedback depends on the UI style:
    //  Minimalism and Flat: a clean, quiet dip and a slight darkening.
    //  Cyberpunk: a sharp glitch, with a quick sideways jitter, a colour flash and a neon ghost image.
    //  All other styles: the original spring press.
    val calm = st.id == "minimal" || st.id == "flat"
    val cyber = st.id == "cyber"
    val scale by animateFloatAsState(
        if (down) (if (calm) 0.97f else if (cyber) 0.99f else 0.985f) else 1f,
        if (calm) tween<Float>(110) else spring<Float>(),
        label = "scale"
    )
    val tint by animateFloatAsState(if (down && calm) 1f else 0f, tween(110), label = "tint")
    // Liquid Glass: the surface squashes like a droplet when pressed and wobbles back as it is released.
    val liquid = st.id == "liquid"
    val squash by animateFloatAsState(
        if (down && liquid) 1f else 0f,
        spring(dampingRatio = 0.3f, stiffness = Spring.StiffnessLow),
        label = "squash"
    )
    var glitchX by remember { mutableStateOf(0f) }
    var glitchFlash by remember { mutableStateOf(false) }
    LaunchedEffect(down) {
        if (cyber && down) {
            for (dx in listOf(-5f, 6f, -3f, 4f, -2f, 0f)) {
                glitchX = dx
                glitchFlash = !glitchFlash
                delay(24)
            }
            glitchFlash = false
        } else {
            glitchX = 0f
            glitchFlash = false
        }
    }
    val faceBase by animateColorAsState(faceTarget, tween(180), label = "face")
    val face = when {
        calm -> lerp(faceBase, p.fg, 0.10f * tint)
        cyber && glitchFlash -> lerp(faceBase, p.accent2, 0.7f)
        else -> faceBase
    }

    Box(modifier = modifier.padding(end = reserve, bottom = reserve)) {
        if (st.id == "maximal") {
            Box(
                Modifier
                    .matchParentSize()
                    .offset(shadow * 2, shadow * 2)
                    .background(p.accent2, shape)
                    .border(3.dp, p.fg, shape)
            )
        }
        if (st.hard) {
            Box(
                Modifier
                    .matchParentSize()
                    .offset(shadow, shadow)
                    .background(p.fg, shape)
            )
        }
        if (cyber && glitchX != 0f) {
            Box(
                Modifier
                    .matchParentSize()
                    .offset((-glitchX * 1.6f).dp, 0.dp)
                    .background(p.accent2.copy(alpha = 0.55f), shape)
            )
        }
        var layer = Modifier
            .offset(shift + glitchX.dp, shift)
            .graphicsLayer {
                scaleX = scale * (1f + 0.05f * squash)
                scaleY = scale * (1f - 0.075f * squash)
            }
            .then(if (fill) Modifier.fillMaxSize() else Modifier.fillMaxWidth())
            .styledSurface(st, p, face, shape, source = source)
            .liquidRipple(source, liquid, st.corner)
        if (onClick != null) {
            // Even a very quick tap plays the full press-and-release animation before the action runs.
            layer = layer.clickable(interactionSource = source, indication = null) {
                if (!flash) {
                    Feedback.click()
                    flash = true
                    scope.launch {
                        delay(130)
                        flash = false
                        delay(110)
                        latest?.invoke()
                    }
                }
            }
        }
        CompositionLocalProvider(LocalPalette provides inner) {
            Column(layer.padding(pad)) { content() }
        }
    }
}

@Composable
fun BrutalButton(
    label: String,
    modifier: Modifier = Modifier,
    filled: Boolean = true,
    enabled: Boolean = true,
    size: androidx.compose.ui.unit.TextUnit = 15.sp,
    onClick: () -> Unit
) {
    val p = LocalPalette.current
    BrutalBox(
        modifier = modifier,
        filled = filled && enabled,
        onClick = if (enabled) onClick else null
    ) {
        BText(
            label.uppercase(),
            size,
            FontWeight.Black,
            color = if (enabled) null else p.dim,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
fun BrutalField(
    value: String,
    onChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    hint: String = "",
    singleLine: Boolean = false,
    minHeight: Dp = 0.dp,
    keyboard: KeyboardType = KeyboardType.Text,
    password: Boolean = false,
    mono: Boolean = false
) {
    val p = LocalPalette.current
    val ctx = LocalContext.current
    val st = LocalStyle.current
    Column(modifier) {
        if (label != null) {
            BText(label.uppercase(), 11.sp, FontWeight.Black)
            Spacer(Modifier.height(5.dp))
        }
        val family = when {
            Tr.hasBengali(value) -> bengaliFamily(ctx)
            mono -> FontFamily.Monospace
            else -> poppinsFamily(ctx)
        } ?: FontFamily.Monospace
        BasicTextField(
            value = value,
            onValueChange = onChange,
            singleLine = singleLine,
            textStyle = TextStyle(color = p.fg, fontSize = 15.sp, fontFamily = family),
            cursorBrush = SolidColor(p.fg),
            keyboardOptions = KeyboardOptions(keyboardType = keyboard),
            visualTransformation = if (password) PasswordVisualTransformation() else VisualTransformation.None,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = minHeight)
                .styledSurface(st, p, p.surface, st.shape(0.85f), small = true)
                .padding(12.dp),
            decorationBox = { inner ->
                Box {
                    if (value.isEmpty()) {
                        BText(hint, 15.sp, FontWeight.Normal, color = p.dim)
                    }
                    inner()
                }
            }
        )
    }
}

@Composable
fun Chip(label: String, selected: Boolean, onClick: () -> Unit) {
    val p = LocalPalette.current
    val st = LocalStyle.current
    val shape = st.shape(0.8f)
    val fill by animateColorAsState(if (selected) p.accent else p.surface, tween(160), label = "chipFill")
    val text by animateColorAsState(if (selected) p.onAccent else p.fg, tween(160), label = "chipText")
    val source = remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.92f else 1f, label = "chipScale")
    val liquid = st.id == "liquid"
    val squash by animateFloatAsState(
        if (pressed && liquid) 1f else 0f,
        spring(dampingRatio = 0.3f, stiffness = Spring.StiffnessLow),
        label = "chipSquash"
    )
    Box(
        Modifier
            .graphicsLayer {
                scaleX = scale * (1f + 0.07f * squash)
                scaleY = scale * (1f - 0.1f * squash)
            }
            .styledSurface(st, p, fill, shape, small = true, source = source)
            .liquidRipple(source, liquid, st.corner * 0.8f)
            .clickable(interactionSource = source, indication = null) {
                onClick()
                Feedback.click()
            }
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        BText(label.uppercase(), 13.sp, FontWeight.Black, color = text)
    }
}

@Composable
fun CodeBlock(code: String) {
    val p = LocalPalette.current
    val st = LocalStyle.current
    Box(
        Modifier
            .fillMaxWidth()
            .styledSurface(st, p, lerp(p.bg, p.fg, 0.07f), st.shape(0.9f), small = true)
            .horizontalScroll(rememberScrollState())
            .padding(12.dp)
    ) {
        CompositionLocalProvider(LocalMono provides true) {
            BText(code, 13.sp, FontWeight.Normal)
        }
    }
}

@Composable
fun BarMeter(fraction: Float) {
    val p = LocalPalette.current
    val st = LocalStyle.current
    val shape = st.shape(0.8f)
    val animated by animateFloatAsState(fraction.coerceIn(0f, 1f), tween(400), label = "bar")
    Box(
        Modifier
            .fillMaxWidth()
            .height(22.dp)
            .styledSurface(st, p, p.surface, shape, small = true)
            .clip(shape)
    ) {
        Box(
            Modifier
                .fillMaxHeight()
                .fillMaxWidth(animated)
                .background(p.accent)
        )
    }
}

/** A small tag, like the "BUTTONS" and "BADGES" tags in neo-brutalist kits. */
@Composable
fun SectionLabel(text: String) {
    val p = LocalPalette.current
    val st = LocalStyle.current
    val shape = st.shape(0.65f)
    Row {
        Box(
            Modifier
                .styledSurface(st, p, p.accent2, shape, small = true)
                .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            BText(text.uppercase(), 12.sp, FontWeight.Black, color = p.onAccent2)
        }
    }
}

/**
 * Title of a group of settings (for example Language or Font). It is a plain heading with an accent
 * marker and a rule, so it looks different from the boxed option buttons under it.
 */
@Composable
fun SettingTitle(text: String) {
    val p = LocalPalette.current
    Row(
        Modifier
            .fillMaxWidth()
            .padding(top = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(width = 6.dp, height = 20.dp)
                .background(p.accent, RoundedCornerShape(3.dp))
        )
        Spacer(Modifier.width(10.dp))
        BText(text.uppercase(), 15.sp, FontWeight.Black)
        Spacer(Modifier.width(12.dp))
        Box(
            Modifier
                .weight(1f)
                .height(2.dp)
                .background(p.fg.copy(alpha = 0.25f))
        )
    }
}

/** Profile picture (rounded square, bordered). Falls back to the first letter of the name. */
@Composable
fun Avatar(size: Dp) {
    val p = LocalPalette.current
    val shape = RoundedCornerShape(size * 0.24f)
    val bitmap = remember(AppState.avatarVersion) {
        val f = File(AppState.avatarPath)
        if (AppState.avatarPath.isNotEmpty() && f.exists()) BitmapFactory.decodeFile(f.absolutePath) else null
    }
    Box(
        Modifier
            .size(size)
            .styledSurface(LocalStyle.current, p, p.accent, shape, small = true)
            .clip(shape),
        contentAlignment = Alignment.Center
    ) {
        if (bitmap != null) {
            Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = "Profile picture",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        } else {
            BText(
                firstGlyph(AppState.name).uppercase().ifEmpty { "?" },
                (size.value * 0.5f).sp,
                FontWeight.Black,
                color = p.onAccent
            )
        }
    }
}

@Composable
fun ScreenFrame(
    title: String,
    onBack: (() -> Unit)?,
    scroll: Boolean = true,
    profile: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    val p = LocalPalette.current
    val st = LocalStyle.current
    // While the glass scene runs, the app paints one shared backdrop behind every screen instead.
    val onGlassScene = st.id == "liquid" && LocalGlassScene.current != null
    Column(
        Modifier
            .fillMaxSize()
            .then(if (onGlassScene) Modifier else Modifier.background(p.bg))
            .drawBehind {
                if (onGlassScene) return@drawBehind
                if (st.id == "liquid") {
                    // Three soft colour orbs behind the clear glass, so there is something to refract.
                    val r = size.width * 0.85f
                    val spots = listOf(
                        Triple(Offset(size.width * 0.05f, size.height * 0.10f), p.accent, 0.60f),
                        Triple(Offset(size.width * 1.00f, size.height * 0.45f), p.accent2, 0.58f),
                        Triple(Offset(size.width * 0.20f, size.height * 0.95f), lerp(p.accent, p.accent2, 0.5f), 0.50f)
                    )
                    for ((center, color, a) in spots) {
                        drawCircle(Brush.radialGradient(listOf(color.copy(alpha = a), Color.Transparent), center, r), r, center)
                    }
                    return@drawBehind
                }
                if (st.id == "glass") {
                    // Soft colour glows behind the frosted cards.
                    val r1 = size.width * 0.9f
                    drawCircle(
                        Brush.radialGradient(listOf(p.accent.copy(alpha = 0.65f), Color.Transparent), Offset(size.width * 0.1f, size.height * 0.12f), r1),
                        r1, Offset(size.width * 0.1f, size.height * 0.12f)
                    )
                    drawCircle(
                        Brush.radialGradient(listOf(p.accent2.copy(alpha = 0.65f), Color.Transparent), Offset(size.width * 0.95f, size.height * 0.6f), r1),
                        r1, Offset(size.width * 0.95f, size.height * 0.6f)
                    )
                    return@drawBehind
                }
                if (st.id == "cyber") {
                    val g = 36.dp.toPx()
                    var gx = 0f
                    while (gx < size.width) {
                        drawLine(p.accent.copy(alpha = 0.07f), Offset(gx, 0f), Offset(gx, size.height), 1f)
                        gx += g
                    }
                    var gy = 0f
                    while (gy < size.height) {
                        drawLine(p.accent.copy(alpha = 0.07f), Offset(0f, gy), Offset(size.width, gy), 1f)
                        gy += g
                    }
                    return@drawBehind
                }
                if (!st.hard) return@drawBehind
                // Faint dot grid, like the sketchbook backgrounds in neo-brutalist kits.
                val step = 26.dp.toPx()
                val dots = ArrayList<Offset>()
                var y = step / 2
                while (y < size.height) {
                    var x = step / 2
                    while (x < size.width) {
                        dots.add(Offset(x, y))
                        x += step
                    }
                    y += step
                }
                drawPoints(dots, PointMode.Points, p.fg.copy(alpha = 0.16f), 3f, StrokeCap.Round)
            }
            .systemBarsPadding()
            .imePadding()
    ) {
        Row(
            Modifier.fillMaxWidth().styledBar(st, p, top = true).padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (profile) {
                val openProfile = LocalOpenProfile.current
                Row(
                    Modifier
                        .weight(1f)
                        .clickable(enabled = openProfile != null) { openProfile?.invoke() },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Avatar(50.dp)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        BText(AppState.name, 18.sp, FontWeight.Black)
                        BText(title.uppercase(), 11.sp, FontWeight.Bold, color = p.dim)
                    }
                }
            } else {
                if (onBack != null) {
                    BrutalBox(Modifier.width(58.dp), shadow = 4.dp, pad = 8.dp, onClick = onBack) {
                        BText("<", 20.sp, FontWeight.Black, modifier = Modifier.align(Alignment.CenterHorizontally))
                    }
                    Spacer(Modifier.width(10.dp))
                }
                BText(title.uppercase(), 24.sp, FontWeight.Black, modifier = Modifier.weight(1f))
            }
        }
        Box(
            Modifier.fillMaxWidth().height(st.ruleHeight())
                .background(st.ruleColor(p))
        )
        var body = Modifier.weight(1f).fillMaxWidth()
        if (scroll) body = body.verticalScroll(rememberScrollState())
        Column(body.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            content()
        }
    }
}

/** Bottom dock with three tabs. The open tab is a filled, bordered pill. */
@Composable
fun Dock(selected: Int, onSelect: (Int) -> Unit) {
    val p = LocalPalette.current
    val st = LocalStyle.current
    val shape = st.shape(0.85f)
    val labels = listOf("CODE", "STUDENT", "SETTINGS")
    val glyphs = listOf("</>", "[A+]", "[=]")
    Column(Modifier.fillMaxWidth().styledBar(st, p, top = false)) {
        Box(Modifier.fillMaxWidth().height(st.ruleHeight()).background(st.ruleColor(p)))
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            for (i in labels.indices) {
                val on = selected == i
                val fill by animateColorAsState(if (on) p.accent else Color.Transparent, tween(200), label = "dockFill")
                val ink by animateColorAsState(if (on) p.onAccent else p.fg, tween(200), label = "dockInk")
                val source = remember { MutableInteractionSource() }
                val pressed by source.collectIsPressedAsState()
                val scale by animateFloatAsState(if (pressed) 0.92f else 1f, label = "dockScale")
                Column(
                    Modifier
                        .weight(1f)
                        .graphicsLayer { scaleX = scale; scaleY = scale }
                        .then(if (on) Modifier.styledSurface(st, p, fill, shape, small = true) else Modifier)
                        .clickable(interactionSource = source, indication = null) {
                            onSelect(i)
                            Feedback.click()
                        }
                        .padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CompositionLocalProvider(LocalMono provides true) {
                        BText(glyphs[i], 17.sp, FontWeight.Black, color = ink)
                    }
                    BText(labels[i], 11.sp, FontWeight.Black, color = ink)
                }
            }
        }
    }
}

/** The first visible character of a name. Unlike take(1) it does not split emoji or other two-part characters. */
fun firstGlyph(text: String): String {
    val t = text.trim()
    if (t.isEmpty()) return ""
    return String(Character.toChars(t.codePointAt(0)))
}
