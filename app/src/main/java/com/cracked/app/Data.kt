package com.cracked.app

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.*
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate

data class Question(
    val prompt: String,
    val options: List<String>,
    val answer: String,
    val explain: String,
    val code: String = ""
) {
    val isChoice: Boolean get() = options.isNotEmpty()
}

data class Lesson(
    val title: String,
    val points: Int,
    val body: String,
    val code: String,
    val problems: List<Question>,
    /** Friendly explanation with an everyday analogy, shown first. */
    val simple: String = "",
    /** Four harder questions used by the exam of a custom syllabus. Not shown as topic problems. */
    val quiz: List<Question> = emptyList()
)

data class Course(
    val id: String,
    val name: String,
    val tagline: String,
    val lessons: List<Lesson>,
    val extra: List<Question>,
    val exam: List<Question> = emptyList()
) {
    /** Easy pool used by the daily quiz. The final exam uses [exam] only. */
    val allQuestions: List<Question> get() = lessons.flatMap { it.problems } + extra
}

data class Certificate(
    val id: String,
    val courseId: String,
    val courseName: String,
    val holder: String,
    val email: String,
    val scorePercent: Int,
    val issuedMillis: Long,
    val citation: String
)

data class Award(val points: Int, val levelUp: Boolean)

val LEVEL_NAMES = listOf("BEGINNER", "NOVICE", "INTERMEDIATE", "PROFICIENT", "ADVANCED")
val LEVEL_MIN = listOf(0, 30, 80, 160, 260)

fun levelIndex(points: Int): Int {
    var level = 0
    for (i in LEVEL_MIN.indices) {
        if (points >= LEVEL_MIN[i]) level = i
    }
    return level
}

fun normalize(s: String): String = s.trim().lowercase().replace(Regex("\\s+"), "")

object AppState {
    private var prefs: SharedPreferences? = null

    /** Id of the signed-in local profile. Each profile has its own preferences file. */
    var profileId by mutableStateOf("")
    var fontId by mutableStateOf("poppins")
    /** Visual design style (see UiStyles.kt). Saved per profile. */
    var uiStyle by mutableStateOf("brutal")
    /** Custom page layout (see Layout.kt). Saved per profile. Empty means the default layout. */
    var layoutSpec by mutableStateOf("")

    var name by mutableStateOf("")
    var email by mutableStateOf("")
    var themeId by mutableStateOf("paper")
    /** Interface language: "en" or "bn". */
    var lang by mutableStateOf("en")
    var soundOn by mutableStateOf(false)
    var soundId by mutableStateOf(0)
    var vibrateOn by mutableStateOf(false)
    /** Optional profile details: phone, institution, department, studentId, location, bio. */
    val extras = mutableStateMapOf<String, String>()
    var avatarPath by mutableStateOf("")
    var avatarVersion by mutableIntStateOf(0)
    var notifyOn by mutableStateOf(true)
    var notifyHour by mutableIntStateOf(18)
    /** Which AI provider is active: anthropic, openai, gemini or custom. */
    var aiProvider by mutableStateOf("anthropic")
    var aiBaseUrl by mutableStateOf("")
    val aiKeys = mutableStateMapOf<String, String>()
    val aiModels = mutableStateMapOf<String, String>()
    var judgeUrl by mutableStateOf("https://ce.judge0.com")
    /** On: run code on the online server. Off: run on the phone when the language supports it. */
    var advancedCompile by mutableStateOf(false)
    var streak by mutableIntStateOf(0)
    var lastDaily by mutableStateOf("")

    val solved = mutableStateListOf<String>()
    val lessonsDone = mutableStateListOf<String>()
    val points = mutableStateMapOf<String, Int>()

    /** One attempt per topic problem. key -> "1|answer" (correct) or "0|answer" (wrong). Locked once present. */
    val attempts = mutableStateMapOf<String, String>()
    val certs = mutableStateListOf<Certificate>()
    /** Ids of the custom syllabi the student created (see Courses.customId). */
    val syllabi = mutableStateListOf<String>()

