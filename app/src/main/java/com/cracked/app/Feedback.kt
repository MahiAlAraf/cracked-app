package com.cracked.app

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import android.os.VibrationEffect
import android.os.Vibrator
import java.io.ByteArrayOutputStream
import java.io.File
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Click sound and vibration. They are two separate switches in Settings.
 * The eight click sounds are generated in code (no audio files), then played through a SoundPool.
 */
object Feedback {
    val SOUNDS = listOf("Tick", "Pop", "Blip", "Bell", "Thud", "Droplet", "Wood", "Glass")

    private const val RATE = 22050
    private var ctx: Context? = null
    private var pool: SoundPool? = null
    private val ids = IntArray(SOUNDS.size)

    fun init(context: Context) {
        val app = context.applicationContext
        ctx = app
        try {
            val attrs = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
            val sp = SoundPool.Builder().setMaxStreams(4).setAudioAttributes(attrs).build()
            for (k in SOUNDS.indices) {
                val file = File(app.cacheDir, "click_$k.wav")
                file.writeBytes(wav(wave(k)))
                ids[k] = sp.load(file.absolutePath, 1)
            }
            pool = sp
        } catch (e: Exception) {
            pool = null
        }
    }

    /** One short synthesized sound. Each has its own pitch and character. */
    private fun wave(kind: Int): ShortArray {
        val seconds = when (kind) {
            0 -> 0.04
            1 -> 0.08
            2 -> 0.10
            3 -> 0.30
            4 -> 0.20
            5 -> 0.16
            6 -> 0.09
            else -> 0.40
        }
        val n = (seconds * RATE).toInt()
        val out = ShortArray(n)
        var phase = 0.0
        for (i in 0 until n) {
            val t = i.toDouble() / RATE
            val v = when (kind) {
                // Tick: a very short high click.
                0 -> sin(2 * PI * 1800 * t) * exp(-t * 90)
                // Pop: pitch drops quickly, like a bubble.
                1 -> {
                    val f = 700 - 450 * (t / seconds)
                    phase += 2 * PI * f / RATE
                    sin(phase) * exp(-t * 40)
                }
                // Blip: two quick rising notes.
                2 -> {
                    val half = t < 0.05
                    val local = if (half) t else t - 0.05
                    sin(2 * PI * (if (half) 1200 else 1600) * t) * exp(-local * 45)
                }
                // Bell: a note with a bright overtone that rings out.
                3 -> (sin(2 * PI * 1318 * t) + 0.5 * sin(2 * PI * 2637 * t)) / 1.5 * exp(-t * 14)
                // Thud: a dull knock. The pitch falls from 240 Hz to about 90 Hz, and a quieter
                // second tone plus a tiny click at the start make it audible on small phone speakers
                // (the old 110 Hz tone faded out too fast and was inaudible on most phones).
                4 -> {
                    val f = 90 + 150 * exp(-t * 25)
                    phase += 2 * PI * f / RATE
                    val body = sin(phase) + 0.45 * sin(2 * phase)
                    val click = if (t < 0.004) 0.6 else 0.0
                    (body * exp(-t * 16) + click) / 1.5
                }
                // Droplet: a round "bloop" whose pitch rises fast, like a drop falling into water.
                5 -> {
                    val f = 330 + 900 * (1 - exp(-t * 28))
                    phase += 2 * PI * f / RATE
                    val attack = if (t < 0.004) t / 0.004 else 1.0
                    sin(phase) * exp(-t * 20) * attack
                }
                // Wood: a dry knock from a wood block. Two tones that are not harmonics of each other.
                6 -> {
                    val body = sin(2 * PI * 880 * t) + 0.6 * sin(2 * PI * 1420 * t) + 0.25 * sin(2 * PI * 2650 * t)
                    body / 1.85 * exp(-t * 62)
                }
                // Glass: a clear high "ting" with a long shimmering tail.
                else -> {
                    val shimmer = 1.0 + 0.04 * sin(2 * PI * 7 * t)
                    val ting = sin(2 * PI * 2093 * t) + 0.55 * sin(2 * PI * 3136 * t * shimmer) + 0.3 * sin(2 * PI * 4186 * t)
                    ting / 1.85 * exp(-t * 9)
                }
            }
            out[i] = (v * (if (kind == 4) 0.95 else if (kind == 7) 0.5 else 0.6) * Short.MAX_VALUE).toInt().coerceIn(-32767, 32767).toShort()
        }
        return out
    }

    private fun wav(samples: ShortArray): ByteArray {
        val dataLen = samples.size * 2
        val out = ByteArrayOutputStream()
        fun int(v: Int) {
            out.write(v and 0xFF); out.write((v shr 8) and 0xFF); out.write((v shr 16) and 0xFF); out.write((v shr 24) and 0xFF)
        }
        fun short(v: Int) {
            out.write(v and 0xFF); out.write((v shr 8) and 0xFF)
        }
        out.write("RIFF".toByteArray()); int(36 + dataLen)
        out.write("WAVE".toByteArray())
        out.write("fmt ".toByteArray()); int(16); short(1); short(1); int(RATE); int(RATE * 2); short(2); short(16)
        out.write("data".toByteArray()); int(dataLen)
        for (s in samples) short(s.toInt())
        return out.toByteArray()
    }

    private fun buzz() {
        try {
            val v = ctx?.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator ?: return
            v.vibrate(VibrationEffect.createPredefined(VibrationEffect.EFFECT_CLICK))
        } catch (e: Exception) {
            // The phone has no vibration motor.
        }
    }

    fun play(sound: Int) {
        if (pool == null) ctx?.let { init(it) }
        val sp = pool ?: return
        val id = ids.getOrNull(sound) ?: return
        if (id == 0) return
        sp.play(id, 1f, 1f, 1, 0, 1f)
    }

    /** Called on every tap in the app. Does nothing unless the matching switch is on. */
    fun click() {
        if (AppState.soundOn) play(AppState.soundId)
        if (AppState.vibrateOn) buzz()
    }
}
