package com.cracked.app

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntOffsetAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import kotlin.math.roundToInt

/**
 * Per-profile layout of the main pages (CODE and STUDENT).
 *
 * Each page is a two-column grid split into sections. A tile spans 1 or 2 columns and 1 or 2 rows
 * (1x1, 2x1, 1x2, 2x2, written columns x rows). Tiles are packed first-fit, so when a tile grows or moves
 * the others reflow without overlap. The layout is stored in the active profile's own preferences
 * (AppState.layoutSpec), so another profile never sees it. An empty spec means the default layout.
 */
object PageLayouts {
    data class Entry(val key: String, val w: Int, val h: Int, val sec: Int, val visible: Boolean)

    const val GAP = 10f
    const val UNIT = 100f
    const val HEADER = 24f
    const val EMPTY_BODY = 52f

    private const val VERSION = "v2|"

    /** Section titles of each page. */
    val SECTIONS: Map<String, List<String>> = linkedMapOf(
        "code" to listOf("Overview", "Apps"),
        "student" to listOf("Tools", "More")
    )

    /** Elements of each page: key, label, default section. They start at 2x1. */
    val DEFS: Map<String, List<Triple<String, String, Int>>> = linkedMapOf(
        "code" to listOf(
            Triple("stats", "Points, streak, certificates", 0),
            Triple("learn", "Learn", 1),
            Triple("compiler", "Compiler", 1),
            Triple("quiz", "Daily quiz", 1),
            Triple("cert", "Certificates", 1)
        ),
        "student" to listOf(
            Triple("pen", "Handwriting", 0),
            Triple("cover", "Cover page", 0),
            Triple("syllabus", "My Syllabus", 0)
        )
    )

    val PAGE_LABELS: List<Pair<String, String>> = listOf("code" to "Code page", "student" to "Student page")

    fun labelOf(page: String, key: String): String =
        DEFS[page]?.firstOrNull { it.first == key }?.second ?: key

    private fun parse(spec: String): MutableMap<String, List<Entry>> {
        val out = LinkedHashMap<String, List<Entry>>()
        if (!spec.startsWith(VERSION)) return out
        for (chunk in spec.removePrefix(VERSION).split(";")) {
            val eq = chunk.indexOf('=')
            if (eq <= 0) continue
            val page = chunk.substring(0, eq)
            val items = ArrayList<Entry>()
            for (raw in chunk.substring(eq + 1).split(",")) {
                val f = raw.split(":")
                if (f.size < 5 || f[0].isEmpty()) continue
                items.add(
                    Entry(
                        f[0],
                        (f[1].toIntOrNull() ?: 2).coerceIn(1, 2),
                        (f[2].toIntOrNull() ?: 1).coerceIn(1, 2),
                        (f[3].toIntOrNull() ?: 0).coerceAtLeast(0),
                        f[4] == "1"
                    )
                )
            }
            out[page] = items
        }
        return out
    }

    private fun encode(map: Map<String, List<Entry>>): String =
        VERSION + map.entries.joinToString(";") { (page, list) ->
            page + "=" + list.joinToString(",") { e ->
                e.key + ":" + e.w + ":" + e.h + ":" + e.sec + ":" + (if (e.visible) "1" else "0")
            }
        }

