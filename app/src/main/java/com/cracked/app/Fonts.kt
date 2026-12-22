package com.cracked.app

import android.content.Context
import android.graphics.Typeface
import android.graphics.fonts.Font
import android.graphics.fonts.FontFamily

/**
 * Formal typefaces bundled in assets/fonts, all under the SIL Open Font License or Apache 2.0
 * (see docs/FONTS.md). If one fails to load, the matching system font is used instead.
 *
 *  - Tinos: metric-compatible with Times New Roman, used for body text.
 *  - Old Standard TT: a classic scholarly serif, used for the course title.
 *  - Cinzel: Roman inscription capitals, used for the main heading.
 *  - Great Vibes: formal script, used for the recipient's name on certificates.
 *
 * Every typeface here also carries a bundled Bangla font as a fallback (Tiro Bangla for the serif
 * styles, Hind Siliguri for bold and headings), so Bangla names and titles are drawn correctly
 * even on phones that have no Bangla system font.
 */
object Fonts {
    private var ctx: Context? = null
    private val cache = HashMap<String, Typeface>()

    fun init(context: Context) {
        ctx = context.applicationContext
    }

    /** The application context, for drawing code that needs to read assets (certificate logos). Null before [init]. */
    fun appContext(): Context? = ctx

    private fun family(c: Context, file: String): FontFamily =
        FontFamily.Builder(Font.Builder(c.assets, "fonts/$file").build()).build()

    private fun load(latin: String, bangla: String, fallback: Typeface): Typeface {
        val c = ctx ?: return fallback
        val key = "$latin|$bangla"
        cache[key]?.let { return it }
        val face = try {
            Typeface.CustomFallbackBuilder(family(c, latin))
                .addCustomFallback(family(c, bangla))
                .setSystemFallback("serif")
                .build()
        } catch (e: Exception) {
            try {
                Typeface.createFromAsset(c.assets, "fonts/$latin")
            } catch (e2: Exception) {
                fallback
            }
        }
        cache[key] = face
        return face
    }

    val timesRegular: Typeface get() = load("tinos_regular.ttf", "tirobangla_regular.ttf", Typeface.create(Typeface.SERIF, Typeface.NORMAL))
    val timesBold: Typeface get() = load("tinos_bold.ttf", "hindsiliguri_bold.ttf", Typeface.create(Typeface.SERIF, Typeface.BOLD))
    val timesItalic: Typeface get() = load("tinos_italic.ttf", "tirobangla_italic.ttf", Typeface.create(Typeface.SERIF, Typeface.ITALIC))
    val timesBoldItalic: Typeface get() = load("tinos_bolditalic.ttf", "tirobangla_italic.ttf", Typeface.create(Typeface.SERIF, Typeface.BOLD_ITALIC))
    val standardItalic: Typeface get() = load("oldstandard_italic.ttf", "tirobangla_italic.ttf", timesItalic)
    val standardBold: Typeface get() = load("oldstandard_bold.ttf", "hindsiliguri_bold.ttf", timesBold)
    val script: Typeface get() = load("greatvibes.ttf", "tirobangla_italic.ttf", timesItalic)
    val heading: Typeface get() = load("cinzel.ttf", "hindsiliguri_bold.ttf", timesRegular)

    /** Roboto (SIL OFL 1.1), static Regular and Bold cut from the bundled variable font. Used by the certificate. */
    val robotoRegular: Typeface get() = load("roboto_regular.ttf", "hindsiliguri_regular.ttf", Typeface.SANS_SERIF)
    val robotoBold: Typeface get() = load("roboto_bold.ttf", "hindsiliguri_bold.ttf", Typeface.DEFAULT_BOLD)

    val poppinsRegular: Typeface get() = load("poppins_regular.ttf", "hindsiliguri_regular.ttf", Typeface.SANS_SERIF)
    val poppinsMedium: Typeface get() = load("poppins_medium.ttf", "hindsiliguri_regular.ttf", Typeface.SANS_SERIF)
    val poppinsBold: Typeface get() = load("poppins_bold.ttf", "hindsiliguri_bold.ttf", Typeface.DEFAULT_BOLD)

    /** Rounded handwriting-style face that has Bangla letters. Used for Bangla words on the handwritten page. */
    val bengaliHand: Typeface
        get() {
            val c = ctx ?: return Typeface.DEFAULT
            return cache.getOrPut("bnhand") {
                try {
                    Typeface.createFromAsset(c.assets, "fonts/atma_regular.ttf")
                } catch (e: Exception) {
                    Typeface.DEFAULT
                }
            }
        }
}
