package com.cracked.app

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import kotlin.math.max
import kotlin.math.min

private const val RELEASES_URL = "https://github.com/MahiAlAraf/cracked-app/releases/latest"

/** Crops the picked photo to a square, shrinks it, and stores it inside the app. */
internal fun saveAvatar(ctx: Context, bytes: ByteArray): String? {
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
    var sample = 1
    while (max(bounds.outWidth, bounds.outHeight) / sample > 1200) sample *= 2
    val opts = BitmapFactory.Options().apply { inSampleSize = sample }
    val src = BitmapFactory.decodeByteArray(bytes, 0, bytes.size, opts) ?: return null
    val side = min(src.width, src.height)
    val square = Bitmap.createBitmap(src, (src.width - side) / 2, (src.height - side) / 2, side, side)
    val small = Bitmap.createScaledBitmap(square, 400, 400, true)
    val file = File(ctx.filesDir, "avatar_${AppState.profileId}.jpg")
    file.outputStream().use { small.compress(Bitmap.CompressFormat.JPEG, 90, it) }
    return file.absolutePath
}

@Composable
private fun ThemeSwatch(t: ThemeDef, selected: Boolean, modifier: Modifier) {
    val p = LocalPalette.current
    val shape = RoundedCornerShape(10.dp)
    Column(
        modifier
            .background(t.bg, shape)
            .border(if (selected) 5.dp else 2.dp, p.fg, shape)
            .clickable { AppState.applyTheme(t.id) }
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            for (col in listOf(t.accent, t.accent2, t.surface)) {
                Box(Modifier.size(16.dp).background(col, RoundedCornerShape(4.dp)).border(1.5.dp, t.fg, RoundedCornerShape(4.dp)))
            }
        }
        Spacer(Modifier.height(6.dp))
        BText(t.label.uppercase(), 10.sp, FontWeight.Black, color = t.fg)
    }
}

/** A tappable sample of one UI style, drawn in that style. */
@Composable
private fun StyleCard(def: StyleDef, selected: Boolean, onPick: () -> Unit) {
    val outer = LocalPalette.current
    val pal = if (def.id == "cyber") cyberPalette() else outer
    CompositionLocalProvider(LocalStyle provides def, LocalPalette provides pal) {
        var backdrop = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
        backdrop = if (def.id == "glass") {
            backdrop.background(Brush.linearGradient(listOf(pal.accent, pal.accent2)))
        } else {
            backdrop.background(pal.bg)
        }
        Box(backdrop.padding(12.dp)) {
            BrutalBox(filled = selected, onClick = onPick) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    BText(def.label.uppercase(), 15.sp, FontWeight.Black, modifier = Modifier.weight(1f))
                    if (selected) BText("SELECTED", 11.sp, FontWeight.Black)
                }
                BText(def.blurb, 12.sp, FontWeight.Normal, color = LocalPalette.current.dim)
            }
        }
    }
}

