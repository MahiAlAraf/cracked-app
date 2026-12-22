package com.cracked.app

import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OnboardingScreen() {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    val valid = name.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()
    ScreenFrame("CRACKED", null) {
        BText("LEARN CODE.\nRUN CODE.\nGET CERTIFIED.", 30.sp, FontWeight.Black, lineHeight = 36.sp)
        BText(
            "Your name and email are printed on your certificates. They are saved only on this phone.",
            13.sp, FontWeight.Normal
        )
        BrutalField(name, { name = it }, label = "full name", hint = "Mahi Vai", singleLine = true)
        BrutalField(
            email, { email = it }, label = "email", hint = "vai Email De",
            singleLine = true, keyboard = KeyboardType.Email
        )
        BrutalButton("START", enabled = valid) { AppState.saveProfile(name.trim(), email.trim()) }
    }
}

@Composable
internal fun StatBox(label: String, value: String, modifier: Modifier, scale: Float = 1f, fill: Boolean = false) {
    BrutalBox(modifier = modifier, color = LocalPalette.current.accent2, pad = 14.dp * scale, fill = fill) {
        BText(label, 11.sp * scale, FontWeight.Bold)
        BText(value, 24.sp * scale, FontWeight.Black)
    }
}

/**
 * A menu card. With [fixed] the card fills the grid cell it is given, and its content depends on the
 * size: [cols] x [rows] is 1x1 (icon and title), 2x1 (the classic wide card), 1x2 or 2x2 (bigger).
 */
@Composable
internal fun MenuTile(
    number: String,
    title: String,
    subtitle: String,
    filled: Boolean = false,
    cols: Int = 2,
    rows: Int = 1,
    fixed: Boolean = false,
    onClick: () -> Unit
) {
    val outer = LocalPalette.current
    val st = LocalStyle.current
    // A numbered badge ("num:3") always keeps the same colour; only the old numbered tiles alternate.
    val numbered = number.startsWith("num:")
    val odd = !numbered && (number.filter { it.isDigit() }.toIntOrNull() ?: 0) % 2 == 1
    val tint = if (odd) outer.accent else outer.accent2
    val onTint = if (odd) outer.onAccent else outer.onAccent2
    val wide = !fixed || (cols == 2 && rows == 1)
    val small = fixed && cols == 1 && rows == 1
    val huge = fixed && cols == 2 && rows == 2
    BrutalBox(
        modifier = if (fixed) Modifier.fillMaxSize() else Modifier,
        filled = filled,
        onClick = onClick,
        pad = if (small) 10.dp else 14.dp,
        fill = fixed
    ) {
        val p = LocalPalette.current
        @Composable
        fun mark(box: androidx.compose.ui.unit.Dp, ic: androidx.compose.ui.unit.Dp) {
            if (number.startsWith("lang:")) {
                LangMark(number.removePrefix("lang:"))
            } else if (numbered) Box(
                Modifier
                    .size(box)
                    .styledSurface(st, outer, if (filled) outer.surface else tint, st.shape(0.9f), small = true),
                contentAlignment = Alignment.Center
            ) {
                // The problem's position in the list, in the same bold type as the card titles.
                BText(number.removePrefix("num:"), (box.value * 0.5f).sp, FontWeight.Black, color = if (filled) outer.fg else onTint)
            } else Box(
                Modifier
                    .size(box)
                    .styledSurface(st, outer, if (filled) outer.surface else tint, st.shape(0.9f), small = true),
                contentAlignment = Alignment.Center
            ) {
                val icon = when (number) {
                    "learn" -> AppIcon.LEARN
                    "compiler" -> AppIcon.COMPILER
                    "quiz" -> AppIcon.QUIZ
                    "cert" -> AppIcon.CERT
                    "pen" -> AppIcon.PEN
                    "cover" -> AppIcon.COVER
                    "syllabus" -> AppIcon.SYLLABUS
                    "check" -> AppIcon.CHECK
                    "problem" -> AppIcon.PROBLEM
                    else -> AppIcon.LESSON
                }
                LineIcon(icon, if (filled) outer.fg else onTint, ic)
            }
        }
        if (wide) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = if (fixed) Modifier.fillMaxHeight() else Modifier) {
                mark(54.dp, 30.dp)
                Spacer(Modifier.width(14.dp))
                Column {
                    BText(title, 18.sp, FontWeight.Black)
                    BText(subtitle, 12.sp, FontWeight.Normal, color = p.dim)
                }
            }
        } else if (small) {
            Column {
                mark(36.dp, 22.dp)
                Spacer(Modifier.height(6.dp))
                BText(title, 14.sp, FontWeight.Black)
            }
        } else if (huge) {
            Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                mark(80.dp, 46.dp)
                Spacer(Modifier.height(12.dp))
                BText(title, 24.sp, FontWeight.Black)
                BText(subtitle, 13.sp, FontWeight.Normal, color = p.dim)
            }
        } else {
            Column {
                mark(54.dp, 30.dp)
                Spacer(Modifier.height(10.dp))
                BText(title, 16.sp, FontWeight.Black)
                BText(subtitle, 11.sp, FontWeight.Normal, color = p.dim)
            }
        }
    }
}

