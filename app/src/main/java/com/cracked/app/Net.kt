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

    /** Printed (invisibly) by the helper below when a C/C++ program runs out of typed input. */
    const val WAIT_MARK = "\u0001CRK_WAIT\u0001"

    private val C_HELPER = """
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdarg.h>
static int crk_wait(void) { fflush(stdout); fputs("\001CRK_WAIT\001", stdout); fflush(stdout); exit(0); return 0; }
static int crk_scanf(const char *f, ...) { va_list a; va_start(a, f); int r = vscanf(f, a); va_end(a); if (r == EOF) crk_wait(); return r; }
static int crk_getchar(void) { int c = getchar(); if (c == EOF) crk_wait(); return c; }
static char *crk_fgets(char *s, int n, FILE *f) { char *r = fgets(s, n, f); if (r == NULL && f == stdin) crk_wait(); return r; }
static int crk_system(const char *c) { if (c && (!strcmp(c, "clear") || !strcmp(c, "cls"))) return 0; return system(c); }
#define scanf crk_scanf
#define getchar crk_getchar
#define fgets crk_fgets
#define system crk_system
#line 1
""".trimStart()

    private val CPP_HELPER = """
#include <cstdio>
#include <cstdlib>
#include <cstring>
#include <cstdarg>
#include <iostream>
#include <exception>
static int crk_wait() { fflush(stdout); std::cout << "\001CRK_WAIT\001" << std::flush; std::exit(0); return 0; }
static int crk_scanf(const char *f, ...) { va_list a; va_start(a, f); int r = vscanf(f, a); va_end(a); if (r == EOF) crk_wait(); return r; }
static int crk_getchar(void) { int c = getchar(); if (c == EOF) crk_wait(); return c; }
static char *crk_fgets(char *s, int n, FILE *f) { char *r = fgets(s, n, f); if (r == NULL && f == stdin) crk_wait(); return r; }
static int crk_system(const char *c) { if (c && (!strcmp(c, "clear") || !strcmp(c, "cls"))) return 0; return system(c); }
static void crk_terminate() {
    std::exception_ptr e = std::current_exception();
    if (e) { try { std::rethrow_exception(e); } catch (const std::ios_base::failure &) { crk_wait(); } catch (...) {} }
    std::abort();
}
static int crk_setup = (std::cin.exceptions(std::ios::eofbit), std::set_terminate(crk_terminate), 0);
#define scanf crk_scanf
#define getchar crk_getchar
#define fgets crk_fgets
#define system crk_system
#line 1
""".trimStart()

    /**
     * C and C++ programs do not crash when input runs out: scanf just returns EOF and the program
     * carries on. A small helper is placed in front of the program (the editor never shows it) so the
     * terminal knows exactly when the program is waiting for you to type. It also makes
     * system("clear") do nothing, which otherwise prints a "TERM not set" error.
     */
    private fun prepare(lang: RunLang, source: String): String = when (lang.id) {
        "c" -> C_HELPER + source
        "cpp" -> CPP_HELPER + source
        else -> source
    }

    suspend fun execute(lang: RunLang, rawSource: String, stdin: String): RunResult =
        withContext(Dispatchers.IO) {
            val source = prepare(lang, rawSource)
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
// AI (Anthropic, OpenAI, Gemini or any OpenAI-compatible server, called straight
// from the phone with your own key)
// ---------------------------------------------------------------------------

class Attachment(val mime: String, val bytes: ByteArray)

object Ai {
    private const val SOLVE_SYSTEM =
        "You are writing out the answers to a student's assignment so they can be copied by hand onto paper. " +
            "Solve every task or question you find. Write the way a student writes: plain text only, " +
            "no Markdown, no asterisks, no hash signs, no tables. Number the answers like the original (1., 2., ...). " +
            "Show the key working steps briefly. Keep lines fairly short. Write code plainly with space indentation. " +
            "Do not add any introduction or closing remarks. " +
            "Answer in the same language as the task: if the task is in Bangla, write the answers in Bangla script."

    private fun errorText(resp: String): String {
        return try {
            val err = JSONObject(resp).get("error")
            if (err is JSONObject) err.optString("message", resp.take(200)) else err.toString()
        } catch (e: Exception) {
            resp.take(200)
        }
    }

    private fun b64(a: Attachment): String = Base64.encodeToString(a.bytes, Base64.NO_WRAP)

    private fun anthropic(key: String, model: String, system: String, text: String, att: Attachment?, maxTokens: Int): String {
        val content = JSONArray()
        if (att != null) {
            val type = if (att.mime == "application/pdf") "document" else "image"
            val source = JSONObject().put("type", "base64").put("media_type", att.mime).put("data", b64(att))
            content.put(JSONObject().put("type", type).put("source", source))
        }
        content.put(JSONObject().put("type", "text").put("text", text))
        val body = JSONObject()
            .put("model", model)
            .put("max_tokens", maxTokens)
            .put("system", system)
            .put("messages", JSONArray().put(JSONObject().put("role", "user").put("content", content)))
        val headers = mapOf(
            "x-api-key" to key,
            "anthropic-version" to "2023-06-01",
            "content-type" to "application/json"
        )
        val (code, resp) = Http.send("POST", "https://api.anthropic.com/v1/messages", headers, body.toString(), 120000)
        if (code !in 200..299) throw IllegalStateException("Anthropic $code: ${errorText(resp)}")
        val arr = JSONObject(resp).getJSONArray("content")
        val sb = StringBuilder()
        for (i in 0 until arr.length()) {
            val block = arr.getJSONObject(i)
            if (block.optString("type") == "text") sb.append(block.getString("text"))
        }
        return sb.toString()
    }

    /** OpenAI and every server that speaks the same chat/completions format. */
    private fun openAiStyle(
        base: String, key: String, model: String, system: String, text: String,
        att: Attachment?, maxTokens: Int, official: Boolean
    ): String {
        val parts = JSONArray()
        parts.put(JSONObject().put("type", "text").put("text", text))
        if (att != null) {
            val uri = "data:${att.mime};base64,${b64(att)}"
            if (att.mime == "application/pdf") {
                val file = JSONObject().put("filename", "task.pdf").put("file_data", uri)
                parts.put(JSONObject().put("type", "file").put("file", file))
            } else {
                parts.put(JSONObject().put("type", "image_url").put("image_url", JSONObject().put("url", uri)))
            }
        }
        val messages = JSONArray()
            .put(JSONObject().put("role", "system").put("content", system))
            .put(JSONObject().put("role", "user").put("content", parts))
        val body = JSONObject().put("model", model).put("messages", messages)
        // The official API wants max_completion_tokens; other servers still use max_tokens.
        body.put(if (official) "max_completion_tokens" else "max_tokens", maxTokens)
        val headers = mapOf("Authorization" to "Bearer $key", "Content-Type" to "application/json")
        val (code, resp) = Http.send("POST", base.trimEnd('/') + "/chat/completions", headers, body.toString(), 120000)
        if (code !in 200..299) throw IllegalStateException("API $code: ${errorText(resp)}")
        val choices = JSONObject(resp).getJSONArray("choices")
        return choices.getJSONObject(0).getJSONObject("message").optString("content", "")
    }

    const val GEMINI_DEFAULT = "gemini-3.5-flash-lite"

    /** Model ids that Google has retired; a saved one of these is replaced automatically. */
    val GEMINI_RETIRED = setOf(
        "gemini-2.5-flash", "gemini-2.0-flash", "gemini-2.0-flash-lite", "gemini-1.5-flash",
        "gemini-1.5-pro", "gemini-1.0-pro", "gemini-pro"
    )

    private fun geminiBody(system: String, text: String, att: Attachment?, maxTokens: Int): String {
        val parts = JSONArray()
        parts.put(JSONObject().put("text", text))
        if (att != null) {
            val data = JSONObject().put("mimeType", att.mime).put("data", b64(att))
            parts.put(JSONObject().put("inlineData", data))
        }
        return JSONObject()
            .put("systemInstruction", JSONObject().put("parts", JSONArray().put(JSONObject().put("text", system))))
            .put("contents", JSONArray().put(JSONObject().put("role", "user").put("parts", parts)))
            .put("generationConfig", JSONObject().put("maxOutputTokens", maxTokens))
            .toString()
    }

    private fun geminiParse(resp: String): String {
        val candidates = JSONObject(resp).optJSONArray("candidates")
        if (candidates == null || candidates.length() == 0) {
            throw IllegalStateException("Gemini returned no answer (it may have been blocked).")
        }
        val outParts = candidates.getJSONObject(0).optJSONObject("content")?.optJSONArray("parts")
            ?: return ""
        val sb = StringBuilder()
        for (i in 0 until outParts.length()) sb.append(outParts.getJSONObject(i).optString("text", ""))
        return sb.toString()
    }

    /** The text-capable Gemini models this key can use, newest and cheapest first. Blocking call. */
    fun geminiModels(key: String): List<String> {
        val headers = mapOf("x-goog-api-key" to key)
        val (code, resp) = Http.send(
            "GET", "https://generativelanguage.googleapis.com/v1beta/models?pageSize=200", headers, null, 20000
        )
        if (code !in 200..299) throw IllegalStateException("Gemini $code: ${errorText(resp)}")
        val arr = JSONObject(resp).optJSONArray("models") ?: return emptyList()
        val out = ArrayList<String>()
        for (i in 0 until arr.length()) {
            val m = arr.optJSONObject(i) ?: continue
            val id = m.optString("name", "").removePrefix("models/")
            if (!id.startsWith("gemini")) continue
            val low = id.lowercase()
            if (listOf("embedding", "tts", "image", "live", "audio", "robotics", "vision", "aqa", "native")
                    .any { low.contains(it) }) continue
            val methods = m.optJSONArray("supportedGenerationMethods")
            var ok = methods == null
            if (methods != null) for (j in 0 until methods.length()) {
                if (methods.optString(j) == "generateContent") ok = true
            }
            if (ok) out.add(id)
        }
        fun rank(id: String): Int = when {
            id == GEMINI_DEFAULT -> 0
            id.contains("flash-lite") -> 1
            id.contains("flash") -> 2
            id.contains("pro") -> 3
            else -> 4
        }
        // Prefer stable ids over previews/experiments inside the same rank.
        return out.distinct().sortedWith(
            compareBy<String>({ rank(it) }, { it.contains("preview") || it.contains("exp") }, { it })
        )
    }

    private fun geminiOnce(key: String, model: String, body: String): Pair<Int, String> {
        val headers = mapOf("x-goog-api-key" to key, "Content-Type" to "application/json")
        val url = "https://generativelanguage.googleapis.com/v1beta/models/${model.trim()}:generateContent"
        return Http.send("POST", url, headers, body, 120000)
    }

    private fun geminiMissing(code: Int, resp: String): Boolean {
        if (code == 404) return true
        val low = resp.lowercase()
        return code == 400 && (low.contains("not found") || low.contains("no longer available") ||
            low.contains("not supported for generatecontent"))
    }

    private fun gemini(key: String, model: String, system: String, text: String, att: Attachment?, maxTokens: Int): String {
        val body = geminiBody(system, text, att, maxTokens)
        var chosen = model.trim().ifEmpty { GEMINI_DEFAULT }
        if (chosen in GEMINI_RETIRED) chosen = GEMINI_DEFAULT
        var (code, resp) = geminiOnce(key, chosen, body)
        if (code in 200..299) {
            if (chosen != model.trim()) rememberGemini(chosen)
            return geminiParse(resp)
        }
        if (!geminiMissing(code, resp)) throw IllegalStateException("Gemini $code: ${errorText(resp)}")
        // The chosen model is gone: ask Google which ones this key can use and try a few.
        val first = "Gemini $code: ${errorText(resp)}"
        val tried = mutableSetOf(chosen)
        val pool = ArrayList<String>()
        if (GEMINI_DEFAULT !in tried) pool.add(GEMINI_DEFAULT)
        try { pool.addAll(geminiModels(key)) } catch (e: Exception) { /* fall through with the default only */ }
        var attempts = 0
        for (m in pool) {
            if (!tried.add(m) || attempts >= 4) continue
            attempts++
            val r = geminiOnce(key, m, body)
            if (r.first in 200..299) {
                rememberGemini(m)
                return geminiParse(r.second)
            }
            if (!geminiMissing(r.first, r.second)) {
                throw IllegalStateException("Gemini ${r.first}: ${errorText(r.second)}")
            }
        }
        throw IllegalStateException("$first. No other Gemini model worked either; pick one in AI Service.")
    }

    private fun rememberGemini(id: String) {
        try {
            AppState.aiModels["gemini"] = id
            AppState.saveSettings()
        } catch (e: Exception) { /* best effort */ }
    }

    private suspend fun call(system: String, text: String, att: Attachment?, maxTokens: Int): String =
        withContext(Dispatchers.IO) {
            val provider = AiProviders.byId(AppState.aiProvider)
            val key = (AppState.aiKeys[provider.id] ?: "").trim()
            if (key.isEmpty()) throw IllegalStateException("No API key for ${provider.label}. Add it in AI Service.")
            val model = (AppState.aiModels[provider.id] ?: "").trim().ifEmpty { provider.defaultModel }
            val out = when (provider.id) {
                "anthropic" -> anthropic(key, model, system, text, att, maxTokens)
                "gemini" -> gemini(key, model, system, text, att, maxTokens)
                "openai" -> openAiStyle("https://api.openai.com/v1", key, model, system, text, att, maxTokens, true)
                else -> {
                    val base = AppState.aiBaseUrl.trim()
                    if (base.isEmpty()) throw IllegalStateException("Enter the server address in AI Service.")
                    openAiStyle(base, key, model, system, text, att, maxTokens, false)
                }
            }
            out.trim()
        }

    suspend fun solve(task: String, attachment: Attachment?): String {
        val text = if (task.isBlank()) "Solve the task in the attached file." else task
        return call(SOLVE_SYSTEM, text, attachment, 4096)
    }

    /** Used by the Test button. Returns the reply text, or throws with the provider's error. */
    suspend fun test(): String = call("You are a connection test. Reply with the single word OK.", "ping", null, 32)

    /** One line of praise for the certificate. Falls back to a fixed line if anything fails. */
    suspend fun citation(holder: String, course: String, score: Int): String {
        val fallback = "Awarded for dedication, steady practice and demonstrated command of $course."
        if (!AppState.aiReady) return fallback
        return try {
            val prompt = "Write one elegant sentence (at most 28 words) congratulating $holder on completing " +
                "the $course course with a final exam score of $score percent. Write in English. No quotation marks, no emoji."
            val out = call("You write short, dignified certificate citations.", prompt, null, 120)
            if (out.isBlank()) fallback else out.replace("\"", "")
        } catch (e: Exception) {
            fallback
        }
    }
}