    /** Preferences file of a profile. The first profile keeps the file older versions used. */
    fun prefsNameOf(id: String): String = if (id == "legacy") "cracked" else "cracked_$id"

    /** Signs out: nothing of the previous profile stays in memory. */
    fun unload() {
        prefs = null
        profileId = ""
        uiStyle = "brutal"
        layoutSpec = ""
        name = ""
        email = ""
        extras.clear()
        avatarPath = ""
        avatarVersion += 1
        solved.clear()
        lessonsDone.clear()
        points.clear()
        attempts.clear()
        certs.clear()
        syllabi.clear()
        streak = 0
        lastDaily = ""
    }

    /** Loads every setting and all progress of one profile. */
    fun load(context: Context, id: String) {
        val p = context.getSharedPreferences(prefsNameOf(id), Context.MODE_PRIVATE)
        prefs = p
        profileId = id
        fontId = p.getString("fontId", "poppins") ?: "poppins"
        uiStyle = p.getString("uiStyle", "brutal") ?: "brutal"
        layoutSpec = p.getString("layoutSpec", "") ?: ""
        name = p.getString("name", "") ?: ""
        email = p.getString("email", "") ?: ""
        themeId = p.getString("theme", null) ?: (if (p.contains("dark") && p.getBoolean("dark", false)) "noir" else "paper")
        avatarPath = p.getString("avatarPath", "") ?: ""
        lang = p.getString("lang", "en") ?: "en"
        soundOn = p.getBoolean("soundOn", false)
        soundId = p.getInt("soundId", 0)
        vibrateOn = p.getBoolean("vibrateOn", false)
        extras.clear()
        val xj = safeObj(p.getString("extras", "{}"))
        for (k in xj.keys()) extras[k] = xj.optString(k, "")
        notifyOn = p.getBoolean("notifyOn", true)
        notifyHour = p.getInt("notifyHour", 18)
        aiProvider = p.getString("aiProvider", "anthropic") ?: "anthropic"
        aiBaseUrl = p.getString("aiBaseUrl", "") ?: ""
        aiKeys.clear()
        aiModels.clear()
        val kj = safeObj(p.getString("aiKeys", "{}"))
        for (k in kj.keys()) aiKeys[k] = kj.optString(k, "")
        val mj = safeObj(p.getString("aiModels", "{}"))
        for (k in mj.keys()) aiModels[k] = mj.optString(k, "")
        // Older versions stored a single Anthropic key and model.
        val oldKey = p.getString("apiKey", "") ?: ""
        if (oldKey.isNotBlank() && aiKeys["anthropic"].isNullOrBlank()) aiKeys["anthropic"] = oldKey
        val oldModel = p.getString("model", "") ?: ""
        if (oldModel.isNotBlank() && aiModels["anthropic"].isNullOrBlank()) aiModels["anthropic"] = oldModel
        advancedCompile = p.getBoolean("advancedCompile", false)
        judgeUrl = p.getString("judgeUrl", "https://ce.judge0.com") ?: "https://ce.judge0.com"
        streak = p.getInt("streak", 0)
        lastDaily = p.getString("lastDaily", "") ?: ""
        readStrings(p.getString("solved", "[]"), solved)
        readStrings(p.getString("lessonsDone", "[]"), lessonsDone)
        readStrings(p.getString("syllabi", "[]"), syllabi)
        points.clear()
        val pj = safeObj(p.getString("points", "{}"))
        for (k in pj.keys()) points[k] = pj.optInt(k, 0)
        attempts.clear()
        val aj = safeObj(p.getString("attempts", "{}"))
        for (k in aj.keys()) attempts[k] = aj.optString(k, "")
        // Problems solved before attempts were tracked count as locked-correct.
        for (k in solved) if (!attempts.containsKey(k)) attempts[k] = "1|"
        certs.clear()
        val ca = safeArr(p.getString("certs", "[]"))
        for (i in 0 until ca.length()) {
            try {
                val o = ca.getJSONObject(i)
                certs.add(
                    Certificate(
                        o.getString("id"), o.getString("courseId"), o.getString("courseName"),
                        o.getString("holder"), o.getString("email"), o.getInt("score"),
                        o.getLong("issued"), o.optString("citation", "")
                    )
                )
            } catch (e: Exception) {
                // Skip one damaged certificate and keep the rest.
            }
        }
        avatarVersion += 1
    }

