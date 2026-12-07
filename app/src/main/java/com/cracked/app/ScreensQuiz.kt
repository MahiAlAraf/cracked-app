package com.cracked.app

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun QuestionView(
    q: Question,
    nextLabel: String,
    extra: String,
    onChecked: (Boolean) -> Unit,
    onNext: () -> Unit
) {
    val options = remember(q) { q.options.shuffled() }
    var selected by remember(q) { mutableStateOf<String?>(null) }
    var typed by remember(q) { mutableStateOf("") }
    var checked by remember(q) { mutableStateOf(false) }
    var correct by remember(q) { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        BText(q.prompt, 17.sp, FontWeight.Black)
        if (q.code.isNotBlank()) CodeBlock(q.code)
        if (q.isChoice) {
            options.forEach { opt ->
                val isSelected = selected == opt
                val mark = when {
                    checked && opt == q.answer -> "[OK] "
                    checked && isSelected -> "[NO] "
                    isSelected -> "[X] "
                    else -> "[ ] "
                }
                BrutalBox(
                    filled = isSelected && !checked,
                    onClick = if (checked) null else ({ selected = opt })
                ) {
                    BText(mark + opt, 14.sp)
                }
            }
        } else {
            BrutalField(
                typed, { if (!checked) typed = it },
                label = "your answer", hint = "type here", singleLine = true
            )
        }
        if (!checked) {
            val ready = if (q.isChoice) selected != null else typed.isNotBlank()
            BrutalButton("CHECK", enabled = ready) {
                correct = if (q.isChoice) selected == q.answer else normalize(typed) == normalize(q.answer)
                checked = true
                onChecked(correct)
            }
        } else {
            BrutalBox(filled = correct) {
                BText(if (correct) "CORRECT." else "WRONG. ANSWER: ${q.answer}", 15.sp, FontWeight.Black)
                BText(q.explain, 13.sp, FontWeight.Normal)
                if (extra.isNotEmpty()) BText(extra, 13.sp, FontWeight.Black)
            }
            BrutalButton(nextLabel, onClick = onNext)
        }
    }
}

@Composable
fun QuizFlow(
    items: List<Pair<String, Question>>,
    onAnswered: (String, Boolean) -> Unit,
    onFinished: (Int) -> Unit
) {
    var idx by remember { mutableIntStateOf(0) }
    var right by remember { mutableIntStateOf(0) }
    val cid = items[idx].first
    val q = items[idx].second
    BText("QUESTION ${idx + 1} OF ${items.size}", 12.sp)
    BarMeter(idx.toFloat() / items.size)
    key(idx) {
        QuestionView(
            q = q,
            nextLabel = if (idx == items.lastIndex) "FINISH" else "NEXT",
            extra = "",
            onChecked = { ok ->
                if (ok) right++
                onAnswered(cid, ok)
            },
            onNext = {
                if (idx == items.lastIndex) onFinished(right) else idx++
            }
        )
    }
}

@Composable
fun PracticeScreen(cid: String, li: Int, back: () -> Unit) {
    val lesson = Courses.byId(cid).lessons[li]
    var idx by remember { mutableIntStateOf(0) }
    var gained by remember { mutableIntStateOf(0) }
    var done by remember { mutableStateOf(false) }
    var banner by remember { mutableStateOf("") }

    ScreenFrame(lesson.title, back) {
        if (!done) {
            val q = lesson.problems[idx]
            BText("PROBLEM ${idx + 1} OF ${lesson.problems.size}  |  ${lesson.points} PTS", 12.sp)
            key(idx) {
                QuestionView(
                    q = q,
                    nextLabel = if (idx == lesson.problems.lastIndex) "FINISH" else "NEXT PROBLEM",
                    extra = banner,
                    onChecked = { ok ->
                        banner = if (ok) {
                            val award = AppState.awardProblem(cid, li, idx)
                            gained += award.points
                            when {
                                award.points == 0 -> "ALREADY SOLVED BEFORE. NO NEW POINTS."
                                award.levelUp -> "+${award.points} PTS. LEVEL UP: ${LEVEL_NAMES[levelIndex(AppState.pointsOf(cid))]}!"
                                else -> "+${award.points} PTS"
                            }
                        } else {
                            ""
                        }
                    },
                    onNext = {
                        banner = ""
                        if (idx == lesson.problems.lastIndex) done = true else idx++
                    }
                )
            }
        } else {
            val pts = AppState.pointsOf(cid)
            BrutalBox(filled = true) {
                BText("TOPIC DONE", 22.sp, FontWeight.Black)
                BText("+$gained PTS THIS SESSION", 14.sp)
                BText("${LEVEL_NAMES[levelIndex(pts)]}  |  $pts PTS TOTAL", 14.sp)
            }
            BrutalButton("BACK") { back() }
        }
    }
}