    /** The layout of a page for the signed-in profile: saved entries first, then any new default elements. */
    fun entries(page: String): List<Entry> {
        val defs = DEFS[page] ?: return emptyList()
        val secCount = (SECTIONS[page] ?: listOf("")).size
        val saved = parse(AppState.layoutSpec)[page] ?: emptyList()
        val out = ArrayList<Entry>()
        for (e in saved) {
            if (defs.any { it.first == e.key } && out.none { it.key == e.key }) {
                out.add(e.copy(sec = e.sec.coerceAtMost(secCount - 1)))
            }
        }
        for (d in defs) {
            if (out.none { it.key == d.first }) out.add(Entry(d.first, 2, 1, d.third, true))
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
        AppState.layoutSpec = if (map.isEmpty()) "" else encode(map)
        AppState.saveSettings()
    }

    fun isCustom(page: String): Boolean = parse(AppState.layoutSpec).containsKey(page)
}

class Placed(val e: PageLayouts.Entry, val x: Float, val y: Float, val w: Float, val h: Float)
class Band(val sec: Int, val top: Float, val bottom: Float, val empty: Boolean)
class Packed(val tiles: List<Placed>, val bands: List<Band>, val height: Float)

/**
 * Places the visible tiles into the two-column grid, section by section, first-fit.
 * A tile that does not fit in a row slides to the next free slot, so tiles never overlap.
 * All sizes are in dp.
 */
fun packLayout(
    entries: List<PageLayouts.Entry>,
    sections: Int,
    widthDp: Float,
    headers: Boolean,
    unit: Float = PageLayouts.UNIT
): Packed {
    val gap = PageLayouts.GAP
    val cw = (widthDp - gap) / 2f
    val tiles = ArrayList<Placed>()
    val bands = ArrayList<Band>()
    var y = 0f
    for (s in 0 until sections) {
        val top = y
        if (headers) y += PageLayouts.HEADER
        val items = entries.filter { it.visible && it.sec == s }
        val occ = ArrayList<BooleanArray>()
        val spots = ArrayList<Triple<PageLayouts.Entry, Int, Int>>()
        for (e in items) {
            var r = 0
            var done = false
            while (!done) {
                while (occ.size < r + e.h) occ.add(BooleanArray(2))
                for (c in 0..(2 - e.w)) {
                    var free = true
                    for (dr in 0 until e.h) for (dc in 0 until e.w) if (occ[r + dr][c + dc]) free = false
                    if (free) {
                        for (dr in 0 until e.h) for (dc in 0 until e.w) occ[r + dr][c + dc] = true
                        spots.add(Triple(e, r, c))
                        done = true
                        break
                    }
                }
                if (!done) r++
            }
        }
        var rows = 0
        for (i in occ.indices) if (occ[i][0] || occ[i][1]) rows = i + 1
        for ((e, r, c) in spots) {
            tiles.add(
                Placed(
                    e,
                    c * (cw + gap),
                    y + r * (unit + gap),
                    e.w * cw + (e.w - 1) * gap,
                    e.h * unit + (e.h - 1) * gap
                )
            )
        }
        val body = if (rows == 0) (if (headers) PageLayouts.EMPTY_BODY else 0f) else rows * unit + (rows - 1) * gap
        y += body
        bands.add(Band(s, top, y, rows == 0))
        if (body > 0f) y += gap
    }
    return Packed(tiles, bands, (y - gap).coerceAtLeast(0f))
}

/** Draws a page in the profile's saved layout. Used by the real CODE and STUDENT pages. */
@Composable
fun PageGrid(page: String, render: @Composable (key: String, cols: Int, rows: Int) -> Unit) {
    val entries = PageLayouts.entries(page)
    val sections = (PageLayouts.SECTIONS[page] ?: listOf("")).size
    // Tiles grow with the phone's font size, so large text is not cut off.
    val unit = PageLayouts.UNIT * LocalDensity.current.fontScale.coerceIn(1f, 1.5f)
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val packed = packLayout(entries, sections, maxWidth.value, false, unit)
        Box(Modifier.fillMaxWidth().height(packed.height.dp)) {
            packed.tiles.forEach { t ->
                key(t.e.key) {
                    Box(Modifier.offset(t.x.dp, t.y.dp).size(t.w.dp, t.h.dp)) {
                        render(t.e.key, t.e.w, t.e.h)
                    }
                }
            }
        }
    }
}

private fun nextSize(w: Int, h: Int): Pair<Int, Int> = when {
    w == 1 && h == 1 -> 2 to 1
    w == 2 && h == 1 -> 1 to 2
    w == 1 && h == 2 -> 2 to 2
    else -> 1 to 1
}

