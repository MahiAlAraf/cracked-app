package com.cracked.app

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.location.LocationManager
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import kotlin.math.max
import kotlin.math.min
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Locale

/** Newest known position from the phone, or null when none is stored. */
@Suppress("MissingPermission")
private fun lastKnown(ctx: Context): Location? {
    val lm = ctx.getSystemService(Context.LOCATION_SERVICE) as LocationManager
    var best: Location? = null
    for (provider in lm.getProviders(true)) {
        val l = try { lm.getLastKnownLocation(provider) } catch (e: SecurityException) { null } ?: continue
        if (best == null || l.time > best.time) best = l
    }
    return best
}

/** Turns coordinates into a place name such as "Dhaka, Bangladesh". Falls back to the coordinates. */
private fun placeName(ctx: Context, loc: Location): String {
    val coords = String.format(Locale.US, "%.4f, %.4f", loc.latitude, loc.longitude)
    return try {
        @Suppress("DEPRECATION")
        val list = Geocoder(ctx, Locale.ENGLISH).getFromLocation(loc.latitude, loc.longitude, 1)
        val a = list?.firstOrNull()
        val parts = listOfNotNull(a?.locality ?: a?.subAdminArea, a?.adminArea, a?.countryName).distinct()
        if (parts.isEmpty()) coords else parts.joinToString(", ")
    } catch (e: Exception) {
        coords
    }
}

/**
 * Location field with a GPS button. The phone's position is read once, only after the student
 * allows it, and the place name is saved on this phone only. "OPEN IN MAPS" shows it in a map app.
 */
@Composable
fun LocationPicker(location: String, onChange: (String) -> Unit, onMessage: (String) -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var busy by remember { mutableStateOf(false) }

    fun findPlace() {
        busy = true
        scope.launch {
            val text = withContext(Dispatchers.IO) {
                val loc = lastKnown(ctx)
                if (loc == null) null else placeName(ctx, loc)
            }
            busy = false
            if (text == null) {
                onMessage("No position yet. Turn on location, open a map app once, then try again.")
            } else {
                onChange(text)
                onMessage("Location found. Press save to keep it.")
            }
        }
    }

    val permission = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { result ->
        if (result.values.any { it }) findPlace() else onMessage("Location permission was not allowed. You can still type it.")
    }

    BrutalField(location, onChange, label = "location", singleLine = true)
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        BrutalButton(if (busy) "FINDING..." else "USE GPS", Modifier.weight(1f), filled = false, enabled = !busy, size = 13.sp) {
            val granted = ctx.checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
            if (granted) findPlace()
            else permission.launch(arrayOf(Manifest.permission.ACCESS_COARSE_LOCATION, Manifest.permission.ACCESS_FINE_LOCATION))
        }
        BrutalButton("OPEN IN MAPS", Modifier.weight(1f), filled = false, enabled = location.isNotBlank(), size = 13.sp) {
            try {
                ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=" + Uri.encode(location))))
            } catch (e: Exception) {
                onMessage("No map app found on this phone.")
            }
        }
    }
}

/** Upload and remove buttons for the profile photo. Removing asks first. */
@Composable
fun PhotoButtons(onMessage: (String) -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var confirm by remember { mutableStateOf(false) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            scope.launch {
                val path = withContext(Dispatchers.IO) {
                    val bytes = ctx.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                    if (bytes == null) null else saveAvatar(ctx, bytes)
                }
                if (path != null) {
                    AppState.setAvatar(path)
                    onMessage("Profile picture updated.")
                } else {
                    onMessage("Could not read that picture.")
                }
            }
        }
    }
    BrutalButton("UPLOAD PHOTO", filled = false) { picker.launch("image/*") }
    if (AppState.avatarPath.isNotEmpty()) {
        if (!confirm) {
            BrutalButton("REMOVE", filled = false) { confirm = true }
        } else {
            BText("REMOVE THIS PHOTO?", 13.sp, FontWeight.Black)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BrutalButton("YES", Modifier.weight(1f), size = 13.sp) {
                    try { File(AppState.avatarPath).delete() } catch (e: Exception) { /* nothing to delete */ }
                    AppState.setAvatar("")
                    confirm = false
                    onMessage("Profile picture removed.")
                }
                BrutalButton("NO", Modifier.weight(1f), filled = false, size = 13.sp) { confirm = false }
            }
        }
    }
}

