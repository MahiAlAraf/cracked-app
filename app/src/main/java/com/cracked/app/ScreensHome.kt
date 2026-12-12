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
        BrutalField(name, { name = it }, label = "full name", hint = "e.g. Sam Rahman", singleLine = true)
        BrutalField(
            email, { email = it }, label = "email", hint = "you@example.com",
            singleLine = true, keyboard = KeyboardType.Email
        )
        BrutalButton("START", enabled = valid) { AppState.saveProfile(name.trim(), email.trim()) }
    }
}

@Composable
internal fun StatBox(label: String, value: String, modifier: Modifier, scale: Float = 1f) {
    BrutalBox(modifier = modifier, color = LocalPalette.current.accent2, pad = 14.dp * scale) {
        BText(label, 11.sp * scale, FontWeight.Bold)
        BText(value, 24.sp * scale, FontWeight.Black)
    }
}

/** A menu card. [scale] makes the whole card bigger or smaller. [compact] stacks the icon above the text for half-width cards. */
@Composable
private fun MenuTile(
    number: String,
    title: String,
    subtitle: String,
    filled: Boolean = false,
    scale: Float = 1f,
    compact: Boolean = false,
    onClick: () -> Unit
) {
    val outer = LocalPalette.current
    val st = LocalStyle.current
    val odd = (number.filter { it.isDigit() }.toIntOrNull() ?: 0) % 2 == 1
    val tint = if (odd) outer.accent else outer.accent2
    val onTint = if (odd) outer.onAccent else outer.onAccent2
    BrutalBox(filled = filled, onClick = onClick, pad = 14.dp * scale) {
        val p = LocalPalette.current
        @Composable
        fun mark() {
            if (number.startsWith("lang:")) {
                LangMark(number.removePrefix("lang:"))
            } else Box(
                Modifier
                    .size(54.dp * scale)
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
                LineIcon(icon, if (filled) outer.fg else onTint, 30.dp * scale)
            }
        }
        if (compact) {
            Column {
                mark()
                Spacer(Modifier.height(8.dp * scale))
                BText(title, 16.sp * scale, FontWeight.Black)
                BText(subtitle, 11.sp * scale, FontWeight.Normal, color = p.dim)
            }
        } else {
            Row(verticalAlignment = Alignment.CenterVertically) {
                mark()
                Spacer(Modifier.width(14.dp * scale))
                Column {
                    BText(title, 18.sp * scale, FontWeight.Black)
                    BText(subtitle, 12.sp * scale, FontWeight.Normal, color = p.dim)
                }
            }
        }
    }
}

@Composable
fun CodeHome(go: (Nav) -> Unit) {
    ScreenFrame("CODE", null, profile = true) {
        PageItems("code") { key, s, compact ->
            when (key) {
                "stats" -> Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatBox("POINTS", "${AppState.totalPoints()}", Modifier.weight(1f), s)
                    StatBox("STREAK", "${AppState.streak}D", Modifier.weight(1f), s)
                    StatBox("CERTS", "${AppState.certs.size}", Modifier.weight(1f), s)
                }
                "learn" -> MenuTile("learn", "LEARN", "Python  Java  JavaScript  HTML  Rust  Kotlin", scale = s, compact = compact) { go(Nav.LearnMenu) }
                "compiler" -> MenuTile("compiler", "COMPILER", "Terminal for 11 languages", scale = s, compact = compact) { go(Nav.Compiler) }
                "quiz" -> {
                    val done = AppState.dailyDoneToday()
                    MenuTile(
                        "quiz", "DAILY QUIZ",
                        if (done) "[X] DONE TODAY" else "[ ] NOT DONE. +5 PTS PER ANSWER",
                        filled = !done, scale = s, compact = compact
                    ) { go(Nav.Daily) }
                }
                "cert" -> MenuTile("cert", "CERTIFICATES", "${AppState.certs.size} earned", scale = s, compact = compact) { go(Nav.Certificates) }
                else -> {}
            }
        }
    }
}

@Composable
fun StudentHome(go: (Nav) -> Unit) {
    ScreenFrame("STUDENT", null, profile = true) {
        PageItems("student") { key, s, compact ->
            when (key) {
                "pen" -> MenuTile("pen", "HANDWRITING", "Assignments in human handwriting", scale = s, compact = compact) { go(Nav.Handwriting) }
                "cover" -> MenuTile("cover", "COVER PAGE", "Cover page with your institution logo", scale = s, compact = compact) { go(Nav.CoverPage) }
                "syllabus" -> MenuTile("syllabus", "MY SYLLABUS", "Pick only your course topics. Easy lessons + certificate", scale = s, compact = compact) { go(Nav.Syllabus) }
                else -> {}
            }
        }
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
                "problem", lesson.title.uppercase(),
                "${AppState.attemptedCount(id, i)}/${lesson.problems.size} ANSWERED  |  $solved CORRECT  |  ${lesson.points} PTS EACH"
            ) { go(Nav.Practice(id, i)) }
        }
    }
}