/** The points / streak / certificates tile, in each of its four sizes. */
@Composable
private fun StatsTile(cols: Int, rows: Int) {
    val acc2 = LocalPalette.current.accent2
    val pts = "${AppState.totalPoints()}"
    val streak = "${AppState.currentStreak()}D"
    val certs = "${AppState.certs.size}"
    if (cols == 2) {
        val big = if (rows == 2) 1.5f else 1f
        Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatBox("POINTS", pts, Modifier.weight(1f).fillMaxHeight(), big, fill = true)
            StatBox("STREAK", streak, Modifier.weight(1f).fillMaxHeight(), big, fill = true)
            StatBox("CERTS", certs, Modifier.weight(1f).fillMaxHeight(), big, fill = true)
        }
    } else {
        BrutalBox(Modifier.fillMaxSize(), color = acc2, fill = true) {
            BText("POINTS", 11.sp, FontWeight.Bold)
            BText(pts, 24.sp, FontWeight.Black)
            if (rows == 2) {
                Spacer(Modifier.height(8.dp))
                BText("STREAK", 11.sp, FontWeight.Bold)
                BText(streak, 24.sp, FontWeight.Black)
                Spacer(Modifier.height(8.dp))
                BText("CERTS", 11.sp, FontWeight.Bold)
                BText(certs, 24.sp, FontWeight.Black)
            } else {
                BText("STREAK $streak", 11.sp, FontWeight.Bold)
            }
        }
    }
}

/** One tile of the CODE or STUDENT page. [cols] x [rows] is its size in the layout grid. */
@Composable
internal fun HomeTile(key: String, cols: Int, rows: Int, go: (Nav) -> Unit) {
    when (key) {
        "stats" -> StatsTile(cols, rows)
        "learn" -> MenuTile("learn", "LEARN", "Python  Java  JavaScript  HTML  Rust  Kotlin", cols = cols, rows = rows, fixed = true) { go(Nav.LearnMenu) }
        "compiler" -> MenuTile("compiler", "COMPILER", "Terminal for 11 languages", cols = cols, rows = rows, fixed = true) { go(Nav.Compiler) }
        "quiz" -> {
            val done = AppState.dailyDoneToday()
            MenuTile(
                "quiz", "DAILY QUIZ",
                if (done) "[X] DONE TODAY" else "[ ] NOT DONE. +5 PTS PER ANSWER",
                filled = !done, cols = cols, rows = rows, fixed = true
            ) { go(Nav.Daily) }
        }
        "cert" -> MenuTile("cert", "CERTIFICATES", "${AppState.certs.size} earned", cols = cols, rows = rows, fixed = true) { go(Nav.Certificates) }
        "pen" -> MenuTile("pen", "HANDWRITING", "Assignments in human handwriting", cols = cols, rows = rows, fixed = true) { go(Nav.Handwriting) }
        "cover" -> MenuTile("cover", "COVER PAGE", "Cover page with your institution logo", cols = cols, rows = rows, fixed = true) { go(Nav.CoverPage) }
        "syllabus" -> MenuTile("syllabus", "MY SYLLABUS", "Pick only your course topics. Easy lessons + certificate", cols = cols, rows = rows, fixed = true) { go(Nav.Syllabus) }
        else -> {}
    }
}

@Composable
fun CodeHome(go: (Nav) -> Unit) {
    ScreenFrame("CODE", null, profile = true) {
        PageGrid("code") { key, cols, rows -> HomeTile(key, cols, rows, go) }
    }
}

@Composable
fun StudentHome(go: (Nav) -> Unit) {
    ScreenFrame("STUDENT", null, profile = true) {
        PageGrid("student") { key, cols, rows -> HomeTile(key, cols, rows, go) }
    }
}

@Composable
fun LearnMenuScreen(go: (Nav) -> Unit, back: () -> Unit) {
    ScreenFrame("LEARN", back) {
        BText("PICK A LANGUAGE.", 14.sp, FontWeight.Black)
        Courses.all.forEachIndexed { i, c ->
            val pts = AppState.pointsOf(c.id)
            MenuTile("lang:${c.id}", c.name.uppercase(), "${LEVEL_NAMES[levelIndex(pts)]}  |  $pts PTS") {
                go(Nav.CourseHub(c.id))
            }
        }
    }
}

