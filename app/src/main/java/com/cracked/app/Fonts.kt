package com.cracked.app

import android.content.Context
import android.graphics.Typeface

/**
 * Formal typefaces bundled in assets/fonts, all under the SIL Open Font License or Apache 2.0
 * (see docs/FONTS.md). If one fails to load, the matching system font is used instead.
 *
 *  - Tinos: metric-compatible with Times New Roman, used for body text.
 *  - Old Standard TT: a classic scholarly serif, used for the recipient's name and the course title.
 *  - Cinzel: Roman inscription capitals, used for the main heading.
 *  - Great Vibes: formal script, used for the recipient's name on certificates.
 */
object Fonts {
    private var ctx: Context? = null

    fun init(context: Context) {
        ctx = context.applicationContext
    }

    private fun load(file: String, fallback: Typeface): Typeface {
        val c = ctx ?: return fallback
        return try {
            Typeface.createFromAsset(c.assets, "fonts/$file")
        } catch (e: Exception) {
            fallback
        }
    }

    val timesRegular: Typeface get() = load("tinos_regular.ttf", Typeface.create(Typeface.SERIF, Typeface.NORMAL))
    val timesBold: Typeface get() = load("tinos_bold.ttf", Typeface.create(Typeface.SERIF, Typeface.BOLD))
    val timesItalic: Typeface get() = load("tinos_italic.ttf", Typeface.create(Typeface.SERIF, Typeface.ITALIC))
    val timesBoldItalic: Typeface get() = load("tinos_bolditalic.ttf", Typeface.create(Typeface.SERIF, Typeface.BOLD_ITALIC))
    val standardItalic: Typeface get() = load("oldstandard_italic.ttf", timesItalic)
    val standardBold: Typeface get() = load("oldstandard_bold.ttf", timesBold)
    val script: Typeface get() = load("greatvibes.ttf", timesItalic)
    val heading: Typeface get() = load("cinzel.ttf", timesRegular)
}
