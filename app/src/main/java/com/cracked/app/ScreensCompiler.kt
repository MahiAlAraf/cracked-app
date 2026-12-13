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
    text.contains(Runner.WAIT_MARK) ||
        text.contains("EOFError") ||
        text.contains("NoSuchElementException") ||
        text.contains("InputMismatchException") ||
        text.contains("end of file", ignoreCase = true)

/**
 * Removes the error trace that appears only because the input has not been typed yet.
 * The server adds one newline before stderr; only that one is dropped so a prompt such as
 * "Enter name: " keeps its trailing space.
 */
private fun withoutEofTrace(text: String): String {
    val waitAt = text.indexOf(Runner.WAIT_MARK)
    if (waitAt >= 0) return text.substring(0, waitAt)
    val markers = listOf("Traceback (most recent call last)", "Exception in thread", "thread 'main' panicked")
    var cut = -1
    for (m in markers) {
        val at = text.indexOf(m)
        if (at >= 0 && (cut < 0 || at < cut)) cut = at
    }
    if (cut < 0) return text
    var out = text.substring(0, cut)
    if (out.endsWith("\n")) out = out.dropLast(1)
    return out
}

/**
 * Builds the text the terminal shows: the program's output with each line the user typed
 * placed right after the prompt that asked for it, like a real terminal.
 * outs[k] is what the program had printed when it stopped to ask for input number k+1.
 */
