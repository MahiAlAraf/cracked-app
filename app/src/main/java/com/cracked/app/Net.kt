package com.cracked.app

import android.util.Base64
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object Http {
    fun send(
        method: String,
        url: String,
        headers: Map<String, String>,
        body: String?,
        timeoutMs: Int = 30000
    ): Pair<Int, String> {
        val conn = URL(url).openConnection() as HttpURLConnection
        try {
            conn.requestMethod = method
            conn.connectTimeout = 15000
            conn.readTimeout = timeoutMs
            for ((k, v) in headers) conn.setRequestProperty(k, v)
            if (body != null) {
                conn.doOutput = true
                conn.outputStream.use { it.write(body.toByteArray(Charsets.UTF_8)) }
            }
            val code = conn.responseCode
            val stream = if (code >= 400) conn.errorStream else conn.inputStream
            val text = stream?.bufferedReader(Charsets.UTF_8)?.use { it.readText() } ?: ""
            return Pair(code, text)
        } finally {
            conn.disconnect()
        }
    }
}

object HttpBytes {
    /** Downloads a file (follows redirects). Returns null on any failure. */
    fun get(url: String, timeoutMs: Int = 20000): ByteArray? {
        val conn = URL(url).openConnection() as HttpURLConnection
        return try {
            conn.instanceFollowRedirects = true
            conn.connectTimeout = 15000
            conn.readTimeout = timeoutMs
            conn.setRequestProperty("User-Agent", "CrackedApp/1.0 (personal study app)")
            if (conn.responseCode in 200..299) conn.inputStream.use { it.readBytes() } else null
        } catch (e: Exception) {
            null
        } finally {
            conn.disconnect()
        }
    }
}

// ---------------------------------------------------------------------------
// Code runner (Judge0 compatible server) + local WebView languages
// ---------------------------------------------------------------------------

data class RunLang(
    val id: String,
    val label: String,
    val judgeId: Int,
    val web: Boolean,
    val template: String
)

data class RunResult(val status: String, val output: String, val time: String)

object Runner {
    val langs: List<RunLang> = listOf(
        RunLang("python", "Python", 71, false, """print("Hello, world!")"""),
        RunLang(
            "c", "C", 50, false,
            """
            #include <stdio.h>

            int main(void) {
                printf("Hello, world!\n");
                return 0;
            }
            """.trimIndent()
        ),
        RunLang(
            "cpp", "C++", 54, false,
            """
            #include <iostream>

            int main() {
                std::cout << "Hello, world!" << std::endl;
                return 0;
            }
            """.trimIndent()
        ),
        RunLang(
            "java", "Java", 62, false,
            """
            public class Main {
                public static void main(String[] args) {
                    System.out.println("Hello, world!");
                }
            }
            """.trimIndent()
        ),
        RunLang(
            "rust", "Rust", 73, false,
            """
            fn main() {
                println!("Hello, world!");
            }
            """.trimIndent()
        ),
        RunLang(
            "go", "Go", 60, false,
            """
            package main

            import "fmt"

            func main() {
                fmt.Println("Hello, world!")
            }
            """.trimIndent()
        ),
        RunLang("kotlin", "Kotlin", 78, false, """fun main() { println("Hello, world!") }"""),
        RunLang("ruby", "Ruby", 72, false, """puts "Hello, world!" """.trim()),
        RunLang("php", "PHP", 68, false, "<?php\necho \"Hello, world!\\n\";"),
        RunLang("javascript", "JavaScript", 0, true, """console.log("Hello, world!");"""),
        RunLang(
            "html", "HTML", 0, true,
            """
            <!DOCTYPE html>
            <html>
              <body>
                <h1>Hello, world!</h1>
                <p>Edit me and press RUN.</p>
              </body>
            </html>
            """.trimIndent()
        )
    )

    fun byId(id: String): RunLang = langs.first { it.id == id }

    /** Wraps JavaScript so console.log output appears on the page. */
    fun jsPage(code: String): String =
        "<!DOCTYPE html><html><head><meta name=\"viewport\" content=\"width=device-width, initial-scale=1\"></head>" +
            "<body style=\"background:#000;color:#fff;font-family:monospace;padding:12px\"><pre id=\"o\" style=\"white-space:pre-wrap\"></pre>" +
            "<script>var o=document.getElementById('o');" +
            "function fmt(x){try{return typeof x==='object'?JSON.stringify(x):String(x)}catch(e){return String(x)}}" +
            "console.log=function(){o.textContent+=Array.prototype.map.call(arguments,fmt).join(' ')+'\\n'};" +
            "console.error=console.log;" +
            "window.onerror=function(m){o.textContent+='Error: '+m+'\\n'};</script>" +
            "<script>\n" + code + "\n</script></body></html>"

    private fun b64(s: String): String = Base64.encodeToString(s.toByteArray(Charsets.UTF_8), Base64.NO_WRAP)

    private fun field(j: JSONObject, key: String): String {
        if (j.isNull(key)) return ""
        val s = j.optString(key, "")
        if (s.isBlank()) return ""
        return String(Base64.decode(s, Base64.DEFAULT), Charsets.UTF_8)
    }

