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

fun Offline.run(ctx: Context, langId: String, code: String, onOut: (String) -> Unit, onDone: (Int) -> Unit): LiveSession? =
    when (langId) {
        "python" -> runPython(ctx, code, onOut, onDone)
        else -> null
    }

fun Offline.supports(langId: String) = langId == "python"
