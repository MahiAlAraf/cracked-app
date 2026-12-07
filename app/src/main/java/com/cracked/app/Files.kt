package com.cracked.app

import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.os.Environment
import android.provider.MediaStore
import androidx.core.content.FileProvider
import java.io.File

class OutFile(val name: String, val mime: String, val bytes: ByteArray)

object Files {

    /** Saves into Downloads/Cracked. Returns a short message for the screen. */
    fun saveAll(ctx: Context, files: List<OutFile>): String {
        return try {
            for (f in files) {
                val values = ContentValues().apply {
                    put(MediaStore.MediaColumns.DISPLAY_NAME, f.name)
                    put(MediaStore.MediaColumns.MIME_TYPE, f.mime)
                    put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/Cracked")
                    put(MediaStore.MediaColumns.IS_PENDING, 1)
                }
                val resolver = ctx.contentResolver
                val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
                    ?: throw IllegalStateException("Could not create file")
                resolver.openOutputStream(uri)?.use { it.write(f.bytes) }
                values.clear()
                values.put(MediaStore.MediaColumns.IS_PENDING, 0)
                resolver.update(uri, values, null, null)
            }
            val what = if (files.size == 1) files[0].name else "${files.size} files"
            "Saved $what to Downloads/Cracked"
        } catch (e: Exception) {
            "Save failed: ${e.message}"
        }
    }

    private fun cacheUri(ctx: Context, f: OutFile): android.net.Uri {
        val dir = File(ctx.cacheDir, "exports")
        dir.mkdirs()
        val file = File(dir, f.name)
        file.writeBytes(f.bytes)
        return FileProvider.getUriForFile(ctx, ctx.packageName + ".fileprovider", file)
    }

    fun share(ctx: Context, files: List<OutFile>) {
        if (files.isEmpty()) return
        val uris = ArrayList(files.map { cacheUri(ctx, it) })
        val intent = if (uris.size == 1) {
            Intent(Intent.ACTION_SEND).apply {
                type = files[0].mime
                putExtra(Intent.EXTRA_STREAM, uris[0])
            }
        } else {
            Intent(Intent.ACTION_SEND_MULTIPLE).apply {
                type = "*/*"
                putParcelableArrayListExtra(Intent.EXTRA_STREAM, uris)
            }
        }
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        ctx.startActivity(Intent.createChooser(intent, "Share"))
    }

    /** Opens a file (for example an HTML page) in whatever external app or browser the user picks. */
    fun openExternal(ctx: Context, f: OutFile) {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(cacheUri(ctx, f), f.mime)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        ctx.startActivity(Intent.createChooser(intent, "Open with"))
    }
}
