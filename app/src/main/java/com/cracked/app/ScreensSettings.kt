package com.cracked.app

import android.util.Patterns
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen(back: () -> Unit) {
    val ctx = LocalContext.current
    var name by remember { mutableStateOf(AppState.name) }
    var email by remember { mutableStateOf(AppState.email) }
    var apiKey by remember { mutableStateOf(AppState.apiKey) }
    var model by remember { mutableStateOf(AppState.model) }
    var judge by remember { mutableStateOf(AppState.judgeUrl) }
    var hour by remember { mutableIntStateOf(AppState.notifyHour) }
    var msg by remember { mutableStateOf("") }
    var confirmDelete by remember { mutableStateOf(false) }

    fun applyNotify(on: Boolean, h: Int) {
        AppState.notifyOn = on
        AppState.notifyHour = h
        AppState.saveSettings()
        if (on) Notify.schedule(ctx) else Notify.cancel(ctx)
    }

    ScreenFrame("SETTINGS", back) {
        SectionLabel("profile")
        BrutalField(name, { name = it }, label = "name", singleLine = true)
        BrutalField(email, { email = it }, label = "email", singleLine = true)
        BText("Changes apply to new certificates. Issued ones keep their name.", 12.sp, FontWeight.Normal)
        BrutalButton("SAVE PROFILE") {
            if (name.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()) {
                AppState.saveProfile(name.trim(), email.trim())
                msg = "Profile saved."
            } else {
                msg = "Enter a name and a valid email."
            }
        }

        SectionLabel("theme")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Chip("Dark", AppState.dark) { AppState.applyDark(true) }
            Chip("Light", !AppState.dark) { AppState.applyDark(false) }
        }

        SectionLabel("daily quiz alert")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Chip("On", AppState.notifyOn) { applyNotify(true, hour) }
            Chip("Off", !AppState.notifyOn) { applyNotify(false, hour) }
        }
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BrutalButton("-", Modifier.width(70.dp), filled = false) {
                hour = (hour + 23) % 24
                applyNotify(AppState.notifyOn, hour)
            }
            BText("%02d:00".format(hour), 22.sp, FontWeight.Black)
            BrutalButton("+", Modifier.width(70.dp), filled = false) {
                hour = (hour + 1) % 24
                applyNotify(AppState.notifyOn, hour)
            }
        }

        SectionLabel("ai (handwriting solver + certificate line)")
        BrutalField(apiKey, { apiKey = it }, label = "anthropic api key", singleLine = true, password = true)
        BrutalField(model, { model = it }, label = "model", singleLine = true)
        BText("The key stays on this phone and is sent only to api.anthropic.com.", 12.sp, FontWeight.Normal)

        SectionLabel("compiler server")
        BrutalField(judge, { judge = it }, label = "judge0 url", singleLine = true)
        BrutalButton("SAVE AI + COMPILER SETTINGS") {
            AppState.apiKey = apiKey.trim()
            AppState.model = model.trim().ifEmpty { "claude-sonnet-5-5" }
            AppState.judgeUrl = judge.trim().ifEmpty { "https://ce.judge0.com" }
            AppState.saveSettings()
            msg = "Saved."
        }

        SectionLabel("history")
        BText("Deleting history erases progress, points, levels, streak and quiz records. Certificates are kept.", 12.sp, FontWeight.Normal)
        if (!confirmDelete) {
            BrutalButton("DELETE HISTORY", filled = false) { confirmDelete = true }
        } else {
            BText("ARE YOU SURE? THIS CANNOT BE UNDONE.", 14.sp, FontWeight.Black)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BrutalButton("YES, DELETE", Modifier.weight(1f)) {
                    AppState.clearHistory()
                    confirmDelete = false
                    msg = "History deleted."
                }
                BrutalButton("CANCEL", Modifier.weight(1f), filled = false) { confirmDelete = false }
            }
        }

        if (msg.isNotEmpty()) BText(msg, 14.sp, FontWeight.Black)
    }
}
