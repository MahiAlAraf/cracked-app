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
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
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

class Palette(val bg: Color, val fg: Color, val dim: Color)

class ThemeDef(val id: String, val label: String, val bg: Color, val fg: Color, val dim: Color)

val THEMES: List<ThemeDef> = listOf(
    ThemeDef("noir", "Noir", Color(0xFF000000), Color(0xFFFFFFFF), Color(0xFF9A9A9A)),
    ThemeDef("paper", "Paper", Color(0xFFFFFFFF), Color(0xFF000000), Color(0xFF5A5A5A)),
    ThemeDef("terminal", "Terminal", Color(0xFF000000), Color(0xFF39FF14), Color(0xFF1E9A0A)),
    ThemeDef("amber", "Amber", Color(0xFF0A0600), Color(0xFFFFB000), Color(0xFF9A6A00)),
    ThemeDef("cyber", "Cyber", Color(0xFF070B1A), Color(0xFF00E5FF), Color(0xFF1B8FA3)),
    ThemeDef("hazard", "Hazard", Color(0xFFFFE600), Color(0xFF000000), Color(0xFF5C5300)),
    ThemeDef("blood", "Blood", Color(0xFF120000), Color(0xFFFF3030), Color(0xFF9A2323)),
    ThemeDef("violet", "Violet", Color(0xFF0D001A), Color(0xFFD18CFF), Color(0xFF8A5CBF)),
    ThemeDef("sepia", "Sepia", Color(0xFFF3E9D2), Color(0xFF2B1B0E), Color(0xFF7A6A52)),
    ThemeDef("mint", "Mint", Color(0xFFE3FFF0), Color(0xFF003D2A), Color(0xFF4F8A74)),
    ThemeDef("candy", "Candy", Color(0xFFFFD1EA), Color(0xFF1F0014), Color(0xFF8A3D66)),
    ThemeDef("ocean", "Ocean", Color(0xFF001F3F), Color(0xFFFFFFFF), Color(0xFF7FA3C7))
)

fun themeById(id: String): ThemeDef = THEMES.firstOrNull { it.id == id } ?: THEMES[0]

val LocalPalette = staticCompositionLocalOf { Palette(Color.Black, Color.White, Color.Gray) }

@Composable
fun CrackedTheme(themeId: String, content: @Composable () -> Unit) {
    val t = themeById(themeId)
    val palette = remember(themeId) { Palette(t.bg, t.fg, t.dim) }
    CompositionLocalProvider(LocalPalette provides palette) {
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
            Font(ctx.assets, "fonts/hindsiliguri_regular.ttf", FontWeight.Normal),
            Font(ctx.assets, "fonts/hindsiliguri_bold.ttf", FontWeight.Bold)
        )
        bengaliFamilyCache = f
        f
    } catch (e: Exception) {
        null
    }
}

/** Opens the profile page. Provided only on the three main tabs, so it never opens from inside a lesson or exam. */
val LocalOpenProfile = compositionLocalOf<(() -> Unit)?> { null }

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
    val shown = Tr.t(text)
    val family = (if (Tr.hasBengali(shown)) bengaliFamily(ctx) else null) ?: FontFamily.Monospace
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

