package com.cracked.app

import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONObject

/**
 * Brings the saved data of a profile up to the format the current app version expects.
 *
 * The rules are deliberately cautious, so that updating the app can never lose anything:
 *  - A migration only adds or fills in values. It never deletes a key and never rewrites the saved
 *    certificates, so an older app version can still read the data.
 *  - The data version is written only after the steps have run.
 *  - Certificates are drawn from their saved record every time (see [CertRender]), so the new
 *    certificate design needs no change to the stored data. [parseCerts] only has to read every
 *    record from older versions, even one with a missing field.
 *
 * Nothing is kept outside the profile's own preferences, so deleting a profile still removes everything.
 */
object DataMigration {
    /** Version 1: first versioned format. */
    const val CURRENT = 1
    private const val KEY = "dataVersion"

    fun run(p: SharedPreferences) {
        val from = p.getInt(KEY, 0)
        if (from >= CURRENT) return
        val e = p.edit()
        if (from < 1) toVersion1(p, e)
        e.putInt(KEY, CURRENT)
        e.apply()
    }

    /** Problems solved before attempts were tracked get a locked-correct attempt, now saved instead of only held in memory. */
    private fun toVersion1(p: SharedPreferences, e: SharedPreferences.Editor) {
        val solved = readArray(p.getString("solved", null))
        if (solved.length() == 0) return
        val attempts = try {
            JSONObject(p.getString("attempts", null) ?: "{}")
        } catch (x: Exception) {
            return // Unreadable attempts are left as they are.
        }
        var changed = false
        for (i in 0 until solved.length()) {
            val k = solved.optString(i, "")
            if (k.isNotEmpty() && !attempts.has(k)) {
                attempts.put(k, "1|")
                changed = true
            }
        }
        if (changed) e.putString("attempts", attempts.toString())
    }

    private fun readArray(json: String?): JSONArray = try {
        JSONArray(json ?: "[]")
    } catch (x: Exception) {
        JSONArray()
    }

    /**
     * Reads the saved certificates. A damaged record is skipped, but one that only lacks a field is kept
     * with a sensible value. Records with a repeated id keep the first one.
     */
    fun parseCerts(json: String?): List<Certificate> {
        val arr = readArray(json)
        val out = ArrayList<Certificate>()
        val seen = HashSet<String>()
        for (i in 0 until arr.length()) {
            val o = arr.optJSONObject(i) ?: continue
            val id = o.optString("id", "")
            val courseId = o.optString("courseId", "")
            if (id.isBlank() || courseId.isBlank() || !seen.add(id)) continue
            val courseName = o.optString("courseName", "").ifBlank { courseId }
            out.add(
                Certificate(
                    id, courseId, courseName,
                    o.optString("holder", "").ifBlank { "Student" },
                    o.optString("email", ""),
                    o.optInt("score", 0).coerceIn(0, 100),
                    o.optLong("issued", 0L),
                    o.optString("citation", "")
                )
            )
        }
        return out
    }
}