@Composable
fun DailyScreen(back: () -> Unit) {
    var phase by remember { mutableIntStateOf(if (AppState.dailyDoneToday()) 2 else 0) }
    var score by remember { mutableIntStateOf(-1) }
    var earned by remember { mutableIntStateOf(0) }
    val items = remember { Quiz.dailyItems() }

    ScreenFrame("DAILY QUIZ", back) {
        when (phase) {
            0 -> {
                BText("5 QUESTIONS. +5 PTS FOR EVERY CORRECT ANSWER.", 15.sp, FontWeight.Black)
                BText("Questions come from the languages you have started. One quiz per day.", 13.sp, FontWeight.Normal)
                BText("STREAK: ${AppState.streak} DAYS", 14.sp)
                BrutalButton("START") { phase = 1 }
            }
            1 -> QuizFlow(
                items = items,
                onAnswered = { cid, ok ->
                    if (ok) {
                        AppState.addPoints(cid, 5)
                        earned += 5
                    }
                },
                onFinished = { right ->
                    score = right
                    AppState.completeDaily()
                    phase = 2
                }
            )
            else -> {
                BrutalBox(filled = true) {
                    if (score >= 0) {
                        BText("SCORE $score/${items.size}", 26.sp, FontWeight.Black)
                        BText("+$earned PTS", 15.sp)
                    } else {
                        BText("DONE FOR TODAY", 26.sp, FontWeight.Black)
                        BText("Come back tomorrow.", 14.sp, FontWeight.Normal)
                    }
                    BText("STREAK: ${AppState.streak} DAYS", 15.sp)
                }
                BrutalButton("BACK") { back() }
            }
        }
    }
}

@Composable
fun ExamScreen(cid: String, go: (Nav) -> Unit, back: () -> Unit) {
    val course = Courses.byId(cid)
    val scope = rememberCoroutineScope()
    var phase by remember { mutableIntStateOf(0) }
    var percent by remember { mutableIntStateOf(0) }
    var issuing by remember { mutableStateOf(false) }
    val items = remember { course.allQuestions.shuffled().take(10).map { cid to it } }

    ScreenFrame("${course.name} EXAM", back) {
        if (!AppState.allLessonsDone(cid)) {
            BText("LOCKED. COMPLETE ALL LESSONS FIRST.", 15.sp, FontWeight.Black)
            BrutalButton("BACK") { back() }
        } else when (phase) {
            0 -> {
                BText("${items.size} QUESTIONS. PASS MARK 70%.", 16.sp, FontWeight.Black)
                BText("Pass and your certificate is issued with the name and email from your profile. You can retake the exam any time.", 13.sp, FontWeight.Normal)
                BrutalButton("START EXAM") { phase = 1 }
            }
            1 -> QuizFlow(
                items = items,
                onAnswered = { _, _ -> },
                onFinished = { right ->
                    percent = right * 100 / items.size
                    phase = 2
                    if (percent >= 70 && AppState.certs.none { it.courseId == cid }) {
                        issuing = true
                        scope.launch {
                            val citation = Ai.citation(AppState.name, course.name, percent)
                            AppState.issueCertificate(
                                Certificate(
                                    id = CertRender.newId(),
                                    courseId = cid,
                                    courseName = course.name,
                                    holder = AppState.name,
                                    email = AppState.email,
                                    scorePercent = percent,
                                    issuedMillis = System.currentTimeMillis(),
                                    citation = citation
                                )
                            )
                            issuing = false
                        }
                    }
                }
            )
            else -> {
                val passed = percent >= 70
                BrutalBox(filled = passed) {
                    BText(if (passed) "PASSED" else "NOT YET", 28.sp, FontWeight.Black)
                    BText("SCORE $percent%  |  NEED 70%", 14.sp)
                }
                if (passed) {
                    if (issuing) {
                        BText("ISSUING CERTIFICATE...", 14.sp)
                    } else {
                        BText("[X] CERTIFICATE SAVED PERMANENTLY.", 14.sp)
                        BrutalButton("VIEW CERTIFICATE") { go(Nav.Certificates) }
                    }
                } else {
                    BText("Review the lessons and try again.", 13.sp, FontWeight.Normal)
                }
                BrutalButton("BACK TO COURSE", filled = false) { back() }
            }
        }
    }
}

@Composable
private fun CertCard(c: Certificate) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val p = LocalPalette.current
    var status by remember { mutableStateOf("") }
    val preview = remember(c.id) { CertRender.bitmap(c, 1f).asImageBitmap() }
    val date = SimpleDateFormat("d MMM yyyy", Locale.ENGLISH).format(Date(c.issuedMillis))

    BrutalBox {
        Image(
            bitmap = preview,
            contentDescription = "Certificate preview",
            modifier = Modifier.fillMaxWidth().border(2.dp, p.fg),
            contentScale = ContentScale.FillWidth
        )
        Spacer(Modifier.height(10.dp))
        BText(c.courseName.uppercase(), 18.sp, FontWeight.Black)
        BText("SCORE ${c.scorePercent}%  |  $date  |  ${c.id}", 12.sp, FontWeight.Normal)
        Spacer(Modifier.height(10.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("PDF", "DOCS", "IMAGE").forEach { fmt ->
                BrutalButton(fmt, Modifier.weight(1f), filled = false) {
                    scope.launch {
                        val file = withContext(Dispatchers.Default) { CertRender.file(c, fmt) }
                        status = Files.saveAll(ctx, listOf(file))
                    }
                }
            }
        }
        if (status.isNotEmpty()) BText(status, 12.sp, FontWeight.Normal)
    }
}

@Composable
fun CertificatesScreen(back: () -> Unit) {
    ScreenFrame("CERTIFICATES", back) {
        if (AppState.certs.isEmpty()) {
            BText("NONE YET.", 20.sp, FontWeight.Black)
            BText("Finish every lesson in a language, then pass its exam with 70% or more.", 13.sp, FontWeight.Normal)
        } else {
            BText("SAVED PERMANENTLY. DOWNLOAD ANY TIME.", 12.sp)
            AppState.certs.forEach { CertCard(it) }
        }
    }
}
