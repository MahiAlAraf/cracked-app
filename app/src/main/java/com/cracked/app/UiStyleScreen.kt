package com.cracked.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * A small picture of one UI style: a card, a filled button and a chip, drawn in that style
 * on its own background, so the style can be judged before it is picked.
 */
@Composable
private fun StylePreview(def: StyleDef) {
    val outer = LocalPalette.current
    val pal = if (def.id == "cyber") cyberPalette() else outer
    // The Liquid Glass sample gets a small glass scene of its own, so it shows the real refraction.
    val glass = def.id == "liquid" && LiquidGlassSupport.available()
    val scene = rememberGlassScene(pal, animate = false)
    CompositionLocalProvider(
        LocalStyle provides def,
        LocalPalette provides pal,
        LocalGlassScene provides (if (glass) scene else null)
    ) {
        val backdrop = if (glass) {
            Modifier.glassBackdrop(scene)
        } else if (def.id == "glass" || def.id == "liquid") {
            Modifier.background(Brush.linearGradient(listOf(pal.accent, pal.accent2)))
        } else {
            Modifier.background(pal.bg)
        }
        Box(
            Modifier
                .width(132.dp)
                .height(92.dp)
                .clip(RoundedCornerShape(12.dp))
                .then(backdrop)
                .padding(10.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                PreviewPiece(def, pal, pal.surface, 132.dp - 20.dp - 5.dp, 30.dp, "CARD", pal.fg)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PreviewPiece(def, pal, pal.accent, 54.dp, 22.dp, "GO", pal.onAccent)
                    PreviewPiece(def, pal, pal.accent2, 48.dp, 22.dp, "TAG", pal.onAccent2)
                }
            }
        }
    }
}

@Composable
private fun PreviewPiece(
    def: StyleDef,
    pal: Palette,
    face: androidx.compose.ui.graphics.Color,
    w: androidx.compose.ui.unit.Dp,
    h: androidx.compose.ui.unit.Dp,
    label: String,
    textColor: androidx.compose.ui.graphics.Color
) {
    val shape = def.shape(0.6f)
    Box(Modifier.size(w + 5.dp, h + 5.dp)) {
        if (def.hard) {
            Box(Modifier.padding(start = 4.dp, top = 4.dp).size(w, h).background(pal.fg, shape))
        }
        Box(
            Modifier
                .size(w, h)
                .styledSurface(def, pal, face, shape, small = true),
            contentAlignment = Alignment.Center
        ) {
            BText(label, 10.sp, FontWeight.Black, color = textColor)
        }
    }
}

/** The UI style page: the name of each style on the left and a live sample of it on the right. */
@Composable
fun UiStyleScreen(back: () -> Unit) {
    ScreenFrame("UI STYLE", back) {
        BText("Pick a look. Each sample on the right is drawn in its style. Your colour theme stays the same.", 13.sp, FontWeight.Normal)
        UI_STYLES.forEach { def ->
            val selected = AppState.uiStyle == def.id
            BrutalBox(filled = selected, onClick = {
                AppState.uiStyle = def.id
                AppState.saveSettings()
                Accounts.setLoginStyle(def.id)
            }) {
                Column(Modifier.fillMaxWidth()) {
                    // The name gets the whole card width, so it can never be squeezed into a mid-word break.
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.weight(1f)) { BText(def.label.uppercase(), 15.sp, FontWeight.Black) }
                        if (selected) {
                            Spacer(Modifier.width(8.dp))
                            BText("SELECTED", 11.sp, FontWeight.Black)
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.weight(1f)) {
                            BText(def.blurb, 11.sp, FontWeight.Normal, color = LocalPalette.current.dim)
                        }
                        Spacer(Modifier.width(10.dp))
                        StylePreview(def)
                    }
                }
            }
        }
    }
}
