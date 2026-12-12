package com.cracked.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Per-profile layout of the main pages (CODE and STUDENT).
 * Every element can be moved up or down, made bigger or smaller, set to half width, or hidden.
 * The layout is stored in the active profile's own preferences (AppState.layoutSpec), so another
 * profile never sees it. An empty spec means the default layout.
 */
object PageLayouts {
    class Entry(val key: String, val size: Int, val visible: Boolean, val half: Boolean)

    const val MIN_SIZE = 60
    const val MAX_SIZE = 140
    const val STEP = 10

    /** The elements of each page, in their default order. */
    val DEFS: Map<String, List<Pair<String, String>>> = linkedMapOf(
        "code" to listOf(
            "stats" to "Points, streak and certificates",
            "learn" to "Learn",
            "compiler" to "Compiler",
            "quiz" to "Daily quiz",
            "cert" to "Certificates"
        ),
        "student" to listOf(
            "pen" to "Handwriting",
            "cover" to "Cover page",
            "syllabus" to "My Syllabus"
        )
    )

    val PAGE_LABELS: List<Pair<String, String>> = listOf("code" to "Code page", "student" to "Student page")

    fun labelOf(page: String, key: String): String =
        DEFS[page]?.firstOrNull { it.first == key }?.second ?: key

    private fun parse(spec: String): MutableMap<String, List<Entry>> {
        val out = LinkedHashMap<String, List<Entry>>()
        for (chunk in spec.split(";")) {
            val eq = chunk.indexOf('=')
            if (eq <= 0) continue
            val page = chunk.substring(0, eq)
            val items = ArrayList<Entry>()
            for (raw in chunk.substring(eq + 1).split(",")) {
                val f = raw.split(":")
                if (f.size < 4 || f[0].isEmpty()) continue
                val size = (f[1].toIntOrNull() ?: 100).coerceIn(MIN_SIZE, MAX_SIZE)
                items.add(Entry(f[0], size, f[2] == "1", f[3] == "1"))
            }
            out[page] = items
        }
        return out
    }

    private fun encode(map: Map<String, List<Entry>>): String =
        map.entries.joinToString(";") { (page, list) ->
            page + "=" + list.joinToString(",") { e ->
                e.key + ":" + e.size + ":" + (if (e.visible) "1" else "0") + ":" + (if (e.half) "1" else "0")
            }
        }

    /** The layout of a page for the signed-in profile: saved entries first, then any new default elements. */
    fun entries(page: String): List<Entry> {
        val defs = DEFS[page] ?: return emptyList()
        val saved = parse(AppState.layoutSpec)[page] ?: emptyList()
        val out = ArrayList<Entry>()
        for (e in saved) {
            if (defs.any { it.first == e.key } && out.none { it.key == e.key }) out.add(e)
        }
        for (d in defs) {
            if (out.none { it.key == d.first }) out.add(Entry(d.first, 100, true, false))
        }
        return out
    }

    fun save(page: String, list: List<Entry>) {
        val map = parse(AppState.layoutSpec)
        map[page] = list
        AppState.layoutSpec = encode(map)
        AppState.saveSettings()
    }

    fun reset(page: String) {
        val map = parse(AppState.layoutSpec)
        map.remove(page)
        AppState.layoutSpec = encode(map)
        AppState.saveSettings()
    }

    fun isCustom(page: String): Boolean = parse(AppState.layoutSpec).containsKey(page)
}

/**
 * Draws the elements of a page in the profile's saved order and size.
 * Two neighbouring half-width elements share one row.
 */
