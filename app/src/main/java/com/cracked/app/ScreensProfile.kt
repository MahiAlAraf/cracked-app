package com.cracked.app

import android.net.Uri
import android.util.Patterns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/**
 * The student's own page. It is opened by tapping the picture or name at the top of the three main
 * tabs, so it can never be opened from inside a lesson or an exam. Name and email are required;
 * everything else is optional.
 */
@Composable
fun ProfileScreen(back: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var name by remember { mutableStateOf(AppState.name) }
    var email by remember { mutableStateOf(AppState.email) }
    var phone by remember { mutableStateOf(AppState.extras["phone"] ?: "") }
    var institution by remember { mutableStateOf(AppState.extras["institution"] ?: "") }
    var department by remember { mutableStateOf(AppState.extras["department"] ?: "") }
    var studentId by remember { mutableStateOf(AppState.extras["studentId"] ?: "") }
    var location by remember { mutableStateOf(AppState.extras["location"] ?: "") }
    var bio by remember { mutableStateOf(AppState.extras["bio"] ?: "") }
    var msg by remember { mutableStateOf("") }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            scope.launch {
                val path = withContext(Dispatchers.IO) {
                    val bytes = ctx.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                    if (bytes == null) null else saveAvatar(ctx, bytes)
                }
                if (path != null) {
                    AppState.setAvatar(path)
                    msg = "Profile picture updated."
                } else {
                    msg = "Could not read that picture."
                }
            }
        }
    }

    ScreenFrame("MY PROFILE", back) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            Avatar(110.dp)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
                BrutalButton("UPLOAD PHOTO", filled = false) { picker.launch("image/*") }
                if (AppState.avatarPath.isNotEmpty()) {
                    BrutalButton("REMOVE", filled = false) {
                        try {
                            File(AppState.avatarPath).delete()
                        } catch (e: Exception) {
                            // Nothing to delete.
                        }
                        AppState.setAvatar("")
                        msg = "Profile picture removed."
                    }
                }
            }
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatBox("POINTS", "${AppState.totalPoints()}", Modifier.weight(1f))
            StatBox("STREAK", "${AppState.streak}D", Modifier.weight(1f))
            StatBox("CERTS", "${AppState.certs.size}", Modifier.weight(1f))
        }

        SectionLabel("profile")
        BrutalField(name, { name = it }, label = "name", singleLine = true)
        BrutalField(email, { email = it }, label = "email", singleLine = true, keyboard = KeyboardType.Email)

        SectionLabel("optional details")
        BText("You can leave these empty. Institution, department and student id fill in your cover pages.", 12.sp, FontWeight.Normal)
        BrutalField(institution, { institution = it }, label = "institution", singleLine = true)
        BrutalField(department, { department = it }, label = "department", singleLine = true)
        BrutalField(studentId, { studentId = it }, label = "student id", singleLine = true)
        BrutalField(phone, { phone = it }, label = "phone", singleLine = true, keyboard = KeyboardType.Phone)
        BrutalField(location, { location = it }, label = "location", singleLine = true)
        BrutalField(bio, { bio = it }, label = "about me", minHeight = 80.dp)

        BrutalButton("SAVE PROFILE") {
            if (name.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()) {
                AppState.saveProfile(name.trim(), email.trim())
                AppState.extras["phone"] = phone.trim()
                AppState.extras["institution"] = institution.trim()
                AppState.extras["department"] = department.trim()
                AppState.extras["studentId"] = studentId.trim()
                AppState.extras["location"] = location.trim()
                AppState.extras["bio"] = bio.trim()
                AppState.saveSettings()
                msg = "Profile saved."
            } else {
                msg = "Enter a name and a valid email."
            }
        }
        BText("Changes apply to new certificates. Issued ones keep their name.", 12.sp, FontWeight.Normal)
        if (msg.isNotEmpty()) BText(msg, 14.sp, FontWeight.Black)
    }
}