@Composable
fun CourseHubScreen(id: String, go: (Nav) -> Unit, back: () -> Unit) {
    val c = Courses.byId(id)
    val pts = AppState.pointsOf(id)
    val lvl = levelIndex(pts)
    val next = LEVEL_MIN.getOrNull(lvl + 1)
    val cert = AppState.certs.firstOrNull { it.courseId == id }
    val doneCount = c.lessons.indices.count { AppState.lessonDone(id, it) }
    val unlocked = AppState.allLessonsDone(id)

    ScreenFrame(c.name, back) {
        BrutalBox(filled = true) {
            BText("LEVEL ${lvl + 1} OF 5", 12.sp)
            BText(LEVEL_NAMES[lvl], 28.sp, FontWeight.Black)
            val tail = if (next != null) "${next - pts} TO NEXT LEVEL" else "MAX LEVEL"
            BText("$pts PTS  |  $tail", 13.sp)
        }
        if (next != null) {
            BarMeter((pts - LEVEL_MIN[lvl]).toFloat() / (next - LEVEL_MIN[lvl]).toFloat())
        }
        BrutalButton("LEARNING PHASE ($doneCount/${c.lessons.size})") { go(Nav.Lessons(id)) }
        BrutalButton("TOPIC PROBLEMS", filled = false) { go(Nav.Problems(id)) }
        SectionLabel("final exam")
        if (cert != null) {
            BText("[X] CERTIFICATE EARNED. SCORE ${cert.scorePercent}%.", 13.sp)
            BrutalButton("VIEW CERTIFICATE", filled = false) { go(Nav.Certificates) }
        } else if (unlocked) {
            BText("${minOf(10, c.exam.size)} QUESTIONS. SCORE 70% OR MORE TO GET YOUR CERTIFICATE.", 13.sp, FontWeight.Normal)
            BrutalButton("TAKE THE EXAM") { go(Nav.Exam(id)) }
        } else {
            BText("LOCKED. COMPLETE ALL ${c.lessons.size} LESSONS FIRST.", 13.sp, FontWeight.Normal)
            BrutalButton("EXAM LOCKED", enabled = false) { }
        }
    }
}

@Composable
fun LessonsScreen(id: String, go: (Nav) -> Unit, back: () -> Unit) {
    val c = Courses.byId(id)
    ScreenFrame("${c.name} LESSONS", back) {
        c.lessons.forEachIndexed { i, lesson ->
            val done = AppState.lessonDone(id, i)
            MenuTile(if (done) "check" else "lesson", lesson.title.uppercase(), if (done) "[X] COMPLETE" else "[ ] NOT STARTED") {
                go(Nav.LessonView(id, i))
            }
        }
    }
}

@Composable
fun LessonViewScreen(id: String, li: Int, go: (Nav) -> Unit, back: () -> Unit) {
    val c = Courses.byId(id)
    val lesson = c.lessons[li]
    val pages = remember(id, li) { LessonPages.of(id, lesson) }
    var page by rememberSaveable(id, li) { mutableIntStateOf(0) }
    if (page > pages.lastIndex) page = pages.lastIndex
    val bn = AppState.lang == "bn"
    val cur = pages[page]
    val last = page == pages.lastIndex
    ScreenFrame(lesson.title, back) {
        BText(
            if (bn) "টপিক ${li + 1} / ${c.lessons.size}   |   পৃষ্ঠা ${page + 1} / ${pages.size}"
            else "TOPIC ${li + 1} OF ${c.lessons.size}   |   PAGE ${page + 1} OF ${pages.size}",
            12.sp
        )
        PageDots(pages.size, page)
        val title = if (bn && cur.titleBn.isNotBlank()) cur.titleBn else cur.title
        val text = if (bn && cur.textBn.isNotBlank()) cur.textBn else cur.text
        BrutalBox(filled = page == 0) {
            BText(title, 18.sp, FontWeight.Black)
        }
        BText(text, 15.sp, FontWeight.Normal, lineHeight = 24.sp)
        if (cur.code.isNotBlank()) CodeBlock(cur.code)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            BrutalButton("PREVIOUS", Modifier.weight(1f), filled = false, enabled = page > 0, size = 13.sp) { page -= 1 }
            if (!last) {
                BrutalButton("NEXT", Modifier.weight(1f), size = 13.sp) { page += 1 }
            }
        }
        if (last) {
            BrutalButton("MARK COMPLETE") {
                AppState.markLessonDone(id, li)
                back()
            }
            BrutalButton("COMPLETE + TRY PROBLEMS", filled = false) {
                AppState.markLessonDone(id, li)
                go(Nav.Practice(id, li))
            }
        }
    }
}

@Composable
private fun PageDots(total: Int, current: Int) {
    val p = LocalPalette.current
    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        for (i in 0 until total) {
            Box(
                Modifier
                    .size(if (i == current) 14.dp else 10.dp)
                    .background(if (i <= current) p.accent else p.surface, androidx.compose.foundation.shape.CircleShape)
                    .border(2.dp, p.fg, androidx.compose.foundation.shape.CircleShape)
            )
        }
    }
}

@Composable
fun ProblemsScreen(id: String, go: (Nav) -> Unit, back: () -> Unit) {
    val c = Courses.byId(id)
    ScreenFrame("${c.name} PROBLEMS", back) {
        c.lessons.forEachIndexed { i, lesson ->
            val solved = AppState.solvedCount(id, i)
            MenuTile(
                "num:${i + 1}", lesson.title.uppercase(),
                "${AppState.attemptedCount(id, i)}/${lesson.problems.size} ANSWERED  |  $solved CORRECT  |  ${lesson.points} PTS EACH"
            ) { go(Nav.Practice(id, i)) }
        }
    }
}
