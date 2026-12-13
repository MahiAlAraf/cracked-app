package com.cracked.app

import android.content.Context
import com.chaquo.python.Python
import com.chaquo.python.android.AndroidPlatform
import java.util.concurrent.LinkedBlockingQueue

/** A running program whose output streams out and whose input can be typed while it runs. */
abstract class LiveSession {
    @Volatile var finished = false
    @Volatile var exitCode = 0
    abstract fun send(line: String)
    abstract fun stop()
}

/** The Python side calls write() and readLine() on this object. */
class PyIo(private val onOut: (String) -> Unit) {
    val queue = LinkedBlockingQueue<String>()
    @Volatile var closed = false

    fun write(s: String) { onOut(s) }

    fun readLine(): String? {
        while (true) {
            val v = queue.take()
            if (v == EOF) return null
            return v
        }
    }

    companion object { const val EOF = "\u0000EOF" }
}

object Offline {
    private var pyReady = false
    var pyError: String? = null

    fun pythonAvailable(ctx: Context): Boolean {
        if (pyReady) return true
        return try {
            if (!Python.isStarted()) Python.start(AndroidPlatform(ctx.applicationContext))
            pyReady = true
            true
        } catch (t: Throwable) {
            pyError = t.toString(); false
        }
    }

    /** Runs Python code offline. onOut gets text as it is printed. onDone gets the exit code. */
    fun runPython(ctx: Context, code: String, onOut: (String) -> Unit, onDone: (Int) -> Unit): LiveSession? {
        if (!pythonAvailable(ctx)) return null
        val io = PyIo(onOut)
        val session = object : LiveSession() {
            @Volatile var tid: Long = 0
            override fun send(line: String) { io.queue.put(line) }
            override fun stop() {
                io.queue.put(PyIo.EOF)
                try { Python.getInstance().getModule("runner").callAttr("stop", tid) } catch (_: Throwable) {}
            }
        }
        Thread {
            var code0 = 1
            try {
                val mod = Python.getInstance().getModule("runner")
                session.tid = mod.callAttr("thread_id").toLong()
                code0 = mod.callAttr("run", code, io).toInt()
            } catch (t: Throwable) {
                onOut("\n" + (t.message ?: t.toString()) + "\n")
            }
            session.exitCode = code0
            session.finished = true
            onDone(code0)
        }.start()
        return session
    }
}

/** Bridge to the native C runner (TinyCC), see cpp/crun.c. */
object CNative {
    private var loaded = false
    var error: String? = null

    fun load(): Boolean {
        if (loaded) return true
        return try {
            System.loadLibrary("crun")
            loaded = true
            true
        } catch (t: Throwable) {
            error = t.toString(); false
        }
    }

    external fun start(source: String, libDir: String): LongArray?
    external fun waitFor(pid: Int): Int
    external fun kill9(pid: Int)
}

/** Copies the small C header files bundled in the app to a folder the compiler can read. */
private fun prepareCHeaders(ctx: Context): String? {
    return try {
        val dir = java.io.File(ctx.filesDir, "tcc")
        val marker = java.io.File(dir, "ready-v1")
        if (!marker.exists()) {
            val inc = java.io.File(dir, "include")
            inc.mkdirs()
            for (name in ctx.assets.list("tcc/include") ?: emptyArray()) {
                ctx.assets.open("tcc/include/" + name).use { input ->
                    java.io.File(inc, name).outputStream().use { output -> input.copyTo(output) }
                }
            }
            marker.writeText("ok")
        }
        dir.absolutePath
    } catch (t: Throwable) {
        null
    }
}

fun Offline.runC(ctx: Context, code: String, onOut: (String) -> Unit, onDone: (Int) -> Unit): LiveSession? {
    if (!CNative.load()) return null
    val libDir = prepareCHeaders(ctx) ?: return null
    val handles = try { CNative.start(code, libDir) } catch (t: Throwable) { null } ?: return null
    val pid = handles[0].toInt()
    // Keep the descriptor objects alive: if they were garbage collected they would close the pipes mid-run.
    val inPfd = android.os.ParcelFileDescriptor.adoptFd(handles[1].toInt())
    val outPfd = android.os.ParcelFileDescriptor.adoptFd(handles[2].toInt())
    val stdinStream = java.io.FileOutputStream(inPfd.fileDescriptor)
    val outStream = java.io.FileInputStream(outPfd.fileDescriptor)
    val session = object : LiveSession() {
        override fun send(line: String) {
            try { stdinStream.write((line + "\n").toByteArray()); stdinStream.flush() } catch (_: Throwable) {}
        }
        override fun stop() { CNative.kill9(pid) }
    }
    Thread {
        val buf = ByteArray(4096)
        try {
            while (true) {
                val n = outStream.read(buf)
                if (n < 0) break
                onOut(String(buf, 0, n, Charsets.UTF_8))
            }
        } catch (_: Throwable) {}
        val code0 = CNative.waitFor(pid)
        session.exitCode = code0
        session.finished = true
        try { stdinStream.close(); outStream.close() } catch (_: Throwable) {}
        try { inPfd.close(); outPfd.close() } catch (_: Throwable) {}
        onDone(code0)
    }.start()
    return session
}

fun Offline.run(ctx: Context, langId: String, code: String, onOut: (String) -> Unit, onDone: (Int) -> Unit): LiveSession? =
    when (langId) {
        "python" -> runPython(ctx, code, onOut, onDone)
        "c" -> runC(ctx, code, onOut, onDone)
        "java" -> JavaOffline.run(ctx, code, onOut, onDone)
        else -> null
    }

fun Offline.supports(langId: String, ctx: Context? = null) =
    langId == "python" || langId == "c" || (langId == "java" && (ctx == null || JavaOffline.available(ctx)))