@Composable
private fun MiniButton(label: String, on: Boolean = false, onClick: () -> Unit) {
    val p = LocalPalette.current
    val shape = androidx.compose.foundation.shape.RoundedCornerShape(7.dp)
    Box(
        Modifier
            .background(if (on) p.accent else p.fg, shape)
            .border(2.dp, p.fg, shape)
            .clickable {
                Feedback.click()
                onClick()
            }
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        BText(label, 10.sp, FontWeight.Black, color = if (on) p.onAccent else p.bg)
    }
}

/** One tile of the sandbox: the real tile content plus the edit-mode overlay (drag, size, swap, hide). */
@Composable
private fun SandboxTile(
    t: Placed,
    editing: Boolean,
    dragging: Boolean,
    swapping: Boolean,
    dragPx: IntOffset,
    density: Float,
    onDragStart: (Offset, IntOffset) -> Unit,
    onDrag: (Offset) -> Unit,
    onDragEnd: () -> Unit,
    onSize: () -> Unit,
    onSwap: () -> Unit,
    onHide: () -> Unit,
    onBodyTap: () -> Unit,
    onLongPress: () -> Unit,
    render: @Composable (key: String, cols: Int, rows: Int) -> Unit
) {
    val target = IntOffset((t.x * density).roundToInt(), (t.y * density).roundToInt())
    val pos by animateIntOffsetAsState(
        if (dragging) dragPx else target,
        if (dragging) snap() else spring(dampingRatio = 0.78f, stiffness = Spring.StiffnessMediumLow),
        label = "tilePos"
    )
    val w by animateDpAsState(t.w.dp, spring(stiffness = Spring.StiffnessMediumLow), label = "tileW")
    val h by animateDpAsState(t.h.dp, spring(stiffness = Spring.StiffnessMediumLow), label = "tileH")
    val lift by animateFloatAsState(if (dragging) 1.05f else 1f, label = "lift")
    val wiggle = rememberInfiniteTransition(label = "wiggle")
    val angle by wiggle.animateFloat(
        -1.1f, 1.1f,
        infiniteRepeatable(tween(120 + (t.e.key.hashCode() and 31) * 3, easing = LinearEasing), RepeatMode.Reverse),
        label = "angle"
    )
    val onDragStartS by rememberUpdatedState(onDragStart)
    val onDragS by rememberUpdatedState(onDrag)
    val onDragEndS by rememberUpdatedState(onDragEnd)
    val onBodyTapS by rememberUpdatedState(onBodyTap)
    val onLongPressS by rememberUpdatedState(onLongPress)
    val p = LocalPalette.current
    val st = LocalStyle.current

    Box(
        Modifier
            .offset { pos }
            .size(w, h)
            .zIndex(if (dragging) 10f else 0f)
            .graphicsLayer {
                scaleX = lift
                scaleY = lift
                rotationZ = if (editing && !dragging) angle else 0f
            }
    ) {
        render(t.e.key, t.e.w, t.e.h)
        if (!editing) {
            Box(
                Modifier
                    .matchParentSize()
                    .pointerInput(Unit) { detectTapGestures(onLongPress = { onLongPressS() }) }
            )
        } else {
            Box(
                Modifier
                    .matchParentSize()
                    .pointerInput(Unit) { detectTapGestures(onTap = { onBodyTapS() }) }
                    .pointerInput(Unit) {
                        detectDragGestures(
                            onDragStart = { local -> onDragStartS(local, pos) },
                            onDrag = { change, amount ->
                                change.consume()
                                onDragS(Offset(amount.x, amount.y))
                            },
                            onDragEnd = { onDragEndS() },
                            onDragCancel = { onDragEndS() }
                        )
                    }
            )
            if (swapping) {
                Box(
                    Modifier
                        .matchParentSize()
                        .padding(end = 5.dp, bottom = 5.dp)
                        .border(3.dp, p.accent, st.shape(0.9f))
                )
            }
            Row(
                Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 4.dp, end = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                MiniButton("${t.e.w}x${t.e.h}", onClick = onSize)
                MiniButton("SWAP", swapping, onSwap)
                MiniButton("X", onClick = onHide)
            }
        }
    }
}

/**
 * The drag-and-drop sandbox of one page. In edit mode tiles can be dragged to a new place, even into
 * another section, while the others slide out of the way. Tiles can be resized, swapped or hidden.
 */
