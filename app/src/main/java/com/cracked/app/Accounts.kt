package com.cracked.app

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import org.json.JSONArray
import org.json.JSONObject
import java.security.MessageDigest

/** One local profile shown on the profile picker. Stored only on this phone. */
data class LocalProfile(
    val id: String,
    val name: String,
    val email: String,
    /** Empty when the profile has no password. */
    val pwHash: String,
    val salt: String,
    /** When true, tapping the profile signs in without asking for the password. */
    val quick: Boolean
) {
    val hasPassword: Boolean get() = pwHash.isNotEmpty()
}

/**
 * Several people can use the app on one phone. Each profile has its own preferences file, so
 * progress, points, syllabi, certificates and settings never mix. Passwords are stored as a salted hash.
 */
object Accounts {
    val profiles = mutableStateListOf<LocalProfile>()
    val activeId = mutableStateOf<String?>(null)

    /** Theme of the profile picker. Empty means follow the phone's light or dark setting. */
    val loginTheme = mutableStateOf("")
    /** Look of the profile picker: the UI style that was active when someone last used the app. */
    val loginStyle = mutableStateOf("")
    private var registry: android.content.SharedPreferences? = null
    private var ready = false

    fun init(ctx: Context) {
        if (ready) return
        val reg = ctx.getSharedPreferences("cracked_accounts", Context.MODE_PRIVATE)
        registry = reg
        loginTheme.value = reg.getString("loginTheme", "") ?: ""
        loginStyle.value = reg.getString("loginStyle", "") ?: ""
        profiles.clear()
        try {
            val arr = JSONArray(reg.getString("profiles", "[]") ?: "[]")
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val id = o.optString("id", "")
                if (id.isEmpty()) continue
                profiles.add(
                    LocalProfile(
                        id, o.optString("name", ""), o.optString("email", ""),
                        o.optString("pw", ""), o.optString("salt", ""), o.optBoolean("quick", false)
                    )
                )
            }
        } catch (e: Exception) {
            // A damaged list must not stop the app. The picker will simply start empty.
        }
        // Someone who used an older version already has a profile in the original file.
        if (profiles.isEmpty()) {
            val old = ctx.getSharedPreferences("cracked", Context.MODE_PRIVATE)
            val oldName = old.getString("name", "") ?: ""
            if (oldName.isNotBlank()) {
                profiles.add(LocalProfile("legacy", oldName, old.getString("email", "") ?: "", "", "", true))
                persist()
            }
        }
        ready = true
        // Open straight into the app when the profile used last may sign in without asking:
        // it has no password, or its quick login (save password) is on. Signing out clears this.
        val active = reg.getString("active", null)
        val prof = if (active != null) find(active) else null
        if (prof != null && (!prof.hasPassword || prof.quick)) {
            try {
                AppState.load(ctx, prof.id)
                activeId.value = prof.id
            } catch (e: Exception) {
                AppState.unload()
                activeId.value = null
            }
        }
    }

    private fun persist() {
        val arr = JSONArray()
        for (p in profiles) {
            arr.put(
                JSONObject().put("id", p.id).put("name", p.name).put("email", p.email)
                    .put("pw", p.pwHash).put("salt", p.salt).put("quick", p.quick)
            )
        }
        registry?.edit()?.putString("profiles", arr.toString())?.apply()
    }

    private fun hash(password: String, salt: String): String {
        val md = MessageDigest.getInstance("SHA-256")
        val bytes = md.digest((salt + ":" + password).toByteArray(Charsets.UTF_8))
        return bytes.joinToString("") { "%02x".format(it) }
    }

    private fun newSalt(): String = java.util.UUID.randomUUID().toString().replace("-", "")

    fun setLoginTheme(themeId: String) {
        loginTheme.value = themeId
        registry?.edit()?.putString("loginTheme", themeId)?.apply()
    }

    fun setLoginStyle(styleId: String) {
        loginStyle.value = styleId
        registry?.edit()?.putString("loginStyle", styleId)?.apply()
    }

    fun find(id: String): LocalProfile? = profiles.firstOrNull { it.id == id }

    fun passwordOk(p: LocalProfile, password: String): Boolean =
        !p.hasPassword || hash(password, p.salt) == p.pwHash

    /** Creates a profile, signs in and returns it. [password] may be empty for no password. */
    fun create(ctx: Context, name: String, email: String, password: String, quick: Boolean): LocalProfile {
        val id = "p" + System.currentTimeMillis()
        val salt = if (password.isEmpty()) "" else newSalt()
        val prof = LocalProfile(id, name, email, if (password.isEmpty()) "" else hash(password, salt), salt, quick)
        profiles.add(prof)
        persist()
        AppState.load(ctx, id)
        AppState.saveProfile(name, email)
        activeId.value = id
        registry?.edit()?.putString("last", id)?.putString("active", id)?.apply()
        setLoginStyle(AppState.uiStyle)
        return prof
    }

    fun signIn(ctx: Context, id: String) {
        AppState.load(ctx, id)
        activeId.value = id
        registry?.edit()?.putString("last", id)?.putString("active", id)?.apply()
        setLoginStyle(AppState.uiStyle)
    }

    /** The profile used last, so the daily reminder can still work when the app is closed. */
    fun lastUsed(): String? {
        val id = registry?.getString("last", null)
        return if (id != null && find(id) != null) id else profiles.firstOrNull()?.id
    }

    fun signOut() {
        if (activeId.value != null) setLoginStyle(AppState.uiStyle)
        AppState.unload()
        activeId.value = null
        registry?.edit()?.remove("active")?.apply()
    }

    /** Keeps the picker's name and email in step with edits made in Settings. */
    fun syncNames() {
        val id = activeId.value ?: return
        val i = profiles.indexOfFirst { it.id == id }
        if (i >= 0) {
            profiles[i] = profiles[i].copy(name = AppState.name, email = AppState.email)
            persist()
        }
    }

    fun setQuick(id: String, quick: Boolean) {
        val i = profiles.indexOfFirst { it.id == id }
        if (i >= 0) {
            profiles[i] = profiles[i].copy(quick = quick)
            persist()
        }
    }

    /** Sets, changes or (with an empty string) removes the password. */
    fun setPassword(id: String, password: String) {
        val i = profiles.indexOfFirst { it.id == id }
        if (i < 0) return
        val salt = if (password.isEmpty()) "" else newSalt()
        profiles[i] = profiles[i].copy(
            pwHash = if (password.isEmpty()) "" else hash(password, salt), salt = salt
        )
        persist()
    }

    fun delete(ctx: Context, id: String) {
        profiles.removeAll { it.id == id }
        persist()
        if (registry?.getString("active", null) == id) registry?.edit()?.remove("active")?.apply()
        ctx.deleteSharedPreferences(AppState.prefsNameOf(id))
        java.io.File(ctx.filesDir, "avatar_$id.jpg").delete()
        java.io.File(ctx.filesDir, "signature_$id.png").delete()
    }
}