@Composable
fun SettingsScreen(back: (() -> Unit)?, openAi: () -> Unit, openLayout: () -> Unit) {
    val ctx = LocalContext.current
    var name by remember { mutableStateOf(AppState.name) }
    var email by remember { mutableStateOf(AppState.email) }
    var location by remember { mutableStateOf(AppState.extras["location"] ?: "") }
    var judge by remember { mutableStateOf(AppState.judgeUrl) }
    var hour by remember { mutableIntStateOf(AppState.notifyHour) }
    var msg by remember { mutableStateOf("") }
    var confirmDelete by remember { mutableStateOf(false) }
    var section by rememberSaveable { mutableStateOf("profile") }

    fun applyNotify(on: Boolean, h: Int) {
        AppState.notifyOn = on
        AppState.notifyHour = h
        AppState.saveSettings()
        if (on) Notify.schedule(ctx) else Notify.cancel(ctx)
    }

    ScreenFrame("SETTINGS", back, profile = back == null) {
        Row(
            Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(
                "profile" to "Profile", "custom" to "Customization",
                "ai" to "AI Settings", "other" to "More"
            ).forEach { (id, label) ->
                Chip(label, section == id) {
                    section = id
                    msg = ""
                }
            }
        }

        when (section) {
            "profile" -> {
                SettingTitle("profile picture")
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    Avatar(84.dp)
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
                        PhotoButtons { msg = it }
                    }
                }

                SettingTitle("details")
                BrutalField(name, { name = it }, label = "name", singleLine = true)
                BrutalField(email, { email = it }, label = "email", singleLine = true)
                if (email.isNotBlank() && !isValidEmail(email)) BText(EMAIL_ERROR, 12.sp, FontWeight.Bold)
                LocationPicker(location, { location = it }) { msg = it }
                Note("Changes apply to new certificates. Issued ones keep their name.")
                BrutalButton("SAVE PROFILE") {
                    if (name.isNotBlank() && isValidEmail(email)) {
                        AppState.saveProfile(name.trim(), email.trim())
                        AppState.extras["location"] = location.trim()
                        AppState.saveSettings()
                        Accounts.syncNames()
                        msg = "Profile saved."
                    } else {
                        msg = if (name.isBlank()) "Enter your name." else EMAIL_ERROR
                    }
                }

                AccountSection { msg = it }
            }

            "custom" -> {
                SettingTitle("language")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Chip("English", AppState.lang == "en") {
                        AppState.lang = "en"
                        AppState.saveSettings()
                    }
                    Chip("\u09AC\u09BE\u0982\u09B2\u09BE", AppState.lang == "bn") {
                        AppState.lang = "bn"
                        AppState.saveSettings()
                    }
                }
                Note("Bangla changes the menus, buttons and lessons. Code and certificates stay in English.")

                SettingTitle("font")
                Note("Pick the typeface of the whole app. Code and the terminal always stay monospace.")
                Row(
                    Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    APP_FONTS.forEach { f ->
                        Chip(f.label, AppState.fontId == f.id) {
                            AppState.fontId = f.id
                            AppState.saveSettings()
                        }
                    }
                }
                BText("The quick brown fox jumps over the lazy dog 0123456789", 15.sp, FontWeight.Medium)

                SettingTitle("click sound")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Chip("On", AppState.soundOn) {
                        AppState.soundOn = true
                        AppState.saveSettings()
                    }
                    Chip("Off", !AppState.soundOn) {
                        AppState.soundOn = false
                        AppState.saveSettings()
                    }
                }
                if (AppState.soundOn) {
                    Note("Pick the sound you like. Tap one to hear it.")
                    Row(
                        Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Feedback.SOUNDS.forEachIndexed { i, soundName ->
                            Chip("${i + 1} $soundName", AppState.soundId == i) {
                                AppState.soundId = i
                                AppState.saveSettings()
                            }
                        }
                    }
                }

                SettingTitle("vibration")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Chip("On", AppState.vibrateOn) {
                        AppState.vibrateOn = true
                        AppState.saveSettings()
                    }
                    Chip("Off", !AppState.vibrateOn) {
                        AppState.vibrateOn = false
                        AppState.saveSettings()
                    }
                }
                Note("Sound and vibration are separate. Turn on either one or both, and every tap in the app will use them.")

                SettingTitle("colour theme")
                THEMES.chunked(3).forEach { row ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { t -> ThemeSwatch(t, t.id == AppState.themeId, Modifier.weight(1f)) }
                    }
                }
                SettingTitle("ui style")
                Note("Changes how cards, buttons and fields look: borders, shadows, depth and corners. Your colour theme stays. Each profile keeps its own style. Cyberpunk always uses its own dark neon colours.")
                UI_STYLES.forEach { def ->
                    StyleCard(def, AppState.uiStyle == def.id) {
                        AppState.uiStyle = def.id
                        AppState.saveSettings()
                    }
                }

                SettingTitle("advanced customization")
                Note("Move, enlarge, shrink or hide the cards on the Code and Student pages. Saved for this profile only.")
                BrutalButton("OPEN LAYOUT EDITOR", filled = false) { openLayout() }

                SettingTitle("Use as Login Theme")
                val isLoginTheme = Accounts.loginTheme.value == AppState.themeId
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Chip("On", isLoginTheme) { Accounts.setLoginTheme(AppState.themeId) }
                    Chip("Off", !isLoginTheme) { if (isLoginTheme) Accounts.setLoginTheme("") }
                }
                Note("When on, the profile picker uses the theme selected above, for everyone on this phone. Whoever changes it last decides. When off, the picker follows your phone's light or dark setting.")
            }

            "ai" -> {
                SettingTitle("ai service")
                val providerName = AiProviders.byId(AppState.aiProvider).label
                BText(
                    if (AppState.aiReady) "ACTIVE: $providerName" else "NOT SET UP",
                    14.sp, FontWeight.Black
                )
                Note("Choose Anthropic, ChatGPT, Gemini or your own server, set the model and add the key.")
                BrutalButton("OPEN AI SERVICE", filled = false) { openAi() }
            }

            else -> {
                SettingTitle("daily quiz alert")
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

                SettingTitle("compiler server")
                Note("Python, C and Java run on your phone without internet. Other languages use this server. The Advanced Compiling switch is on the Compiler screen.")
                BrutalField(judge, { judge = it }, label = "judge0 url", singleLine = true)
                BrutalButton("SAVE COMPILER SETTINGS") {
                    AppState.judgeUrl = judge.trim().ifEmpty { "https://ce.judge0.com" }
                    AppState.saveSettings()
                    msg = "Saved."
                }

                SettingTitle("app updates")
                val version = try {
                    ctx.packageManager.getPackageInfo(ctx.packageName, 0).versionName ?: "?"
                } catch (e: Exception) {
                    "?"
                }
                BText("INSTALLED VERSION $version", 13.sp, FontWeight.Bold)
                BrutalButton("CHECK FOR UPDATES", filled = false) {
                    try {
                        ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(RELEASES_URL)))
                    } catch (e: Exception) {
                        msg = "No browser found."
                    }
                }
                Note("Opens the releases page. Download the newest APK and install it over this one.")

                SettingTitle("history")
                Note("Deleting history erases progress, points, levels, streak and quiz records of this profile. Certificates are kept.")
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
            }
        }

        if (msg.isNotEmpty()) BText(msg, 14.sp, FontWeight.Black)
    }
}
