package com.cracked.app

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Terminal for programs that really run on the phone: output streams in, input is typed on the last line. */
@Composable
fun LiveTerminal(
    command: String,
    text: String,
    running: Boolean,
    exitCode: Int,
    input: String,
    onInput: (String) -> Unit,
    onSend: () -> Unit,
    onStop: () -> Unit
) {
    val p = LocalPalette.current
    val dim = Color(0xFF9A9A9A)
    val cut = text.lastIndexOf('\n')
    val before = if (cut >= 0) text.substring(0, cut) else ""
    val prompt = if (cut >= 0) text.substring(cut + 1) else text
    CompositionLocalProvider(LocalMono provides true) {
        Column(
            Modifier
                .fillMaxWidth()
                .background(Color.Black, BrutalShape)
                .border(3.dp, p.fg, BrutalShape)
                .padding(12.dp)
        ) {
            BText("$ $command   (offline)", 12.sp, FontWeight.Bold, color = dim)
            Spacer(Modifier.height(6.dp))
            if (before.isNotEmpty()) BText(before, 14.sp, FontWeight.Normal, color = Color.White)
            if (running) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (prompt.isNotEmpty()) BText(prompt, 14.sp, FontWeight.Normal, color = Color.White)
                    BasicTextField(
                        value = input,
                        onValueChange = onInput,
                        singleLine = true,
                        textStyle = TextStyle(color = Color(0xFF7CFFB2), fontSize = 14.sp, fontFamily = FontFamily.Monospace),
                        cursorBrush = SolidColor(Color.White),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                        keyboardActions = KeyboardActions(onSend = { onSend() }),
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(Modifier.width(8.dp))
                    Box(
                        Modifier
                            .border(2.dp, Color.White)
                            .clickable { onSend() }
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) { BText("ENTER", 12.sp, FontWeight.Black, color = Color.White) }
                }
            } else if (prompt.isNotEmpty()) {
                BText(prompt, 14.sp, FontWeight.Normal, color = Color.White)
            }
            Spacer(Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                BText(
                    if (running) "-- running" else "-- process exited: $exitCode",
                    11.sp, FontWeight.Bold, color = dim, modifier = Modifier.weight(1f)
                )
                if (running) {
                    Box(
                        Modifier
                            .border(2.dp, Color(0xFFFF6B6B))
                            .clickable { onStop() }
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) { BText("STOP", 12.sp, FontWeight.Black, color = Color(0xFFFF6B6B)) }
                }
            }
        }
    }
}
