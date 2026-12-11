package com.cracked.app

/**
 * One page of a topic. Every topic is taught over several pages, from the very basics to examples.
 * Text is written in English and in Bangla. Code stays the same in both languages.
 */
data class LessonPage(
    val title: String,
    val text: String,
    val code: String,
    val titleBn: String,
    val textBn: String
)

object LessonPages {
    private val byCourse: Map<String, Map<String, List<LessonPage>>> by lazy {
        mapOf(
            "python" to PAGES_PYTHON,
            "java" to PAGES_JAVA,
            "javascript" to PAGES_JS,
            "html" to PAGES_HTML,
            "rust" to PAGES_RUST,
            "kotlin" to PAGES_KOTLIN,
            "c" to PAGES_C,
            "cpp" to PAGES_CPP
        )
    }

    /** Pages for a topic. A custom syllabus uses the pages of its base language. */
    fun of(courseId: String, lesson: Lesson): List<LessonPage> {
        val base = if (Courses.isCustom(courseId)) courseId.split("-")[1] else courseId
        val found = byCourse[base]?.get(lesson.title)
        if (!found.isNullOrEmpty()) return found
        // Fallback: build pages from the older single-page text.
        val pages = mutableListOf<LessonPage>()
        if (lesson.simple.isNotBlank()) {
            pages.add(LessonPage("In plain words", lesson.simple, "", "", ""))
        }
        pages.add(LessonPage("The details", lesson.body, lesson.code, "", ""))
        return pages
    }
}
