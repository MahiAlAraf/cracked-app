package com.cracked.app

import android.webkit.WebView
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import kotlinx.coroutines.launch

private val TERM_DIM = Color(0xFF9A9A9A)

private fun commandFor(langId: String): String = when (langId) {
    "python" -> "python main.py"
    "c" -> "gcc main.c && ./a.out"
    "cpp" -> "g++ main.cpp && ./a.out"
    "java" -> "javac Main.java && java Main"
    "rust" -> "rustc main.rs && ./main"
    "go" -> "go run main.go"
    "kotlin" -> "kotlinc main.kt && kotlin MainKt"
    "ruby" -> "ruby main.rb"
    else -> "php main.php"
}

/** True when the program stopped because it tried to read input that was not typed yet. */
private fun wantsInput(text: String): Boolean =
    text.contains("EOFError") ||
        text.contains("NoSuchElementException") ||
        text.contains("InputMismatchException") ||
        text.contains("end of file", ignoreCase = true)

/** Removes the error trace that appears only because the input has not been typed yet. */
private fun withoutEofTrace(text: String): String {
    val markers = listOf("Traceback (most recent call last)", "Exception in thread", "thread 'main' panicked")
    var cut = text.length
    for (m in markers) {
        val at = text.indexOf(m)
        if (at in 0 until cut) cut = at
    }
    return text.substring(0, cut).trimEnd()
}

/**
 * A black terminal window. Output appears at the top and the program's input is typed
 * on the last line of this same window, like a real terminal.
 */
@Composable
private fun TerminalWindow(
    command: String,
    result: RunResult?,
    running: Boolean,
    sent: List<String>,
    input: String,
    onInput: (String) -> Unit,
    onSend: () -> Unit
) {
    val p = LocalPalette.current
    val waiting = result != null && wantsInput(result.output)
    val shown = when {
        result == null -> ""
        waiting -> withoutEofTrace(result.output)
        else -> result.output
    }
    Column(
        Modifier
            .fillMaxWidth()
            .border(3.dp, p.fg)
            .background(Color.Black)
            .padding(12.dp)
    ) {
        BText("$ $command", 12.sp, FontWeight.Bold, color = TERM_DIM)
        Spacer(Modifier.height(6.dp))
        if (running) {
            BText("running...", 13.sp, FontWeight.Normal, color = TERM_DIM)
        } else if (result != null) {
            if (shown.isNotEmpty()) BText(shown, 13.sp, FontWeight.Normal, color = Color.White)
            if (sent.isNotEmpty()) {
                Spacer(Modifier.height(4.dp))
                sent.forEach { BText("< $it", 13.sp, FontWeight.Normal, color = TERM_DIM) }
            }
            Spacer(Modifier.height(6.dp))
            val tail = if (waiting) {
                "waiting for input"
            } else {
                val t = if (result.time.isNotEmpty()) "  |  ${result.time}s" else ""
                "process exited: ${result.status}$t"
            }
            BText("-- $tail", 11.sp, FontWeight.Bold, color = TERM_DIM)
        } else {
            BText("Press RUN to start.", 13.sp, FontWeight.Normal, color = TERM_DIM)
        }
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            BText("> ", 15.sp, FontWeight.Black, color = Color.White)
            BasicTextField(
                value = input,
                onValueChange = onInput,
                singleLine = true,
                enabled = !running,
                textStyle = TextStyle(color = Color.White, fontSize = 14.sp, fontFamily = FontFamily.Monospace),
                cursorBrush = SolidColor(Color.White),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = { onSend() }),
                modifier = Modifier.weight(1f),
                decorationBox = { inner ->
                    Box {
                        if (input.isEmpty()) BText("type input here", 14.sp, FontWeight.Normal, color = TERM_DIM)
                        inner()
                    }
                }
            )
            Spacer(Modifier.width(8.dp))
            Box(
                Modifier
                    .border(2.dp, Color.White)
                    .clickable(enabled = !running) { onSend() }
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) { BText("SEND", 12.sp, FontWeight.Black, color = Color.White) }
        }
    }
}

@Composable
fun CompilerScreen(back: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val p = LocalPalette.current

    var langId by remember { mutableStateOf("python") }
    val codes = remember { mutableStateMapOf<String, String>() }
    val sent = remember { mutableStateListOf<String>() }
    var input by remember { mutableStateOf("") }
    var running by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf<RunResult?>(null) }
    var webHtml by remember { mutableStateOf("") }
    var webRun by remember { mutableIntStateOf(0) }

    val lang = Runner.byId(langId)
    val code = codes[langId] ?: lang.template

    fun execute() {
        running = true
        val stdin = if (sent.isEmpty()) "" else sent.joinToString("\n") + "\n"
        val currentLang = lang
        val source = code
        scope.launch {
            result = try {
                Runner.execute(currentLang, source, stdin)
            } catch (e: Exception) {
                RunResult("ERROR", "Could not reach the compiler server.\n${e.message}", "")
            }
            running = false
        }
    }

    ScreenFrame("COMPILER", back) {
        Row(
            Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Runner.langs.forEach { l ->
                Chip(l.label, l.id == langId) {
                    langId = l.id
                    result = null
                    sent.clear()
                    input = ""
                    webHtml = ""
                }
            }
        }
        BrutalField(
            code, { codes[langId] = it },
            label = "code | ${lang.label}", minHeight = 220.dp
        )
        BrutalButton(if (running) "RUNNING..." else "RUN", enabled = !running) {
            if (lang.web) {
                webHtml = if (lang.id == "html") code else Runner.jsPage(code)
                webRun += 1
            } else {
                sent.clear()
                input = ""
                result = null
                execute()
            }
        }
        if (lang.web) {
            if (webHtml.isNotEmpty()) {
                SectionLabel("preview")
                val html = webHtml
                val run = webRun
                AndroidView(
                    factory = { c ->
                        WebView(c).apply {
                            settings.javaScriptEnabled = true
                            settings.domStorageEnabled = true
                            setBackgroundColor(android.graphics.Color.WHITE)
                        }
                    },
                    update = { view ->
                        if (view.tag != run) {
                            view.tag = run
                            view.loadDataWithBaseURL("https://localhost/", html, "text/html", "utf-8", null)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(340.dp)
                        .border(3.dp, p.fg)
                )
                BrutalButton("OPEN IN EXTERNAL BROWSER", filled = false) {
                    try {
                        Files.openExternal(ctx, OutFile("cracked_preview.html", "text/html", html.toByteArray()))
                    } catch (e: Exception) {
                        // No app can open HTML files on this phone.
                    }
                }
            }
        } else {
            TerminalWindow(
                command = commandFor(lang.id),
                result = result,
                running = running,
                sent = sent,
                input = input,
                onInput = { input = it },
                onSend = {
                    if (!running && result != null) {
                        sent.add(input)
                        input = ""
                        execute()
                    }
                }
            )
            BText(
                "When your program asks for input, type a line in the terminal and press SEND. " +
                    "The program is re-run with everything you have typed so far.",
                11.sp, FontWeight.Normal, color = p.dim
            )
        }
    }
}