private val GENERIC_TLDS = setOf(
    "com", "org", "net", "edu", "gov", "mil", "int", "info", "biz", "name", "pro", "io", "co", "ai", "me",
    "dev", "app", "xyz", "online", "tech", "site", "store", "cloud", "email", "live", "blog", "shop",
    "club", "top", "link", "page", "space", "website", "digital", "network", "world", "life", "today",
    "academy", "school", "education", "ac", "tv", "cc", "ws"
)

private val COUNTRY_TLDS = (
    "ad ae af ag ai al am ao aq ar as at au aw ax az ba bb bd be bf bg bh bi bj bm bn bo br bs bt bw by bz " +
        "ca cd cf cg ch ci ck cl cm cn co cr cu cv cw cy cz de dj dk dm do dz ec ee eg er es et eu fi fj fk fm fo fr " +
        "ga gd ge gf gg gh gi gl gm gn gp gq gr gt gu gw gy hk hn hr ht hu id ie il im in iq ir is it je jm jo jp " +
        "ke kg kh ki km kn kp kr kw ky kz la lb lc li lk lr ls lt lu lv ly ma mc md me mg mh mk ml mm mn mo mp mq mr ms mt " +
        "mu mv mw mx my mz na nc ne nf ng ni nl no np nr nu nz om pa pe pf pg ph pk pl pm pn pr ps pt pw py qa re ro rs ru rw " +
        "sa sb sc sd se sg sh si sk sl sm sn so sr ss st sv sx sy sz tc td tg th tj tk tl tm tn to tr tt tv tw tz " +
        "ua ug uk us uy uz va vc ve vg vi vn vu wf ws ye yt za zm zw"
    ).split(" ").toSet()

private val EMAIL_SHAPE = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+$")

/**
 * Strict check: the address must have a normal shape and end in a real top-level domain
 * (for example .com, .edu, .bd). Made-up endings such as ".ok" are rejected.
 */
fun isValidEmail(raw: String): Boolean {
    val email = raw.trim()
    if (!EMAIL_SHAPE.matches(email)) return false
    val local = email.substringBefore("@")
    val domain = email.substringAfter("@")
    if (local.startsWith(".") || local.endsWith(".") || local.contains("..")) return false
    if (domain.contains("..") || domain.startsWith("-")) return false
    val labels = domain.split(".")
    if (labels.any { it.isEmpty() || it.startsWith("-") || it.endsWith("-") }) return false
    val tld = labels.last().lowercase()
    return tld in GENERIC_TLDS || tld in COUNTRY_TLDS
}

const val EMAIL_ERROR = "That email is not valid. Use a real address such as name@gmail.com (the ending must be a real domain like .com, .edu or .bd)."