@Composable
fun LayoutSandbox(
    page: String,
    working: List<PageLayouts.Entry>,
    editing: Boolean,
    onCommit: (List<PageLayouts.Entry>) -> Unit,
    onEditChange: (Boolean) -> Unit,
    render: @Composable (key: String, cols: Int, rows: Int) -> Unit
) {
    val p = LocalPalette.current
    val st = LocalStyle.current
    val density = LocalDensity.current.density
    val titles = PageLayouts.SECTIONS[page] ?: listOf("")
    var live by remember(working) { mutableStateOf(working) }
    val unit = PageLayouts.UNIT * LocalDensity.current.fontScale.coerceIn(1f, 1.5f)
    var dragKey by remember(page, editing) { mutableStateOf<String?>(null) }
    var finger by remember { mutableStateOf(Offset.Zero) }
    var grab by remember { mutableStateOf(Offset.Zero) }
    var swapFrom by remember(page, editing) { mutableStateOf<String?>(null) }
    var lastMove by remember { mutableLongStateOf(0L) }

    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val widthDp = maxWidth.value
        val packed = packLayout(live, titles.size, widthDp, true, unit)
        val packedNow by rememberUpdatedState(packed)
        val liveNow by rememberUpdatedState(live)

        fun hover() {
            val k = dragKey ?: return
            val now = System.currentTimeMillis()
            if (now - lastMove < 200) return
            val fx = finger.x / density
            val fy = finger.y / density
            val cur = liveNow
            val me = cur.firstOrNull { it.key == k } ?: return
            val pk = packedNow
            val under = pk.tiles.firstOrNull {
                it.e.key != k && fx >= it.x && fx <= it.x + it.w && fy >= it.y && fy <= it.y + it.h
            }
            if (under != null) {
                val from = cur.indexOfFirst { it.key == k }
                val to = cur.indexOfFirst { it.key == under.e.key }
                val rest = cur.toMutableList()
                rest.removeAt(from)
                rest.add(to.coerceAtMost(rest.size), me.copy(sec = under.e.sec))
                if (rest != cur) {
                    live = rest
                    lastMove = now
                }
            } else {
                val band = pk.bands.firstOrNull { fy >= it.top && fy <= it.bottom }
                if (band != null && band.sec != me.sec) {
                    val rest = cur.toMutableList()
                    rest.removeAll { it.key == k }
                    rest.add(me.copy(sec = band.sec))
                    live = rest
                    lastMove = now
                }
            }
        }

        fun commit(list: List<PageLayouts.Entry>) {
            live = list
            onCommit(list)
        }

        fun swap(a: String, b: String) {
            val cur = liveNow
            val i = cur.indexOfFirst { it.key == a }
            val j = cur.indexOfFirst { it.key == b }
            if (i < 0 || j < 0) return
            val list = cur.toMutableList()
            list[i] = cur[j].copy(sec = cur[i].sec)
            list[j] = cur[i].copy(sec = cur[j].sec)
            commit(list)
        }

        fun swapPress(k: String) {
            val from = swapFrom
            if (from == null) swapFrom = k
            else if (from == k) swapFrom = null
            else {
                swap(from, k)
                swapFrom = null
            }
        }

        Box(Modifier.fillMaxWidth().height(packed.height.dp)) {
            // Section titles, and a drop area for sections that have no tiles.
            packed.bands.forEach { band ->
                BText(
                    titles.getOrElse(band.sec) { "" }.uppercase(), 11.sp, FontWeight.Black, color = p.dim,
                    modifier = Modifier.offset(2.dp, (band.top + 3f).dp)
                )
                if (band.empty) {
                    Box(
                        Modifier
                            .offset(0.dp, (band.top + PageLayouts.HEADER).dp)
                            .size(widthDp.dp, (PageLayouts.EMPTY_BODY - 6f).dp)
                            .border(2.dp, p.fg.copy(alpha = 0.3f), st.shape(0.6f)),
                        contentAlignment = Alignment.Center
                    ) {
                        BText("Drop a tile here", 12.sp, FontWeight.Bold, color = p.dim)
                    }
                }
            }

            // Live drop placeholder: where the dragged tile will land.
            val dk = dragKey
            if (dk != null) {
                packed.tiles.firstOrNull { it.e.key == dk }?.let { slot ->
                    Box(
                        Modifier
                            .offset(slot.x.dp, slot.y.dp)
                            .size(slot.w.dp, slot.h.dp)
                            .padding(end = 5.dp, bottom = 5.dp)
                            .background(p.accent.copy(alpha = 0.22f), st.shape(0.9f))
                            .border(2.dp, p.fg.copy(alpha = 0.45f), st.shape(0.9f))
                    )
                }
            }

            packed.tiles.forEach { t ->
                key(t.e.key) {
                    val isDrag = dragKey == t.e.key
                    SandboxTile(
                        t = t,
                        editing = editing,
                        dragging = isDrag,
                        swapping = swapFrom == t.e.key,
                        dragPx = IntOffset(
                            (finger.x - grab.x).roundToInt(),
                            (finger.y - grab.y).roundToInt()
                        ),
                        density = density,
                        onDragStart = { local, tilePos ->
                            dragKey = t.e.key
                            grab = local
                            finger = Offset(tilePos.x + local.x, tilePos.y + local.y)
                        },
                        onDrag = { delta ->
                            finger += delta
                            hover()
                        },
                        onDragEnd = {
                            if (dragKey != null) {
                                dragKey = null
                                onCommit(liveNow)
                            }
                        },
                        onSize = {
                            val (nw, nh) = nextSize(t.e.w, t.e.h)
                            commit(liveNow.map { if (it.key == t.e.key) it.copy(w = nw, h = nh) else it })
                        },
                        onSwap = { swapPress(t.e.key) },
                        onHide = {
                            commit(liveNow.map { if (it.key == t.e.key) it.copy(visible = false) else it })
                        },
                        onBodyTap = { if (swapFrom != null) swapPress(t.e.key) },
                        onLongPress = { onEditChange(true) },
                        render = render
                    )
                }
            }
        }
    }
}