    /** True when the chosen provider has a key (and, for custom, a server address). */
    val aiReady: Boolean
        get() = !aiKeys[aiProvider].isNullOrBlank() && (aiProvider != "custom" || aiBaseUrl.isNotBlank())

    private fun readStrings(json: String?, into: MutableList<String>) {
        into.clear()
        val arr = safeArr(json)
        for (i in 0 until arr.length()) {
            val v = arr.optString(i, "")
            if (v.isNotEmpty()) into.add(v)
        }
    }

    // Saved data that is damaged must never stop the app from opening, so reading is forgiving.
    private fun safeObj(json: String?): JSONObject = try {
        JSONObject(json ?: "{}")
    } catch (e: Exception) {
        JSONObject()
    }

    private fun safeArr(json: String?): JSONArray = try {
        JSONArray(json ?: "[]")
    } catch (e: Exception) {
        JSONArray()
    }

    fun saveSettings() {
        val e = prefs?.edit() ?: return
        e.putString("name", name)
        e.putString("email", email)
        e.putString("theme", themeId)
        e.putString("avatarPath", avatarPath)
        e.putString("lang", lang)
        e.putString("fontId", fontId)
        e.putString("uiStyle", uiStyle)
        e.putString("layoutSpec", layoutSpec)
        e.putBoolean("soundOn", soundOn)
        e.putInt("soundId", soundId)
        e.putBoolean("vibrateOn", vibrateOn)
        val xj = JSONObject()
        for ((k, v) in extras) xj.put(k, v)
        e.putString("extras", xj.toString())
        e.putBoolean("notifyOn", notifyOn)
        e.putInt("notifyHour", notifyHour)
        e.putString("aiProvider", aiProvider)
        e.putString("aiBaseUrl", aiBaseUrl)
        val kj = JSONObject()
        for ((k, v) in aiKeys) kj.put(k, v)
        e.putString("aiKeys", kj.toString())
        val mj = JSONObject()
        for ((k, v) in aiModels) mj.put(k, v)
        e.putString("aiModels", mj.toString())
        e.putString("judgeUrl", judgeUrl)
        e.putBoolean("advancedCompile", advancedCompile)
        e.apply()
    }

    fun saveProgress() {
        val e = prefs?.edit() ?: return
        e.putString("solved", JSONArray(solved.toList()).toString())
        e.putString("lessonsDone", JSONArray(lessonsDone.toList()).toString())
        val pj = JSONObject()
        for ((k, v) in points) pj.put(k, v)
        e.putString("points", pj.toString())
        val aj = JSONObject()
        for ((k, v) in attempts) aj.put(k, v)
        e.putString("attempts", aj.toString())
        e.putInt("streak", streak)
        e.putString("lastDaily", lastDaily)
        e.apply()
    }

    private fun saveCerts() {
        val e = prefs?.edit() ?: return
        val arr = JSONArray()
        for (c in certs) {
            arr.put(
                JSONObject()
                    .put("id", c.id).put("courseId", c.courseId).put("courseName", c.courseName)
                    .put("holder", c.holder).put("email", c.email).put("score", c.scorePercent)
                    .put("issued", c.issuedMillis).put("citation", c.citation)
            )
        }
        e.putString("certs", arr.toString())
        e.apply()
    }

    fun addSyllabus(id: String) {
        if (!syllabi.contains(id)) syllabi.add(id)
        prefs?.edit()?.putString("syllabi", JSONArray(syllabi.toList()).toString())?.apply()
    }

    fun removeSyllabus(id: String) {
        syllabi.remove(id)
        prefs?.edit()?.putString("syllabi", JSONArray(syllabi.toList()).toString())?.apply()
    }

