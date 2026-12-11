package com.cracked.app

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Saved custom syllabi, with a button to build a new one. */
@Composable
fun SyllabusScreen(go: (Nav) -> Unit, back: () -> Unit) {
    ScreenFrame("MY SYLLABUS", back) {
        BText(
            "Studying programming for a class? Pick your language and tick only the topics in your " +
                "curriculum. You get a course with just those topics, taught from the very basics, " +
                "plus an exam and a certificate (70% to pass).",
            13.sp, FontWeight.Normal, lineHeight = 19.sp
        )
        BrutalButton("NEW SYLLABUS") { go(Nav.SyllabusNew) }

        if (AppState.syllabi.isEmpty()) {
            BText("NONE YET.", 18.sp, FontWeight.Black)
        } else {
            SectionLabel("your syllabi")
            AppState.syllabi.toList().forEach { id ->
                val c = Courses.byId(id)
                val done = c.lessons.indices.count { AppState.lessonDone(id, it) }
                val cert = AppState.certs.any { it.courseId == id }
                BrutalBox(onClick = { go(Nav.CourseHub(id)) }) {
                    androidx.compose.foundation.layout.Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                        LangMark(id, 48.dp)
                        androidx.compose.foundation.layout.Spacer(Modifier.width(12.dp))
                        androidx.compose.foundation.layout.Column {
                            BText(c.name.uppercase(), 16.sp, FontWeight.Black)
                            BText(
                                "$done/${c.lessons.size} TOPICS DONE  |  " + (if (cert) "CERTIFICATE EARNED" else "EXAM NOT PASSED"),
                                12.sp, FontWeight.Normal
                            )
                        }
                    }
                }
                BrutalButton("REMOVE THIS SYLLABUS", filled = false) { AppState.removeSyllabus(id) }
            }
        }
    }
}

private fun stage(index: Int): String = when {
    index < 3 -> "BASIC"
    index < 6 -> "CORE"
    else -> "ADVANCED"
}

/** Choose a language, then tick the topics from your curriculum. */
@Composable
fun SyllabusBuilderScreen(go: (Nav) -> Unit, back: () -> Unit) {
    var langId by remember { mutableStateOf(Courses.all[0].id) }
    val picked = remember { mutableStateListOf<Int>() }
    val course = Courses.all.first { it.id == langId }

    ScreenFrame("NEW SYLLABUS", back) {
        SectionLabel("1  language")
        Row(
            Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Courses.all.forEach { c ->
                Chip(c.name, c.id == langId) {
                    langId = c.id
                    picked.clear()
                }
            }
        }

        SectionLabel("2  topics in your curriculum")
        BText("Tap to tick. Lessons always run from easy to hard.", 12.sp, FontWeight.Normal)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            BrutalButton("ALL", Modifier.weight(1f), filled = false) {
                picked.clear()
                picked.addAll(course.lessons.indices)
            }
            BrutalButton("BASIC ONLY", Modifier.weight(1f), filled = false) {
                picked.clear()
                picked.addAll(course.lessons.indices.filter { it < 3 })
            }
            BrutalButton("CLEAR", Modifier.weight(1f), filled = false) { picked.clear() }
        }
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            course.lessons.forEachIndexed { i, lesson ->
                val on = picked.contains(i)
                Chip((if (on) "[X] " else "[ ] ") + lesson.title + "  (" + stage(i) + ")", on) {
                    if (on) picked.remove(i) else picked.add(i)
                }
            }
        }

        SectionLabel("3  create")
        BText("${picked.size} TOPIC(S) SELECTED", 13.sp, FontWeight.Black)
        if (picked.isNotEmpty() && picked.size * 4 < 10) {
            BText("With few topics the exam is short, so every answer counts.", 12.sp, FontWeight.Normal)
        }
        Spacer(Modifier.height(2.dp))
        BrutalButton("CREATE MY COURSE", enabled = picked.isNotEmpty()) {
            val id = Courses.customId(langId, picked.toList())
            AppState.addSyllabus(id)
            go(Nav.CourseHub(id))
        }
    }
}
