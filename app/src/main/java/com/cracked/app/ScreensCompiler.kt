package com.cracked.app

import android.webkit.WebView
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import kotlinx.coroutines.launch

@Composable
private fun Terminal(command: String, output: String, status: String, time: String) {
    val p = LocalPalette.current
    Column(
        Modifier
            .fillMaxWidth()
            .border(3.dp, p.fg)
            .background(Color.Black)
            .padding(12.dp)
    ) {
        BText("$ $command", 12.sp, FontWeight.Bold, color = Color(0xFF9A9A9A))
        Spacer(Modifier.height(6.dp))
        BText(if (output.isEmpty()) "(no output)" else output, 13.sp, FontWeight.Normal, color = Color.White)
        Spacer(Modifier.height(8.dp))
        val tail = if (time.isNotEmpty()) "$status  |  ${time}s" else status
        BText("-- $tail", 11.sp, FontWeight.Bold, color = Color(0xFF9A9A9A))
    }
}

@Composable
fun CompilerScreen(back: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val p = LocalPalette.current

    var langId by remember { mutableStateOf("python") }
    val codes = remember { mutableStateMapOf<String, String>() }
    var stdin by remember { mutableStateOf("") }
    var running by remember { mutableStateOf(false) }
    var output by remember { mutableStateOf<RunResult?>(null) }
    var webHtml by remember { mutableStateOf("") }
    var webRun by remember { mutableIntStateOf(0) }

    val lang = Runner.byId(langId)
    val code = codes[langId] ?: lang.template

    ScreenFrame("COMPILER", back) {
        Row(
            Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Runner.langs.forEach { l ->
                Chip(l.label, l.id == langId) {
                    langId = l.id
                    output = null
                    webHtml = ""
                }
            }
        }
        BrutalField(
            code, { codes[langId] = it },
            label = "code | ${lang.label}", minHeight = 220.dp
        )
        if (!lang.web) {
            BrutalField(stdin, { stdin = it }, label = "input (stdin, optional)", minHeight = 56.dp)
        }
        BrutalButton(if (running) "RUNNING..." else "RUN", enabled = !running) {
            if (lang.web) {
                webHtml = if (lang.id == "html") code else Runner.jsPage(code)
                webRun += 1
            } else {
                running = true
                output = null
                scope.launch {
                    output = try {
                        Runner.execute(lang, code, stdin)
                    } catch (e: Exception) {
                        RunResult("ERROR", "Could not reach the compiler server.\n${e.message}", "")
                    }
                    running = false
                }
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
            val r = output
            if (r != null) {
                val cmd = when (lang.id) {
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
                Terminal(cmd, r.output, r.status, r.time)
            }
        }
    }
}