/** Password, quick login and sign out for the active profile. */
@Composable
fun AccountSection(onMessage: (String) -> Unit) {
    val ctx = LocalContext.current
    val id = AppState.profileId
    val prof = Accounts.find(id) ?: return
    var oldPw by remember { mutableStateOf("") }
    var newPw by remember { mutableStateOf("") }
    var confirmDelete by remember { mutableStateOf(false) }

    SettingTitle("password")
    Note(if (prof.hasPassword) "This profile has a password." else "No password yet. Anyone holding this phone can open it.")
    if (prof.hasPassword) BrutalField(oldPw, { oldPw = it }, label = "current password", singleLine = true, password = true)
    BrutalField(newPw, { newPw = it }, label = if (prof.hasPassword) "new password" else "password", singleLine = true, password = true)
    BrutalButton(if (prof.hasPassword) "CHANGE PASSWORD" else "SET PASSWORD", filled = false) {
        if (prof.hasPassword && !Accounts.passwordOk(prof, oldPw)) {
            onMessage("Current password is wrong.")
        } else if (newPw.length < 4) {
            onMessage("Use at least 4 characters.")
        } else {
            Accounts.setPassword(id, newPw)
            oldPw = ""
            newPw = ""
            onMessage("Password saved.")
        }
    }
    if (prof.hasPassword) {
        BrutalButton("REMOVE PASSWORD", filled = false) {
            if (Accounts.passwordOk(prof, oldPw)) {
                Accounts.setPassword(id, "")
                oldPw = ""
                onMessage("Password removed.")
            } else {
                onMessage("Type the current password first.")
            }
        }
        SettingTitle("save password / quick login")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Chip("On", prof.quick) { Accounts.setQuick(id, true) }
            Chip("Off", !prof.quick) { Accounts.setQuick(id, false) }
        }
        Note(if (prof.quick) "Quick login is on: tapping your profile opens the app right away."
            else "Quick login is off: you must type the password every time you open this profile.")
    }

    SettingTitle("switch profile")
    BrutalButton("SWITCH PROFILE / SIGN OUT") { Accounts.signOut() }

    if (!confirmDelete) {
        BrutalButton("DELETE THIS PROFILE", filled = false) { confirmDelete = true }
    } else {
        BText("DELETE THIS PROFILE AND ALL ITS PROGRESS?", 13.sp, FontWeight.Black)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            BrutalButton("YES, DELETE", Modifier.weight(1f), size = 13.sp) {
                val deleteId = id
                Accounts.signOut()
                Accounts.delete(ctx, deleteId)
            }
            BrutalButton("CANCEL", Modifier.weight(1f), filled = false, size = 13.sp) { confirmDelete = false }
        }
    }
}

/** The file that holds this profile's signature image, or null before the app is ready. */
fun signatureFile(ctx: Context): File = File(ctx.filesDir, "signature_${AppState.profileId}.png")

/**
 * Turns a picked picture of a signature into black ink on a transparent background, cropped to the ink,
 * and stores it inside the app. Dark pixels become ink, light pixels (and already transparent ones) vanish.
 */