@Composable
fun ColumnScope.PageItems(page: String, render: @Composable (key: String, scale: Float, compact: Boolean) -> Unit) {
    val list = PageLayouts.entries(page).filter { it.visible }
    var i = 0
    while (i < list.size) {
        val e = list[i]
        val next = list.getOrNull(i + 1)
        if (e.half && next != null && next.half) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                key(e.key) { Box(Modifier.weight(1f)) { render(e.key, e.size / 100f, true) } }
                key(next.key) { Box(Modifier.weight(1f)) { render(next.key, next.size / 100f, true) } }
            }
            i += 2
        } else {
            key(e.key) { render(e.key, e.size / 100f, false) }
            i += 1
        }
    }
}

/** Screen for moving and resizing the elements of the main pages. */
@Composable
fun LayoutEditorScreen(back: () -> Unit) {
    var page by rememberSaveable { mutableStateOf("code") }
    val p = LocalPalette.current
    val st = LocalStyle.current
    val list = PageLayouts.entries(page)

    fun change(index: Int, edit: (PageLayouts.Entry) -> PageLayouts.Entry) {
        val copy = list.toMutableList()
        copy[index] = edit(copy[index])
        PageLayouts.save(page, copy)
    }

    fun move(index: Int, by: Int) {
        val to = index + by
        if (to < 0 || to >= list.size) return
        val copy = list.toMutableList()
        val item = copy.removeAt(index)
        copy.add(to, item)
        PageLayouts.save(page, copy)
    }

    ScreenFrame("ADVANCED CUSTOMIZATION", back) {
        BText(
            "Move, resize or hide the cards on your pages. This layout belongs to your profile only.",
            13.sp, FontWeight.Normal
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PageLayouts.PAGE_LABELS.forEach { (id, label) ->
                Chip(label, page == id) { page = id }
            }
        }

        SettingTitle("live preview")
        Column(
            Modifier
                .fillMaxWidth()
                .styledSurface(st, p, p.surface, st.shape(0.8f), small = true)
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val shown = list.filter { it.visible }
            if (shown.isEmpty()) BText("Everything is hidden on this page.", 12.sp, FontWeight.Bold, color = p.dim)
            PageItems(page) { key, s, _ ->
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(34.dp * s)
                        .background(p.accent2, st.shape(0.5f)),
                    contentAlignment = Alignment.Center
                ) {
                    BText(PageLayouts.labelOf(page, key), 11.sp, FontWeight.Black, color = p.onAccent2)
                }
            }
        }

        SettingTitle("elements")
        list.forEachIndexed { index, e ->
            BrutalBox(pad = 12.dp, shadow = 4.dp) {
                BText(PageLayouts.labelOf(page, e.key).uppercase(), 14.sp, FontWeight.Black)
                Row(
                    Modifier.horizontalScroll(rememberScrollState()).padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Chip("Up", false) { move(index, -1) }
                    Chip("Down", false) { move(index, 1) }
                    Chip("Smaller", false) {
                        change(index) { PageLayouts.Entry(it.key, (it.size - PageLayouts.STEP).coerceAtLeast(PageLayouts.MIN_SIZE), it.visible, it.half) }
                    }
                    Chip("${e.size}%", true) { }
                    Chip("Bigger", false) {
                        change(index) { PageLayouts.Entry(it.key, (it.size + PageLayouts.STEP).coerceAtMost(PageLayouts.MAX_SIZE), it.visible, it.half) }
                    }
                }
                Row(
                    Modifier.horizontalScroll(rememberScrollState()).padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Chip(if (e.half) "Half width" else "Full width", e.half) {
                        change(index) { PageLayouts.Entry(it.key, it.size, it.visible, !it.half) }
                    }
                    Chip(if (e.visible) "Shown" else "Hidden", e.visible) {
                        change(index) { PageLayouts.Entry(it.key, it.size, !it.visible, it.half) }
                    }
                }
            }
        }

        if (PageLayouts.isCustom(page)) {
            BrutalButton("RESET THIS PAGE", filled = false) { PageLayouts.reset(page) }
        }
        BText(
            "Tip: put two cards on Half width, side by side, to place them in one row.",
            12.sp, FontWeight.Normal, color = p.dim
        )
    }
}
