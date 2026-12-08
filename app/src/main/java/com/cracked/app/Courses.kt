package com.cracked.app

import java.time.LocalDate
import kotlin.random.Random

/** Multiple choice. The first option given is the correct one; the screen shuffles them. */
internal fun mc(
    prompt: String,
    right: String,
    vararg wrong: String,
    why: String,
    code: String = ""
): Question = Question(prompt, listOf(right) + wrong.toList(), right, why, code)

/** Typed answer. */
internal fun ty(prompt: String, answer: String, why: String, code: String = ""): Question =
    Question(prompt, emptyList(), answer, why, code)

object Courses {
    val all: List<Course> = listOf(
        pythonCourse().copy(exam = pythonExam()),
        javaCourse().copy(exam = javaExam()),
        javascriptCourse().copy(exam = javascriptExam()),
        htmlCourse().copy(exam = htmlExam()),
        rustCourse().copy(exam = rustExam())
    )

    fun byId(id: String): Course = all.first { it.id == id }
}

object Quiz {
    /** Five questions, the same for the whole day, drawn from the courses the user has started. */
    fun dailyItems(): List<Pair<String, Question>> {
        val started = Courses.all.filter { AppState.courseStarted(it.id) }
        val pool = (if (started.isEmpty()) Courses.all else started)
        val items = pool.flatMap { c -> c.allQuestions.map { c.id to it } }
        return items.shuffled(Random(LocalDate.now().toEpochDay())).take(5)
    }
}
