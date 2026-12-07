package com.cracked.app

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class Palette(val bg: Color, val fg: Color, val dim: Color)

val DarkPalette = Palette(Color(0xFF000000), Color(0xFFFFFFFF), Color(0xFF9A9A9A))
val LightPalette = Palette(Color(0xFFFFFFFF), Color(0xFF000000), Color(0xFF5A5A5A))
val LocalPalette = staticCompositionLocalOf { DarkPalette }

@Composable
fun CrackedTheme(dark: Boolean, content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalPalette provides (if (dark) DarkPalette else LightPalette)) {
        content()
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
    BasicText(
        text = text,
        modifier = modifier,
        style = TextStyle(
            color = color ?: p.fg,
            fontSize = size,
            fontWeight = weight,
            fontFamily = FontFamily.Monospace,
            lineHeight = lineHeight
        )
    )
}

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
    val down = pressed && onClick != null
    val shift = if (down) shadow else 0.dp

    Box(modifier = modifier.padding(end = shadow, bottom = shadow)) {
        if (!down) {
            Box(
                Modifier
                    .matchParentSize()
                    .offset(shadow, shadow)
                    .background(if (filled) p.dim else p.fg)
            )
        }
        var face = Modifier
            .offset(shift, shift)
            .fillMaxWidth()
            .background(if (filled) p.fg else p.bg)
            .border(3.dp, p.fg)
        if (onClick != null) {
            face = face.clickable(interactionSource = source, indication = null, onClick = onClick)
        }
        CompositionLocalProvider(LocalPalette provides inner) {
            Column(face.padding(14.dp)) { content() }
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
            textStyle = TextStyle(color = p.fg, fontSize = 15.sp, fontFamily = FontFamily.Monospace),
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
    Box(
        Modifier
            .border(3.dp, p.fg)
            .background(if (selected) p.fg else p.bg)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        BText(label.uppercase(), 13.sp, FontWeight.Black, color = if (selected) p.bg else p.fg)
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
    Box(Modifier.fillMaxWidth().height(18.dp).border(3.dp, p.fg)) {
        Box(
            Modifier
                .fillMaxHeight()
                .fillMaxWidth(fraction.coerceIn(0f, 1f))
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

@Composable
fun ScreenFrame(
    title: String,
    onBack: (() -> Unit)?,
    scroll: Boolean = true,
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
        Box(Modifier.fillMaxWidth().height(5.dp).background(p.fg))
        var body = Modifier.weight(1f).fillMaxWidth()
        if (scroll) body = body.verticalScroll(rememberScrollState())
        Column(body.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            content()
        }
    }
}
