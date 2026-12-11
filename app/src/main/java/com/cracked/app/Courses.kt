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
        rustCourse().copy(exam = rustExam()),
        cCourse().copy(exam = cExam()),
        cppCourse().copy(exam = cppExam()),
        kotlinCourse().copy(exam = kotlinExam())
    )

    private val customCache = HashMap<String, Course>()

    /** Id of a syllabus the student built: my-<language>-<lesson numbers>, e.g. my-python-0-1-6. */
    fun customId(langId: String, lessonIndexes: List<Int>): String =
        "my-$langId-" + lessonIndexes.sorted().joinToString("-")

    fun isCustom(id: String): Boolean = id.startsWith("my-")

    private fun custom(id: String): Course {
        customCache[id]?.let { return it }
        val parts = id.split("-")
        val base = all.first { it.id == parts[1] }
        val lessons = parts.drop(2).mapNotNull { it.toIntOrNull() }
            .filter { it in base.lessons.indices }.sorted().map { base.lessons[it] }
        val course = Course(
            id = id,
            name = base.name + " - My Syllabus",
            tagline = "Only the topics you chose",
            lessons = lessons,
            extra = emptyList(),
            exam = lessons.flatMap { it.quiz }
        )
        customCache[id] = course
        return course
    }

    fun byId(id: String): Course = all.firstOrNull { it.id == id } ?: custom(id)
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