/** Box with a hard offset shadow. Pressing it sinks the box onto its shadow with a small spring. */
@Composable
fun BrutalBox(
    modifier: Modifier = Modifier,
    filled: Boolean = false,
    shadow: Dp = 6.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val p = LocalPalette.current
    val inner = if (filled) Palette(p.fg, p.bg, p.dim) else p
    val source = remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val scope = rememberCoroutineScope()
    val latest by rememberUpdatedState(onClick)
    var flash by remember { mutableStateOf(false) }
    val down = (pressed || flash) && onClick != null
    val shift by animateDpAsState(
        if (down) shadow else 0.dp,
        spring(dampingRatio = 0.55f, stiffness = Spring.StiffnessMedium),
        label = "shift"
    )
    val scale by animateFloatAsState(if (down) 0.985f else 1f, label = "scale")
    val face by animateColorAsState(if (filled) p.fg else p.bg, tween(180), label = "face")
    val shadowColor by animateColorAsState(if (filled) p.dim else p.fg, tween(180), label = "shadow")

    Box(modifier = modifier.padding(end = shadow, bottom = shadow)) {
        Box(
            Modifier
                .matchParentSize()
                .offset(shadow, shadow)
                .background(shadowColor)
        )
        var layer = Modifier
            .offset(shift, shift)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .fillMaxWidth()
            .background(face)
            .border(3.dp, p.fg)
        if (onClick != null) {
            // Even a very quick tap plays the full press-and-release animation before the action runs.
            layer = layer.clickable(interactionSource = source, indication = null) {
                if (!flash) {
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
            Column(layer.padding(14.dp)) { content() }
        }
    }
}

@Composable
fun BrutalButton(
    label: String,
    modifier: Modifier = Modifier,
    filled: Boolean = true,
    enabled: Boolean = true,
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
            15.sp,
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
    password: Boolean = false
) {
    val p = LocalPalette.current
    Column(modifier) {
        if (label != null) {
            BText(label.uppercase(), 12.sp, FontWeight.Black)
            Spacer(Modifier.height(4.dp))
        }
        BasicTextField(
            value = value,
            onValueChange = onChange,
            singleLine = singleLine,
            textStyle = TextStyle(
                color = p.fg,
                fontSize = 15.sp,
                fontFamily = (if (Tr.hasBengali(value)) bengaliFamily(LocalContext.current) else null) ?: FontFamily.Monospace
            ),
            cursorBrush = SolidColor(p.fg),
            keyboardOptions = KeyboardOptions(keyboardType = keyboard),
            visualTransformation = if (password) PasswordVisualTransformation() else VisualTransformation.None,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = minHeight)
                .border(3.dp, p.fg)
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
    val fill by animateColorAsState(if (selected) p.fg else p.bg, tween(160), label = "chipFill")
    val text by animateColorAsState(if (selected) p.bg else p.fg, tween(160), label = "chipText")
    val source = remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.92f else 1f, label = "chipScale")
    Box(
        Modifier
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .border(3.dp, p.fg)
            .background(fill)
            .clickable(interactionSource = source, indication = null, onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        BText(label.uppercase(), 13.sp, FontWeight.Black, color = text)
    }
}

@Composable
fun CodeBlock(code: String) {
    val p = LocalPalette.current
    Box(
        Modifier
            .fillMaxWidth()
            .border(3.dp, p.fg)
            .background(p.fg.copy(alpha = 0.10f))
            .horizontalScroll(rememberScrollState())
            .padding(12.dp)
    ) {
        BText(code, 13.sp, FontWeight.Normal)
    }
}

@Composable
fun BarMeter(fraction: Float) {
    val p = LocalPalette.current
    val animated by animateFloatAsState(fraction.coerceIn(0f, 1f), tween(400), label = "bar")
    Box(Modifier.fillMaxWidth().height(18.dp).border(3.dp, p.fg)) {
        Box(
            Modifier
                .fillMaxHeight()
                .fillMaxWidth(animated)
                .background(p.fg)
        )
    }
}

@Composable
fun SectionLabel(text: String) {
    val p = LocalPalette.current
    Column {
        BText(text.uppercase(), 13.sp, FontWeight.Black)
        Spacer(Modifier.height(4.dp))
        Box(Modifier.fillMaxWidth().height(3.dp).background(p.fg))
    }
}

/** Profile picture (square, bordered). Falls back to the first letter of the name. */
@Composable
fun Avatar(size: Dp) {
    val p = LocalPalette.current
    val bitmap = remember(AppState.avatarVersion) {
        val f = File(AppState.avatarPath)
        if (AppState.avatarPath.isNotEmpty() && f.exists()) BitmapFactory.decodeFile(f.absolutePath) else null
    }
    Box(
        Modifier
            .size(size)
            .border(3.dp, p.fg)
            .background(p.fg)
            .clipToBounds(),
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
                AppState.name.trim().take(1).uppercase().ifEmpty { "?" },
                (size.value * 0.5f).sp,
                FontWeight.Black,
                color = p.bg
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
    Column(
        Modifier
            .fillMaxSize()
            .background(p.bg)
            .systemBarsPadding()
            .imePadding()
    ) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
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
                Avatar(46.dp)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    BText(AppState.name.uppercase(), 16.sp, FontWeight.Black)
                    BText(title.uppercase(), 11.sp, FontWeight.Bold, color = p.dim)
                }
                }
            } else {
                if (onBack != null) {
                    Box(
                        Modifier
                            .border(3.dp, p.fg)
                            .clickable(onClick = onBack)
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    ) { BText("<", 20.sp, FontWeight.Black) }
                    Spacer(Modifier.width(14.dp))
                }
                BText(title.uppercase(), 22.sp, FontWeight.Black, modifier = Modifier.weight(1f))
            }
        }
        Box(Modifier.fillMaxWidth().height(5.dp).background(p.fg))
        var body = Modifier.weight(1f).fillMaxWidth()
        if (scroll) body = body.verticalScroll(rememberScrollState())
        Column(body.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            content()
        }
    }
}

/** Bottom dock with three tabs. */
@Composable
fun Dock(selected: Int, onSelect: (Int) -> Unit) {
    val p = LocalPalette.current
    val labels = listOf("CODE", "STUDENT", "SETTINGS")
    val glyphs = listOf("</>", "[A+]", "[=]")
    Column(Modifier.fillMaxWidth().background(p.bg)) {
        Box(Modifier.fillMaxWidth().height(4.dp).background(p.fg))
        Row(Modifier.fillMaxWidth()) {
            for (i in labels.indices) {
                val on = selected == i
                val fill by animateColorAsState(if (on) p.fg else p.bg, tween(200), label = "dockFill")
                val ink by animateColorAsState(if (on) p.bg else p.fg, tween(200), label = "dockInk")
                val source = remember { MutableInteractionSource() }
                val pressed by source.collectIsPressedAsState()
                val scale by animateFloatAsState(if (pressed) 0.9f else 1f, label = "dockScale")
                Column(
                    Modifier
                        .weight(1f)
                        .background(fill)
                        .clickable(interactionSource = source, indication = null) { onSelect(i) }
                        .padding(vertical = 10.dp)
                        .graphicsLayer { scaleX = scale; scaleY = scale },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    BText(glyphs[i], 18.sp, FontWeight.Black, color = ink)
                    BText(labels[i], 11.sp, FontWeight.Black, color = ink)
                }
            }
        }
    }
}