/** Screen for editing the layout of the Code and Student pages by dragging tiles. */
@Composable
fun LayoutEditorScreen(back: () -> Unit) {
    var page by rememberSaveable { mutableStateOf("code") }
    var editing by rememberSaveable { mutableStateOf(false) }
    val p = LocalPalette.current
    val working = PageLayouts.entries(page)
    val hidden = working.filter { !it.visible }

    ScreenFrame("ADVANCED CUSTOMIZATION", back) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PageLayouts.PAGE_LABELS.forEach { (id, label) ->
                Chip(label, page == id) { page = id }
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            BrutalButton(
                if (editing) "DONE" else "EDIT LAYOUT",
                Modifier.weight(1f)
            ) { editing = !editing }
            if (PageLayouts.isCustom(page)) {
                BrutalButton("RESET", Modifier.weight(1f), filled = false) { PageLayouts.reset(page) }
            }
        }
        BText(
            if (editing) {
                "Drag a tile to move it, even into another section. Tap the size button to cycle 1x1, 2x1, 1x2 and 2x2. SWAP, then tap another tile to trade places. X hides a tile."
            } else {
                "This is a live copy of your page. Tap Edit Layout, or press and hold a tile, to start. It is saved for this profile only."
            },
            12.sp, FontWeight.Normal, color = p.dim
        )

        LayoutSandbox(
            page = page,
            working = working,
            editing = editing,
            onCommit = { PageLayouts.save(page, it) },
            onEditChange = { editing = it }
        ) { key, cols, rows -> HomeTile(key, cols, rows) { } }

        if (hidden.isNotEmpty()) {
            SettingTitle("hidden tiles")
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                hidden.forEach { e ->
                    Chip("+ " + PageLayouts.labelOf(page, e.key), false) {
                        PageLayouts.save(page, working.map { if (it.key == e.key) it.copy(visible = true) else it })
                    }
                }
            }
        }
    }
}
