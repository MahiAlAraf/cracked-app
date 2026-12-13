package com.cracked.app

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
    var template by remember {
        val saved = AppState.extras["coverTemplate"] ?: "classic"
        mutableStateOf(if (CoverTemplates.all.any { it.id == saved }) saved else "classic")
    }
    var thumbs by remember { mutableStateOf<Map<String, Bitmap>>(emptyMap()) }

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

    val ready = institution.isNotBlank() && topic.isNotBlank() && studentName.isNotBlank()

    // Previews of every design, drawn from the details typed above. Redrawn shortly after typing stops.
    val sample = CoverInfo(
        institution.trim(), faculty.trim(), subject.trim(), topic.trim(), coverage,
        studentName.trim(), studentId.trim(), submittedTo.trim(), date.trim()
    )
    LaunchedEffect(ready, sample, logo) {
        if (!ready) {
            thumbs = emptyMap()
        } else {
            kotlinx.coroutines.delay(400)
            val usedLogo = logo
            thumbs = withContext(Dispatchers.Default) {
                CoverTemplates.all.associate { t -> t.id to CoverRender.bitmap(sample, usedLogo, 0.45f, t.id) }
            }
        }
    }

    suspend fun findLogo(wanted: String) {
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
        status = ""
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
        InstitutionField(institution, { institution = it }, label = "university / institution name", hint = "e.g. East West University")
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

        SectionLabel("6  design")
        if (!ready) {
            BrutalBox {
                BText("LOCKED", 14.sp, FontWeight.Black)
                Spacer(Modifier.height(4.dp))
                BText(
                    "Fill in the institution, the topic and your name above. The designs open as soon as " +
                        "those are filled, and each one shows your own details.",
                    12.sp, FontWeight.Normal
                )
            }
        } else {
            BText("Tap a design. Each preview is drawn with your details.", 12.sp, FontWeight.Normal, color = p.dim)
            Row(
                Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CoverTemplates.all.forEach { t ->
                    val picked = template == t.id
                    Column(
                        Modifier
                            .width(118.dp)
                            .clickable {
                                template = t.id
                                AppState.extras["coverTemplate"] = t.id
                                AppState.saveSettings()
                            },
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        val bmp = thumbs[t.id]
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .aspectRatio(595f / 842f)
                                .border(if (picked) 4.dp else 1.5.dp, if (picked) p.accent else p.fg),
                            contentAlignment = Alignment.Center
                        ) {
                            if (bmp != null) {
                                Image(
                                    bitmap = bmp.asImageBitmap(),
                                    contentDescription = t.name,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Fit
                                )
                            } else {
                                BText("...", 14.sp, FontWeight.Bold, color = p.dim)
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                        BText(t.name, 11.sp, if (picked) FontWeight.Black else FontWeight.Normal)
                    }
                }
            }
            BrutalButton("LOAD LOGO INTO THE DESIGNS", filled = false, enabled = !busy) {
                scope.launch {
                    busy = true
                    findLogo(institution.trim())
                    busy = false
                }
            }
        }

        SectionLabel("7  format")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Chip("Docs", format == "DOCS") { format = "DOCS" }
            Chip("Image", format == "IMAGE") { format = "IMAGE" }
            Chip("PDF", format == "PDF") { format = "PDF" }
        }

        BrutalButton(if (busy) "WORKING..." else "GENERATE COVER PAGE", enabled = ready && !busy) {
            scope.launch {
                busy = true
                try {
                    val wanted = institution.trim()
                    if (!logoOwn && logoFor != wanted) {
                        findLogo(wanted)
                    }
                    status = "Building the cover page..."
                    val info = CoverInfo(
                        wanted, faculty.trim(), subject.trim(), topic.trim(), coverage,
                        studentName.trim(), studentId.trim(), submittedTo.trim(), date.trim()
                    )
                    val usedLogo = logo
                    val built = withContext(Dispatchers.Default) {
                        Pair(CoverRender.bitmap(info, usedLogo, 1.5f, template), CoverRender.file(info, usedLogo, format, template))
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
