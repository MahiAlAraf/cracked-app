package com.cracked.app

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.max

private fun decodeScaled(bytes: ByteArray, maxSide: Int): Bitmap? {
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
    var sample = 1
    while (max(bounds.outWidth, bounds.outHeight) / sample > maxSide) sample *= 2
    val opts = BitmapFactory.Options().apply { inSampleSize = sample }
    return BitmapFactory.decodeByteArray(bytes, 0, bytes.size, opts)
}

private val COVERAGE = listOf("Assignment", "Essay", "Report", "Lab Report", "Project", "Case Study")

@Composable
fun CoverPageScreen(back: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val p = LocalPalette.current

    var institution by remember { mutableStateOf(AppState.extras["institution"] ?: "") }
    var faculty by remember { mutableStateOf(AppState.extras["department"] ?: "") }
    var subject by remember { mutableStateOf("") }
    var topic by remember { mutableStateOf("") }
    var coverage by remember { mutableStateOf("Assignment") }
    var studentName by remember { mutableStateOf(AppState.name) }
    var studentId by remember { mutableStateOf(AppState.extras["studentId"] ?: "") }
    var submittedTo by remember { mutableStateOf("") }
    var date by remember { mutableStateOf(SimpleDateFormat("d MMMM yyyy", Locale.ENGLISH).format(Date())) }
    var format by remember { mutableStateOf("DOCS") }

    var logo by remember { mutableStateOf<Bitmap?>(null) }
    var logoFor by remember { mutableStateOf("") }
    var logoOwn by remember { mutableStateOf(false) }
    var logoNote by remember { mutableStateOf("") }

    var busy by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf("") }
    var preview by remember { mutableStateOf<Bitmap?>(null) }
    var files by remember { mutableStateOf<List<OutFile>>(emptyList()) }

    val logoPicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            scope.launch {
                val bmp = withContext(Dispatchers.IO) {
                    val bytes = ctx.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                    if (bytes == null) null else decodeScaled(bytes, 1000)
                }
                if (bmp != null) {
                    logo = bmp
                    logoOwn = true
                    logoNote = "Using the logo you picked."
                } else {
                    logoNote = "Could not read that image."
                }
            }
        }
    }

    ScreenFrame("COVER PAGE", back) {
        SectionLabel("1  what is it for")
        Row(
            Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            COVERAGE.forEach { c -> Chip(c, c == coverage) { coverage = c } }
        }

        SectionLabel("2  institution")
        BrutalField(
            institution, { institution = it },
            label = "university / institution name", hint = "e.g. East West University", singleLine = true
        )
        BrutalField(
            faculty, { faculty = it },
            label = "faculty / department", hint = "e.g. Dept. of Computer Science and Engineering", singleLine = true
        )

        SectionLabel("3  work details")
        BrutalField(subject, { subject = it }, label = "subject / course", hint = "e.g. CSE103 Structured Programming", singleLine = true)
        BrutalField(topic, { topic = it }, label = "topic / title", hint = "What is this work about?", minHeight = 70.dp)

        SectionLabel("4  student")
        BrutalField(studentName, { studentName = it }, label = "your name", singleLine = true)
        BrutalField(studentId, { studentId = it }, label = "student id (optional)", singleLine = true)
        BrutalField(submittedTo, { submittedTo = it }, label = "submitted to (optional)", hint = "Teacher name and title", singleLine = true)
        BrutalField(date, { date = it }, label = "date", singleLine = true)

        SectionLabel("5  logo")
        BText(
            "The official logo is looked up online from the institution name when you generate. " +
                "Check that it is the right one.",
            12.sp, FontWeight.Normal
        )
        val shownLogo = logo
        if (shownLogo != null) {
            Image(
                bitmap = shownLogo.asImageBitmap(),
                contentDescription = "Logo",
                modifier = Modifier.height(90.dp).border(2.dp, p.fg),
                contentScale = ContentScale.Fit
            )
        }
        if (logoNote.isNotEmpty()) BText(logoNote, 12.sp, FontWeight.Bold)
        BrutalButton("PICK MY OWN LOGO", filled = false) { logoPicker.launch("image/*") }
        if (shownLogo != null) {
            BrutalButton("REMOVE LOGO", filled = false) {
                logo = null
                logoOwn = true
                logoNote = "Cover page will have no logo."
            }
        }

        SectionLabel("6  format")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Chip("Docs", format == "DOCS") { format = "DOCS" }
            Chip("Image", format == "IMAGE") { format = "IMAGE" }
            Chip("PDF", format == "PDF") { format = "PDF" }
        }

        val ready = institution.isNotBlank() && topic.isNotBlank() && studentName.isNotBlank()
        BrutalButton(if (busy) "WORKING..." else "GENERATE COVER PAGE", enabled = ready && !busy) {
            scope.launch {
                busy = true
                try {
                    val wanted = institution.trim()
                    if (!logoOwn && logoFor != wanted) {
                        status = "Looking for the official logo..."
                        logo = null
                        try {
                            val found = LogoFinder.find(wanted)
                            if (found != null) {
                                logo = found.bitmap
                                logoNote = "Logo found: ${found.matchedName}"
                            } else {
                                logoNote = "No official logo found online. You can pick one yourself."
                            }
                        } catch (e: Exception) {
                            logoNote = "Could not look up the logo (no internet?)."
                        }
                        logoFor = wanted
                    }
                    status = "Building the cover page..."
                    val info = CoverInfo(
                        wanted, faculty.trim(), subject.trim(), topic.trim(), coverage,
                        studentName.trim(), studentId.trim(), submittedTo.trim(), date.trim()
                    )
                    val usedLogo = logo
                    val built = withContext(Dispatchers.Default) {
                        Pair(CoverRender.bitmap(info, usedLogo, 1.5f), CoverRender.file(info, usedLogo, format))
                    }
                    preview = built.first
                    files = listOf(built.second)
                    status = "Done."
                } catch (e: Exception) {
                    status = "Failed: ${e.message}"
                }
                busy = false
            }
        }
        if (!ready) BText("Fill in the institution, the topic and your name.", 12.sp, FontWeight.Normal, color = p.dim)
        if (status.isNotEmpty()) BText(status, 13.sp, FontWeight.Bold)

        val shown = preview
        if (shown != null) {
            SectionLabel("result")
            Image(
                bitmap = shown.asImageBitmap(),
                contentDescription = "Cover page preview",
                modifier = Modifier.fillMaxWidth().border(3.dp, p.fg),
                contentScale = ContentScale.FillWidth
            )
            BrutalButton("SAVE TO DOWNLOADS") { status = Files.saveAll(ctx, files) }
            BrutalButton("SHARE", filled = false) {
                try {
                    Files.share(ctx, files)
                } catch (e: Exception) {
                    status = "Share failed: ${e.message}"
                }
            }
        }
    }
}