private fun transcript(outs: List<String>, sent: List<String>, last: String): String {
    val sb = StringBuilder()
    var prev = ""
    for (k in sent.indices) {
        val seg = outs.getOrNull(k) ?: break
        sb.append(if (seg.startsWith(prev)) seg.substring(prev.length) else seg)
        sb.append(sent[k]).append("\n")
        prev = seg
    }
    sb.append(if (last.startsWith(prev)) last.substring(prev.length) else last)
    return sb.toString()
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
    outs: List<String>,
    sent: List<String>,
    input: String,
    onInput: (String) -> Unit,
    onSend: () -> Unit
) {
    val p = LocalPalette.current
    val waiting = result != null && wantsInput(result.output)
    val last = when {
        result == null -> ""
        waiting -> withoutEofTrace(result.output)
        else -> result.output
    }
    val text = if (result == null) "" else transcript(outs, sent, last)
    // The last line of the text is the prompt. The user types right after it.
    val cut = text.lastIndexOf('\n')
    val before = if (cut >= 0) text.substring(0, cut) else ""
    val prompt = if (cut >= 0) text.substring(cut + 1) else text

    CompositionLocalProvider(LocalMono provides true) {
    Column(
        Modifier
            .fillMaxWidth()
            .background(Color.Black, BrutalShape)
            .border(3.dp, p.fg, BrutalShape)
            .padding(12.dp)
    ) {
        BText("$ $command", 12.sp, FontWeight.Bold, color = TERM_DIM)
        Spacer(Modifier.height(6.dp))
        if (running) {
            BText("running...", 13.sp, FontWeight.Normal, color = TERM_DIM)
        } else if (result == null) {
            BText("Press RUN to start.", 13.sp, FontWeight.Normal, color = TERM_DIM)
        } else {
            if (before.isNotEmpty()) BText(before, 14.sp, FontWeight.Normal, color = Color.White)
            if (waiting) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (prompt.isNotEmpty()) BText(prompt, 14.sp, FontWeight.Normal, color = Color.White)
                    BasicTextField(
                        value = input,
                        onValueChange = onInput,
                        singleLine = true,
                        textStyle = TextStyle(color = Color(0xFF7CFFB2), fontSize = 14.sp, fontFamily = FontFamily.Monospace),
                        cursorBrush = SolidColor(Color.White),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                        keyboardActions = KeyboardActions(onSend = { onSend() }),
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(Modifier.width(8.dp))
                    Box(
                        Modifier
                            .border(2.dp, Color.White)
                            .clickable { onSend() }
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) { BText("ENTER", 12.sp, FontWeight.Black, color = Color.White) }
                }
            } else if (prompt.isNotEmpty()) {
                BText(prompt, 14.sp, FontWeight.Normal, color = Color.White)
            }
            Spacer(Modifier.height(6.dp))
            val tail = if (waiting) {
                "waiting for input"
            } else {
                val t = if (result.time.isNotEmpty()) "  |  ${result.time}s" else ""
                "process exited: ${result.status}$t"
            }
            BText("-- $tail", 11.sp, FontWeight.Bold, color = TERM_DIM)
        }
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
    val outs = remember { mutableStateListOf<String>() }
    var input by remember { mutableStateOf("") }
    var running by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf<RunResult?>(null) }
    var webHtml by remember { mutableStateOf("") }
    var webRun by remember { mutableIntStateOf(0) }
    var liveMode by remember { mutableStateOf(false) }
    var liveText by remember { mutableStateOf("") }
    var liveRunning by remember { mutableStateOf(false) }
    var liveExit by remember { mutableIntStateOf(0) }
    var live by remember { mutableStateOf<LiveSession?>(null) }
    val runCounter = remember { java.util.concurrent.atomic.AtomicInteger(0) }
    DisposableEffect(Unit) { onDispose { runCounter.incrementAndGet(); live?.stop() } }

    val liveBuf = remember { StringBuilder() }
    // Every run has a number. Output from a run that was stopped or replaced is ignored,
    // so it can never mix into the next run's terminal or mark the new run as finished.

    fun cancelLive() {
        runCounter.incrementAndGet()
        live?.stop()
        live = null
        liveRunning = false
    }

    fun startLive(src: String): Boolean {
        val buf = liveBuf
        synchronized(buf) { buf.setLength(0) }
        val myRun = runCounter.incrementAndGet()
        val s = Offline.run(
            ctx, langId, src,
            onOut = { t ->
                if (runCounter.get() == myRun) {
                    synchronized(buf) {
                        buf.append(t)
                        if (buf.length > 30000) buf.delete(0, buf.length - 20000)
                        liveText = buf.toString()
                    }
                }
            },
            onDone = { c ->
                if (runCounter.get() == myRun) {
                    liveExit = c
                    liveRunning = false
                }
            }
        ) ?: return false
        live = s
        liveText = ""
        liveExit = 0
        liveRunning = true
        liveMode = true
        return true
    }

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
            val r = result
            if (r != null && wantsInput(r.output)) {
                while (outs.size > sent.size) outs.removeAt(outs.size - 1)
                outs.add(withoutEofTrace(r.output))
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
                    cancelLive()
                    liveMode = false
                    langId = l.id
                    result = null
                    sent.clear()
                    outs.clear()
                    input = ""
                    webHtml = ""
                }
            }
        }
        BrutalField(
            code, { codes[langId] = it },
            label = "code | ${lang.label}", minHeight = 220.dp, mono = true
        )
        if (!lang.web) {
            SettingTitle("Advanced compiling")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Chip("Off: on phone", !AppState.advancedCompile) {
                    AppState.advancedCompile = false
                    AppState.saveSettings()
                }
                Chip("On: online", AppState.advancedCompile) {
                    AppState.advancedCompile = true
                    AppState.saveSettings()
                }
            }
            val mode = when {
                AppState.advancedCompile -> "Advanced compiling is ON: runs online."
                Offline.supports(lang.id, ctx) -> "Runs offline on your phone."
                else -> "No offline engine for this language yet, so it runs online."
            }
            BText(mode, 12.sp, FontWeight.Bold, color = LocalPalette.current.dim)
        }
        BrutalButton(if (running) "RUNNING..." else "RUN", enabled = !running) {
            if (lang.web) {
                webHtml = if (lang.id == "html") code else Runner.jsPage(code)
                webRun += 1
            } else {
                cancelLive()
                sent.clear()
                outs.clear()
                input = ""
                result = null
                liveMode = false
                if (!(Offline.supports(lang.id, ctx) && !AppState.advancedCompile && startLive(code))) execute()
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
        } else if (liveMode) {
            LiveTerminal(
                command = commandFor(lang.id),
                text = liveText,
                running = liveRunning,
                exitCode = liveExit,
                input = input,
                onInput = { input = it },
                onSend = {
                    if (liveRunning) {
                        val line = input
                        input = ""
                        synchronized(liveBuf) {
                            liveBuf.append(line).append("\n")
                            liveText = liveBuf.toString()
                        }
                        live?.send(line)
                    }
                },
                onStop = { live?.stop() }
            )
            BText(
                "Runs on your phone. No internet needed. Type input after the prompt and press Enter.",
                11.sp, FontWeight.Normal, color = p.dim
            )
        } else {
            TerminalWindow(
                command = commandFor(lang.id),
                result = result,
                running = running,
                outs = outs,
                sent = sent,
                input = input,
                onInput = { input = it },
                onSend = {
                    if (!running && result != null && wantsInput(result?.output ?: "")) {
                        sent.add(input)
                        input = ""
                        execute()
                    }
                }
            )
            BText(
                "When your program asks for input, type right after the prompt and press Enter. " +
                    "The program is re-run with everything you have typed so far.",
                11.sp, FontWeight.Normal, color = p.dim
            )
        }
    }
}
