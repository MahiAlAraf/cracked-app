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
import androidx.compose.foundation.layout.Arrangement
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

    SectionLabel("password")
    BText(
        if (prof.hasPassword) "This profile has a password." else "No password yet. Anyone holding this phone can open it.",
        12.sp, FontWeight.Normal
    )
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
        SectionLabel("save password / quick login")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Chip("On", prof.quick) { Accounts.setQuick(id, true) }
            Chip("Off", !prof.quick) { Accounts.setQuick(id, false) }
        }
        BText(
            if (prof.quick) "Quick login is on: tapping your profile opens the app right away."
            else "Quick login is off: you must type the password every time you open this profile.",
            12.sp, FontWeight.Normal
        )
    }

    SectionLabel("switch profile")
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
