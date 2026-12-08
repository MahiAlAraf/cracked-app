package com.cracked.app

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Read-only view of a problem that was already answered. It cannot be answered again. */
@Composable
private fun LockedQuestion(q: Question, attempt: String, nextLabel: String, onNext: () -> Unit) {
    val correct = attempt.startsWith("1")
    val given = attempt.substringAfter("|", "")
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        BText("[LOCKED] ALREADY ANSWERED", 12.sp, FontWeight.Black)
        BText(q.prompt, 17.sp, FontWeight.Black)
        if (q.code.isNotBlank()) CodeBlock(q.code)
        BrutalBox(filled = correct) {
            BText(if (correct) "YOU GOT IT RIGHT." else "YOU GOT IT WRONG.", 15.sp, FontWeight.Black)
            if (given.isNotEmpty()) BText("YOUR ANSWER: $given", 13.sp, FontWeight.Normal)
            BText("CORRECT ANSWER: ${q.answer}", 13.sp, FontWeight.Bold)
            BText(q.explain, 13.sp, FontWeight.Normal)
        }
        BrutalButton(nextLabel, onClick = onNext)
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
            val last = idx == lesson.problems.lastIndex
            BText("PROBLEM ${idx + 1} OF ${lesson.problems.size}  |  ${lesson.points} PTS  |  ONE ATTEMPT", 12.sp)
            key(idx) {
                // Read once when this problem appears, so answering it does not swap the view mid-way.
                val earlier = remember { AppState.attemptOf(cid, li, idx) }
                if (earlier != null) {
                    LockedQuestion(q, earlier, if (last) "FINISH" else "NEXT PROBLEM") {
                        if (last) done = true else idx++
                    }
                } else {
                    QuestionView(
                        q = q,
                        nextLabel = if (last) "FINISH" else "NEXT PROBLEM",
                        extra = banner,
                        onChecked = { ok, given ->
                            val award = AppState.submitProblem(cid, li, idx, ok, given)
                            gained += award.points
                            banner = when {
                                !ok -> "NO POINTS. THIS PROBLEM IS NOW LOCKED."
                                award.levelUp -> "+${award.points} PTS. LEVEL UP: ${LEVEL_NAMES[levelIndex(AppState.pointsOf(cid))]}!"
                                else -> "+${award.points} PTS. LOCKED."
                            }
                        },
                        onNext = {
                            banner = ""
                            if (last) done = true else idx++
                        }
                    )
                }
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
