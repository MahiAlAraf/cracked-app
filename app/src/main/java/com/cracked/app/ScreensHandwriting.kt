package com.cracked.app

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.runtime.*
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
import java.io.ByteArrayOutputStream
import kotlin.math.max

private fun displayName(ctx: Context, uri: Uri): String {
    ctx.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { c ->
        if (c.moveToFirst()) return c.getString(0) ?: "file"
    }
    return "file"
}

/** Shrinks photos so they stay under the API size limit. Returns null if the image cannot be read. */
private fun prepareImage(bytes: ByteArray): Attachment? {
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
    var sample = 1
    while (max(bounds.outWidth, bounds.outHeight) / sample > 3000) sample *= 2
    val opts = BitmapFactory.Options().apply { inSampleSize = sample }
    val bmp = BitmapFactory.decodeByteArray(bytes, 0, bytes.size, opts) ?: return null
    val longest = max(bmp.width, bmp.height)
    val scaled = if (longest > 1568) {
        val f = 1568f / longest
        Bitmap.createScaledBitmap(bmp, (bmp.width * f).toInt(), (bmp.height * f).toInt(), true)
    } else {
        bmp
    }
    val out = ByteArrayOutputStream()
    scaled.compress(Bitmap.CompressFormat.JPEG, 85, out)
    return Attachment("image/jpeg", out.toByteArray())
}

@Composable
fun HandwritingScreen(go: (Nav) -> Unit, back: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val p = LocalPalette.current

    var task by remember { mutableStateOf("") }
    var attachment by remember { mutableStateOf<Attachment?>(null) }
    var fileLabel by remember { mutableStateOf("") }
    var solveWithAi by remember { mutableStateOf(true) }
    var format by remember { mutableStateOf(OutFormat.PDF) }
    var busy by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var files by remember { mutableStateOf<List<OutFile>>(emptyList()) }
    var preview by remember { mutableStateOf<Bitmap?>(null) }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            scope.launch {
                status = "Reading file..."
                try {
                    val mime = ctx.contentResolver.getType(uri) ?: ""
                    val name = displayName(ctx, uri)
                    val data = withContext(Dispatchers.IO) {
                        ctx.contentResolver.openInputStream(uri)?.use { it.readBytes() } ?: ByteArray(0)
                    }
                    when {
                        mime == "application/pdf" -> {
                            attachment = Attachment("application/pdf", data)
                            fileLabel = name
                            status = ""
                        }
                        mime.startsWith("image/") -> {
                            val prepared = withContext(Dispatchers.Default) { prepareImage(data) }
                            attachment = prepared
                            fileLabel = name
                            status = if (prepared == null) "Could not read that image." else ""
                        }
                        mime.contains("wordprocessingml") -> {
                            task = (task + "\n" + Office.docxText(data)).trim()
                            fileLabel = name
                            status = ""
                        }
                        else -> {
                            task = (task + "\n" + data.toString(Charsets.UTF_8)).trim()
                            fileLabel = name
                            status = ""
                        }
                    }
                } catch (e: Exception) {
                    status = "Could not open that file: ${e.message}"
                }
            }
        }
    }

    suspend fun render(text: String) {
        status = "Writing by hand..."
        val built = withContext(Dispatchers.Default) { Writer.build(ctx, text, format) }
        files = built.files
        preview = built.preview
        status = "Done. ${built.files.size} file(s) ready."
    }

    ScreenFrame("HANDWRITING", back) {
        SectionLabel("1  import")
        BrutalButton("PICK FILE (IMAGE, PDF, DOCX, TXT)", filled = false) {
            picker.launch(
                arrayOf(
                    "image/*", "application/pdf", "text/plain",
                    "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                )
            )
        }
        if (fileLabel.isNotEmpty()) BText("[X] $fileLabel", 12.sp)
        BrutalField(
            task, { task = it },
            label = if (solveWithAi) "assignment text (optional if file attached)" else "text to write by hand",
            minHeight = 120.dp
        )

        SectionLabel("2  mode")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Chip("Solve with AI", solveWithAi) { solveWithAi = true }
            Chip("Write my text", !solveWithAi) { solveWithAi = false }
        }

        SectionLabel("3  output format")
        Row(
            Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutFormat.values().forEach { f -> Chip(f.label, f == format) { format = f } }
        }

        if (solveWithAi && !AppState.aiReady) {
            BText("AI mode needs an AI service. Choose one and add your key.", 13.sp, FontWeight.Bold)
            BrutalButton("OPEN AI SERVICE", filled = false) { go(Nav.AiService) }
        }

        BrutalButton(if (busy) "WORKING..." else "GENERATE", enabled = !busy) {
            scope.launch {
                busy = true
                try {
                    var text = task
                    if (solveWithAi) {
                        if (!AppState.aiReady) {
                            status = "Set up an AI service first (Settings > AI Service)."
                            busy = false
                            return@launch
                        }
                        if (task.isBlank() && attachment == null) {
                            status = "Import a file or type the task first."
                            busy = false
                            return@launch
                        }
                        status = "Solving..."
                        text = Ai.solve(task, attachment)
                    } else if (task.isBlank()) {
                        status = "Type or import the text to write."
                        busy = false
                        return@launch
                    }
                    answer = text
                    render(text)
                } catch (e: Exception) {
                    status = "Failed: ${e.message}"
                }
                busy = false
            }
        }

        if (status.isNotEmpty()) BText(status, 13.sp, FontWeight.Bold)

        val shown = preview
        if (shown != null) {
            SectionLabel("result")
            Image(
                bitmap = shown.asImageBitmap(),
                contentDescription = "Handwriting preview",
                modifier = Modifier.fillMaxWidth().border(3.dp, p.fg),
                contentScale = ContentScale.FillWidth
            )
            BrutalField(
                answer, { answer = it },
                label = "edit the text, then rebuild", minHeight = 120.dp
            )
            BrutalButton("REBUILD", filled = false, enabled = !busy) {
                scope.launch {
                    busy = true
                    try {
                        render(answer)
                    } catch (e: Exception) {
                        status = "Failed: ${e.message}"
                    }
                    busy = false
                }
            }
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
