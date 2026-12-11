package com.cracked.app

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * An explanation that stays hidden until the student taps the small arrow.
 * The arrow is a plain thin chevron on purpose, not a boxed button.
 */
@Composable
fun Note(text: String) {
    val p = LocalPalette.current
    var open by rememberSaveable(text) { mutableStateOf(false) }
    Column(Modifier.fillMaxWidth()) {
        Row(
            Modifier
                .clickable { open = !open }
                .height(28.dp)
                .width(44.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Canvas(Modifier.size(20.dp)) {
                val w = size.width
                val h = size.height
                val stroke = Stroke(width = 2.2f * density, cap = StrokeCap.Round, join = StrokeJoin.Round)
                val y1 = if (open) h * 0.64f else h * 0.36f
                val y2 = if (open) h * 0.36f else h * 0.64f
                val path = androidx.compose.ui.graphics.Path().apply {
                    moveTo(w * 0.2f, y1)
                    lineTo(w * 0.5f, y2)
                    lineTo(w * 0.8f, y1)
                }
                drawPath(path, p.dim, style = stroke)
            }
        }
        if (open) BText(text, 12.sp, FontWeight.Normal, color = p.dim)
    }
}