    fun hasProfile(): Boolean = name.isNotBlank() && email.isNotBlank()

    fun saveProfile(newName: String, newEmail: String) {
        name = newName
        email = newEmail
        saveSettings()
    }

    fun applyTheme(id: String) {
        themeId = id
        saveSettings()
    }

    fun setAvatar(path: String) {
        avatarPath = path
        avatarVersion += 1
        saveSettings()
    }

    // ---- progress -------------------------------------------------------

    private fun key(cid: String, li: Int, pi: Int) = "$cid:$li:$pi"

    fun isSolved(cid: String, li: Int, pi: Int): Boolean = solved.contains(key(cid, li, pi))

    fun solvedCount(cid: String, li: Int): Int {
        val lesson = Courses.byId(cid).lessons[li]
        return lesson.problems.indices.count { isSolved(cid, li, it) }
    }

    fun pointsOf(cid: String): Int = points[cid] ?: 0

    fun totalPoints(): Int = points.values.sum()

    fun addPoints(cid: String, amount: Int): Boolean {
        val before = levelIndex(pointsOf(cid))
        points[cid] = pointsOf(cid) + amount
        saveProgress()
        return levelIndex(pointsOf(cid)) > before
    }

    /** Returns the stored attempt ("1|answer" or "0|answer") or null if this problem was never answered. */
    fun attemptOf(cid: String, li: Int, pi: Int): String? = attempts[key(cid, li, pi)]

    fun attemptedCount(cid: String, li: Int): Int {
        val lesson = Courses.byId(cid).lessons[li]
        return lesson.problems.indices.count { attempts.containsKey(key(cid, li, it)) }
    }

    /**
     * Records the one and only attempt for a topic problem. Correct answers earn the lesson's points.
     * A second call for the same problem does nothing.
     */
    fun submitProblem(cid: String, li: Int, pi: Int, correct: Boolean, given: String): Award {
        val k = key(cid, li, pi)
        if (attempts.containsKey(k)) return Award(0, false)
        attempts[k] = (if (correct) "1|" else "0|") + given
        if (!correct) {
            saveProgress()
            return Award(0, false)
        }
        solved.add(k)
        val pts = Courses.byId(cid).lessons[li].points
        val up = addPoints(cid, pts)
        return Award(pts, up)
    }

    fun lessonDone(cid: String, li: Int): Boolean = lessonsDone.contains("$cid:$li")

    fun markLessonDone(cid: String, li: Int) {
        if (!lessonDone(cid, li)) {
            lessonsDone.add("$cid:$li")
            saveProgress()
        }
    }

    fun allLessonsDone(cid: String): Boolean {
        val c = Courses.byId(cid)
        return c.lessons.indices.all { lessonDone(cid, it) }
    }

    fun courseStarted(cid: String): Boolean =
        pointsOf(cid) > 0 || lessonsDone.any { it.startsWith("$cid:") }

    /** The streak as it stands today: it is lost when yesterday's quiz was missed. */
    fun currentStreak(): Int {
        if (lastDaily.isEmpty()) return 0
        val today = LocalDate.now()
        return if (lastDaily == today.toString() || lastDaily == today.minusDays(1).toString()) streak else 0
    }

    fun dailyDoneToday(): Boolean = lastDaily == LocalDate.now().toString()

    fun completeDaily() {
        if (dailyDoneToday()) return
        val today = LocalDate.now()
        streak = if (lastDaily == today.minusDays(1).toString()) streak + 1 else 1
        lastDaily = today.toString()
        saveProgress()
    }

    fun issueCertificate(c: Certificate) {
        if (certs.none { it.courseId == c.courseId }) {
            certs.add(c)
            saveCerts()
        }
    }

    /** Deletes progress, points, streak and quiz history. Certificates are kept. */
    fun clearHistory() {
        solved.clear()
        attempts.clear()
        lessonsDone.clear()
        points.clear()
        streak = 0
        lastDaily = ""
        saveProgress()
    }
}
