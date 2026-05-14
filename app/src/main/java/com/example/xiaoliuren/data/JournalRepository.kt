package com.example.xiaoliuren.data

import android.content.Context
import androidx.core.content.edit
import com.example.xiaoliuren.model.CastMode
import com.example.xiaoliuren.model.FocusArea
import com.example.xiaoliuren.model.JournalEntry
import org.json.JSONArray
import org.json.JSONObject
import java.time.Instant

class JournalRepository(context: Context) {
    private val preferences = context.getSharedPreferences("xiaoliuren_journal", Context.MODE_PRIVATE)

    fun load(): List<JournalEntry> {
        val raw = preferences.getString(KEY_ENTRIES, "[]").orEmpty()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (index in 0 until array.length()) {
                    add(array.getJSONObject(index).toEntry())
                }
            }.sortedByDescending { it.createdAt }
        }.getOrDefault(emptyList())
    }

    fun save(entry: JournalEntry): List<JournalEntry> {
        val next = (listOf(entry) + load()).distinctBy { it.id }
        persist(next)
        return next
    }

    fun delete(id: String): List<JournalEntry> {
        val next = load().filterNot { it.id == id }
        persist(next)
        return next
    }

    private fun persist(entries: List<JournalEntry>) {
        val array = JSONArray()
        entries.forEach { array.put(it.toJson()) }
        preferences.edit {
            putString(KEY_ENTRIES, array.toString())
        }
    }

    private fun JournalEntry.toJson(): JSONObject = JSONObject()
        .put("id", id)
        .put("question", question)
        .put("palaceName", palaceName)
        .put("tone", tone)
        .put("focus", focus.name)
        .put("mode", mode.name)
        .put("inputs", JSONArray(inputs))
        .put("advice", advice)
        .put("createdAt", createdAt.toString())

    private fun JSONObject.toEntry(): JournalEntry {
        val inputArray = getJSONArray("inputs")
        val inputs = buildList {
            for (index in 0 until inputArray.length()) {
                add(inputArray.getInt(index))
            }
        }
        return JournalEntry(
            id = getString("id"),
            question = optString("question"),
            palaceName = getString("palaceName"),
            tone = getString("tone"),
            focus = FocusArea.valueOf(getString("focus")),
            mode = CastMode.valueOf(getString("mode")),
            inputs = inputs,
            advice = getString("advice"),
            createdAt = Instant.parse(getString("createdAt")),
        )
    }

    private companion object {
        const val KEY_ENTRIES = "entries"
    }
}