internal fun saveSignature(ctx: Context, bytes: ByteArray): Boolean {
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
    var sample = 1
    while (max(bounds.outWidth, bounds.outHeight) / sample > 1600) sample *= 2
    val opts = BitmapFactory.Options().apply { inSampleSize = sample }
    val src = BitmapFactory.decodeByteArray(bytes, 0, bytes.size, opts) ?: return false
    val w = src.width
    val h = src.height
    val pixels = IntArray(w * h)
    src.getPixels(pixels, 0, w, 0, 0, w, h)
    var minX = w
    var minY = h
    var maxX = -1
    var maxY = -1
    for (y in 0 until h) {
        for (x in 0 until w) {
            val px = pixels[y * w + x]
            val a = (px ushr 24) and 0xFF
            val r = (px shr 16) and 0xFF
            val g = (px shr 8) and 0xFF
            val b = px and 0xFF
            val dark = 255 - (r * 299 + g * 587 + b * 114) / 1000
            // Weak marks (paper grain, shadows) are dropped, strong ones are kept as full black.
            val ink = ((dark - 40) * 255 / 140).coerceIn(0, 255) * a / 255
            pixels[y * w + x] = ink shl 24
            if (ink > 24) {
                if (x < minX) minX = x
                if (x > maxX) maxX = x
                if (y < minY) minY = y
                if (y > maxY) maxY = y
            }
        }
    }
    if (maxX < 0) return false // Nothing that looks like ink.
    val all = Bitmap.createBitmap(pixels, w, h, Bitmap.Config.ARGB_8888)
    val pad = 8
    val left = max(minX - pad, 0)
    val top = max(minY - pad, 0)
    val right = min(maxX + pad, w - 1)
    val bottom = min(maxY + pad, h - 1)
    var out = Bitmap.createBitmap(all, left, top, right - left + 1, bottom - top + 1)
    if (out.width > 900) out = Bitmap.createScaledBitmap(out, 900, out.height * 900 / out.width, true)
    signatureFile(ctx).outputStream().use { out.compress(Bitmap.CompressFormat.PNG, 100, it) }
    return true
}

/** Upload a signature picture, remove it, and choose whether certificates use it. */
@Composable
fun SignatureSection(onMessage: (String) -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var confirm by remember { mutableStateOf(false) }
    val file = signatureFile(ctx)
    val bitmap = remember(AppState.sigVersion, AppState.profileId) {
        if (file.exists()) BitmapFactory.decodeFile(file.absolutePath) else null
    }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            scope.launch {
                val ok = withContext(Dispatchers.IO) {
                    val bytes = ctx.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                    if (bytes == null) false else saveSignature(ctx, bytes)
                }
                if (ok) {
                    AppState.sigEnabled = true
                    AppState.sigVersion += 1
                    AppState.saveSettings()
                    onMessage("Signature saved.")
                } else {
                    onMessage("Could not find a signature in that picture.")
                }
            }
        }
    }
    SettingTitle("signature")
    Note("Use a black signature on a white or transparent background. Without one, your name is written in a script font.")
    if (bitmap != null) {
        Box(
            Modifier.fillMaxWidth().height(90.dp).background(Color.White, RoundedCornerShape(8.dp)).padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(bitmap.asImageBitmap(), contentDescription = "Your signature", contentScale = ContentScale.Fit, modifier = Modifier.fillMaxSize())
        }
    }
    BrutalButton(if (bitmap == null) "UPLOAD SIGNATURE" else "REPLACE SIGNATURE", filled = false) { picker.launch("image/*") }
    if (bitmap != null) {
        BText("USE ON CERTIFICATES", 12.sp, FontWeight.Black)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Chip("On", AppState.sigEnabled) {
                AppState.sigEnabled = true
                AppState.sigVersion += 1
                AppState.saveSettings()
            }
            Chip("Off", !AppState.sigEnabled) {
                AppState.sigEnabled = false
                AppState.sigVersion += 1
                AppState.saveSettings()
            }
        }
        if (!confirm) {
            BrutalButton("REMOVE SIGNATURE", filled = false) { confirm = true }
        } else {
            BText("REMOVE THIS SIGNATURE?", 13.sp, FontWeight.Black)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BrutalButton("YES", Modifier.weight(1f), size = 13.sp) {
                    try { file.delete() } catch (e: Exception) { /* nothing to delete */ }
                    AppState.sigVersion += 1
                    confirm = false
                    onMessage("Signature removed.")
                }
                BrutalButton("NO", Modifier.weight(1f), filled = false, size = 13.sp) { confirm = false }
            }
        }
    }
}
