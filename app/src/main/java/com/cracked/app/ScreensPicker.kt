package com.cracked.app

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Shown before the app opens. Everyone who uses this phone has their own profile, kept only on
 * the phone. A profile with a password asks for it, unless quick login is on.
 */
@Composable
fun ProfilePickerScreen() {
    val ctx = LocalContext.current
    val p = LocalPalette.current
    var creating by remember { mutableStateOf(Accounts.profiles.isEmpty()) }
    var asking by remember { mutableStateOf<LocalProfile?>(null) }
    var typed by remember { mutableStateOf("") }
    var msg by remember { mutableStateOf("") }
    var fails by remember { mutableStateOf(0) }
    var lockUntil by remember { mutableStateOf(0L) }

    // Create form
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pw by remember { mutableStateOf("") }
    var pw2 by remember { mutableStateOf("") }
    var quick by remember { mutableStateOf(true) }

    ScreenFrame("CRACKED", null) {
        val target = asking
        when {
            target != null -> {
                BText("WELCOME BACK", 12.sp, FontWeight.Black)
                BText(target.name, 26.sp, FontWeight.Black)
                BrutalField(typed, { typed = it }, label = "password", singleLine = true, password = true)
                BrutalButton("OPEN") {
                    val now = System.currentTimeMillis()
                    if (now < lockUntil) {
                        msg = "Too many wrong tries. Wait " + ((lockUntil - now) / 1000 + 1) + " seconds."
                    } else if (Accounts.passwordOk(target, typed)) {
                        fails = 0
                        Accounts.signIn(ctx, target.id)
                    } else {
                        fails += 1
                        msg = "Wrong password."
                        if (fails >= 5) {
                            fails = 0
                            lockUntil = now + 30_000L
                            msg = "Too many wrong tries. Try again in 30 seconds."
                        }
                    }
                }
                BrutalButton("BACK", filled = false) {
                    asking = null
                    typed = ""
                    msg = ""
                }
            }
            creating -> {
                if (Accounts.profiles.isEmpty()) {
                    BText("LEARN CODE.\nRUN CODE.\nGET CERTIFIED.", 30.sp, FontWeight.Black, lineHeight = 36.sp)
                }
                BText(
                    "Make your profile. Your name and email are printed on your certificates. " +
                        "Everything is saved only on this phone.",
                    13.sp, FontWeight.Normal
                )
                BrutalField(name, { name = it }, label = "full name", hint = "e.g. Sam Rahman", singleLine = true)
                BrutalField(
                    email, { email = it }, label = "email", hint = "you@example.com",
                    singleLine = true, keyboard = KeyboardType.Email
                )
                if (email.isNotBlank() && !isValidEmail(email)) BText(EMAIL_ERROR, 12.sp, FontWeight.Bold)
                BrutalField(pw, { pw = it }, label = "password (optional)", singleLine = true, password = true)
                if (pw.isNotEmpty()) {
                    BrutalField(pw2, { pw2 = it }, label = "repeat password", singleLine = true, password = true)
                    BText("Quick login: open this profile with one tap, without typing the password.", 12.sp, FontWeight.Normal)
                    androidx.compose.foundation.layout.Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Chip("Quick login on", quick) { quick = true }
                        Chip("Ask every time", !quick) { quick = false }
                    }
                }
                val ok = name.isNotBlank() && isValidEmail(email)
                BrutalButton("CREATE PROFILE", enabled = ok) {
                    if (pw.isNotEmpty() && pw.length < 4) {
                        msg = "Use at least 4 characters for the password."
                    } else if (pw != pw2 && pw.isNotEmpty()) {
                        msg = "The two passwords are different."
                    } else {
                        Accounts.create(ctx, name.trim(), email.trim(), pw, quick)
                    }
                }
                if (Accounts.profiles.isNotEmpty()) {
                    BrutalButton("BACK", filled = false) {
                        creating = false
                        msg = ""
                    }
                }
            }
            else -> {
                BText("WHO IS LEARNING?", 26.sp, FontWeight.Black)
                BText("Pick your profile. Each one keeps its own progress, points, syllabi and certificates.", 12.sp, FontWeight.Normal)
                Accounts.profiles.forEach { prof ->
                    BrutalBox(onClick = {
                        if (!prof.hasPassword || prof.quick) {
                            Accounts.signIn(ctx, prof.id)
                        } else {
                            asking = prof
                        }
                    }) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                Modifier
                                    .size(48.dp)
                                    .background(p.accent, CircleShape)
                                    .border(3.dp, p.fg, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                BText(firstGlyph(prof.name).uppercase().ifEmpty { "?" }, 20.sp, FontWeight.Black, color = p.onAccent)
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                BText(prof.name, 17.sp, FontWeight.Black)
                                BText(
                                    when {
                                        !prof.hasPassword -> "NO PASSWORD"
                                        prof.quick -> "QUICK LOGIN"
                                        else -> "PASSWORD REQUIRED"
                                    },
                                    11.sp, FontWeight.Bold, color = p.dim
                                )
                            }
                        }
                    }
                }
                BrutalButton("NEW PROFILE") {
                    name = ""; email = ""; pw = ""; pw2 = ""; quick = true
                    creating = true
                }
            }
        }
        if (msg.isNotEmpty()) BText(msg, 14.sp, FontWeight.Black)
    }
}
