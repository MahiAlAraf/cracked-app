package com.cracked.app

import android.content.Context
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight

/** One choosable interface font. All of them are free (SIL Open Font License), see docs/FONTS.md. */
data class AppFontDef(val id: String, val label: String, val file: String, val variable: Boolean)

val APP_FONTS = listOf(
    AppFontDef("poppins", "Poppins", "", false),
    AppFontDef("inter", "Inter", "inter.ttf", true),
    AppFontDef("roboto", "Roboto", "roboto.ttf", true),
    AppFontDef("spacegrotesk", "Space Grotesk", "spacegrotesk.ttf", true),
    AppFontDef("outfit", "Outfit", "outfit.ttf", true),
    AppFontDef("jakarta", "Plus Jakarta Sans", "plusjakartasans.ttf", true),
    AppFontDef("rubik", "Rubik", "rubik.ttf", true),
    AppFontDef("nunito", "Nunito", "nunito.ttf", true),
    AppFontDef("dmsans", "DM Sans", "dmsans.ttf", true),
    AppFontDef("jetbrains", "JetBrains Mono", "jetbrainsmono.ttf", true)
)

private val familyCache = HashMap<String, FontFamily>()

@OptIn(ExperimentalTextApi::class)
private fun variableFamily(ctx: Context, file: String): FontFamily {
    val weights = listOf(
        FontWeight.Normal to 400, FontWeight.Medium to 500,
        FontWeight.Bold to 700, FontWeight.Black to 800
    )
    return FontFamily(
        weights.map { (w, value) ->
            Font(
                "fonts/$file", ctx.assets, weight = w,
                variationSettings = FontVariation.Settings(FontVariation.weight(value))
            )
        }
    )
}

/** The family for the font the student picked. Falls back to Poppins if loading fails. */
fun selectedAppFamily(ctx: Context, id: String): FontFamily? {
    val def = APP_FONTS.firstOrNull { it.id == id } ?: APP_FONTS[0]
    if (!def.variable) return null
    familyCache[def.id]?.let { return it }
    return try {
        val f = variableFamily(ctx, def.file)
        familyCache[def.id] = f
        f
    } catch (e: Exception) {
        null
    }
}
