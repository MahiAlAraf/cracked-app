package com.cracked.app

import android.content.Context
import com.android.tools.r8.D8
import com.android.tools.r8.D8Command
import com.android.tools.r8.OutputMode
import org.eclipse.jdt.core.compiler.batch.BatchCompiler
import java.io.File
import java.io.InputStreamReader
import java.io.PrintWriter
import java.io.StringWriter
import java.nio.file.Paths

/**
 * Runs Java on the phone, with no internet:
 *  1. the Eclipse compiler (ECJ) compiles the source to .class files,
 *  2. D8 converts them to a dex file that Android can run,
 *  3. app_process starts a separate Java process that runs main().
 * A separate process means real input and output pipes, and the Stop button can kill it.
 */
object JavaOffline {
    private const val RT_ASSET = "javalib/rt.jar"

    /** True when the Java class library was bundled into this build. */
    fun available(ctx: Context): Boolean = try {
        ctx.assets.list("javalib")?.contains("rt.jar") == true
    } catch (e: Exception) {
        false
    }

    private fun prepareRt(ctx: Context): File {
        val out = File(ctx.filesDir, "javalib/rt.jar")
        val stamp = File(ctx.filesDir, "javalib/rt.stamp")
        val ver = try {
            ctx.packageManager.getPackageInfo(ctx.packageName, 0).lastUpdateTime.toString()
        } catch (e: Exception) {
            "0"
        }
        val have = try { stamp.readText() } catch (e: Exception) { "" }
        if (!out.exists() || out.length() < 1000L || have != ver) {
            out.parentFile?.mkdirs()
            ctx.assets.open(RT_ASSET).use { input -> out.outputStream().use { input.copyTo(it) } }
            stamp.writeText(ver)
        }
        return out
    }

    /** Finds the file name to use and the class that has main(). */
    private fun analyse(src: String): Pair<String, String> {
        val pub = Regex("public\\s+(?:final\\s+|abstract\\s+)*(?:class|interface|enum|record)\\s+(\\w+)")
            .find(src)?.groupValues?.get(1)
        var mainClass = pub ?: "Main"
        val mainAt = Regex("static\\s+void\\s+main\\s*\\(").find(src)?.range?.first ?: -1
        if (mainAt >= 0) {
            val before = src.substring(0, mainAt)
            val last = Regex("(?:class|enum|record)\\s+(\\w+)").findAll(before).lastOrNull()
            if (last != null) mainClass = last.groupValues[1]
        }
        return Pair(pub ?: "Main", mainClass)
    }

    private fun appProcess(): String =
        listOf("/system/bin/app_process", "/system/bin/app_process64", "/system/bin/app_process32")
            .firstOrNull { File(it).exists() } ?: "/system/bin/app_process"

    fun run(ctx: Context, code: String, onOut: (String) -> Unit, onDone: (Int) -> Unit): LiveSession? {
        if (!available(ctx)) return null
        val pendingInput = ArrayList<String>()
        val session = object : LiveSession() {
            @Volatile var proc: Process? = null
            @Volatile var stopped = false
            override fun send(line: String) {
                synchronized(pendingInput) {
                    val p = proc
                    if (p == null) {
                        pendingInput.add(line)
                    } else {
                        try {
                            p.outputStream.write((line + "\n").toByteArray())
                            p.outputStream.flush()
                        } catch (e: Exception) { /* program already ended */ }
                    }
                }
            }
            override fun stop() {
                stopped = true
                proc?.destroyForcibly()
            }
        }
        Thread {
            var exit = 1
            try {
                val rt = prepareRt(ctx)
                val work = File(ctx.cacheDir, "javarun")
                work.deleteRecursively()
                val srcDir = File(work, "src").also { it.mkdirs() }
                val classDir = File(work, "classes").also { it.mkdirs() }
                val dexDir = File(work, "dex").also { it.mkdirs() }
                val (fileName, mainClass) = analyse(code)
                val srcFile = File(srcDir, "$fileName.java")
                srcFile.writeText(code)

                // 1. compile
                val log = StringWriter()
                val ok = BatchCompiler.compile(
                    arrayOf(
                        "-1.8", "-nowarn", "-proc:none", "-encoding", "UTF-8",
                        "-bootclasspath", rt.absolutePath,
                        "-d", classDir.absolutePath,
                        srcFile.absolutePath
                    ),
                    PrintWriter(log), PrintWriter(log), null
                )
                if (!ok) {
                    onOut(log.toString().replace(srcDir.absolutePath + "/", ""))
                    session.exitCode = 1
                    session.finished = true
                    onDone(1)
                    return@Thread
                }

                // 2. convert to dex
                val classFiles = classDir.walkTopDown().filter { it.isFile && it.name.endsWith(".class") }.map { it.toPath() }.toList()
                D8.run(
                    D8Command.builder()
                        .addProgramFiles(classFiles)
                        .addLibraryFiles(Paths.get(rt.absolutePath))
                        .setMinApiLevel(26)
                        .setOutput(dexDir.toPath(), OutputMode.DexIndexed)
                        .build()
                )
                val dex = File(dexDir, "classes.dex")
                dex.setReadOnly()

                // 3. run in its own process
                val pb = ProcessBuilder(appProcess(), "/system/bin", mainClass)
                pb.environment()["CLASSPATH"] = dex.absolutePath
                pb.redirectErrorStream(true)
                val p = pb.start()
                synchronized(pendingInput) {
                    session.proc = p
                    for (line in pendingInput) {
                        try {
                            p.outputStream.write((line + "\n").toByteArray())
                            p.outputStream.flush()
                        } catch (e: Exception) { /* ignore */ }
                    }
                    pendingInput.clear()
                }
                val reader = InputStreamReader(p.inputStream, Charsets.UTF_8)
                val buf = CharArray(2048)
                while (true) {
                    val n = reader.read(buf)
                    if (n < 0) break
                    onOut(String(buf, 0, n))
                }
                exit = p.waitFor()
            } catch (t: Throwable) {
                val trace = StringBuilder()
                var cur: Throwable? = t
                var depth = 0
                while (cur != null && depth < 4) {
                    trace.append(cur.javaClass.name).append(": ").append(cur.message ?: "").append("\n")
                    cur.stackTrace.take(6).forEach { trace.append("   at ").append(it.toString()).append("\n") }
                    cur = cur.cause
                    depth++
                }
                onOut("\nOffline Java could not run:\n" + trace.toString() +
                    "\nTurn on Advanced Compiling on the Compiler screen to run Java online.\n")
            }
            session.exitCode = exit
            session.finished = true
            onDone(exit)
        }.start()
        return session
    }
}