    suspend fun execute(lang: RunLang, source: String, stdin: String): RunResult =
        withContext(Dispatchers.IO) {
            val base = AppState.judgeUrl.trim().trimEnd('/')
            val body = JSONObject()
                .put("source_code", b64(source))
                .put("language_id", lang.judgeId)
                .put("stdin", b64(stdin))
            val headers = mapOf("Content-Type" to "application/json")
            val (code, resp) = Http.send(
                "POST", "$base/submissions?base64_encoded=true&wait=false", headers, body.toString()
            )
            if (code !in 200..299) {
                return@withContext RunResult("ERROR", "Server replied $code:\n$resp", "")
            }
            val token = JSONObject(resp).getString("token")
            var result: JSONObject? = null
            for (i in 0 until 45) {
                delay(1000)
                val url = "$base/submissions/$token?base64_encoded=true&fields=stdout,stderr,compile_output,message,status,time"
                val (c2, r2) = Http.send("GET", url, emptyMap(), null)
                if (c2 !in 200..299) {
                    return@withContext RunResult("ERROR", "Server replied $c2:\n$r2", "")
                }
                val j = JSONObject(r2)
                if (j.getJSONObject("status").getInt("id") > 2) {
                    result = j
                    break
                }
            }
            if (result == null) {
                return@withContext RunResult("TIMEOUT", "The server took too long. Try again.", "")
            }
            val sb = StringBuilder()
            sb.append(field(result, "compile_output"))
            sb.append(field(result, "stdout"))
            val err = field(result, "stderr")
            if (err.isNotEmpty()) sb.append("\n").append(err)
            val msg = field(result, "message")
            if (msg.isNotEmpty()) sb.append("\n").append(msg)
            val status = result.getJSONObject("status").optString("description", "")
            val time = if (result.isNull("time")) "" else result.optString("time", "")
            RunResult(status, sb.toString().trimEnd(), time)
        }
}

// ---------------------------------------------------------------------------
// AI (Anthropic Messages API, called straight from the phone with your key)
// ---------------------------------------------------------------------------

class Attachment(val mime: String, val bytes: ByteArray)

object Ai {
    private const val ENDPOINT = "https://api.anthropic.com/v1/messages"

    private const val SOLVE_SYSTEM =
        "You are writing out the answers to a student's assignment so they can be copied by hand onto paper. " +
            "Solve every task or question you find. Write the way a student writes: plain text only, " +
            "no Markdown, no asterisks, no hash signs, no tables. Number the answers like the original (1., 2., ...). " +
            "Show the key working steps briefly. Keep lines fairly short. Write code plainly with space indentation. " +
            "Do not add any introduction or closing remarks."

    private suspend fun call(system: String, content: JSONArray, maxTokens: Int): String =
        withContext(Dispatchers.IO) {
            val body = JSONObject()
                .put("model", AppState.model)
                .put("max_tokens", maxTokens)
                .put("system", system)
                .put(
                    "messages",
                    JSONArray().put(JSONObject().put("role", "user").put("content", content))
                )
            val headers = mapOf(
                "x-api-key" to AppState.apiKey.trim(),
                "anthropic-version" to "2023-06-01",
                "content-type" to "application/json"
            )
            val (code, resp) = Http.send("POST", ENDPOINT, headers, body.toString(), 120000)
            if (code !in 200..299) {
                val msg = try {
                    JSONObject(resp).getJSONObject("error").getString("message")
                } catch (e: Exception) {
                    resp.take(200)
                }
                throw IllegalStateException("API $code: $msg")
            }
            val arr = JSONObject(resp).getJSONArray("content")
            val sb = StringBuilder()
            for (i in 0 until arr.length()) {
                val block = arr.getJSONObject(i)
                if (block.optString("type") == "text") sb.append(block.getString("text"))
            }
            sb.toString().trim()
        }

    suspend fun solve(task: String, attachment: Attachment?): String {
        val content = JSONArray()
        if (attachment != null) {
            val type = if (attachment.mime == "application/pdf") "document" else "image"
            val source = JSONObject()
                .put("type", "base64")
                .put("media_type", attachment.mime)
                .put("data", Base64.encodeToString(attachment.bytes, Base64.NO_WRAP))
            content.put(JSONObject().put("type", type).put("source", source))
        }
        val text = if (task.isBlank()) "Solve the task in the attached file." else task
        content.put(JSONObject().put("type", "text").put("text", text))
        return call(SOLVE_SYSTEM, content, 4096)
    }

    /** One line of praise for the certificate. Falls back to a fixed line if anything fails. */
    suspend fun citation(holder: String, course: String, score: Int): String {
        val fallback = "Awarded for dedication, steady practice and demonstrated command of $course."
        if (AppState.apiKey.isBlank()) return fallback
        return try {
            val prompt = "Write one elegant sentence (at most 28 words) congratulating $holder on completing " +
                "the $course course with a final exam score of $score percent. No quotation marks, no emoji."
            val content = JSONArray().put(JSONObject().put("type", "text").put("text", prompt))
            val out = call("You write short, dignified certificate citations.", content, 120)
            if (out.isBlank()) fallback else out.replace("\"", "")
        } catch (e: Exception) {
            fallback
        }
    }
}
