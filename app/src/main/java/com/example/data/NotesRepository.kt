package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.notesDataStore by preferencesDataStore(name = "kalender_2027_notes")

class NotesRepository(private val context: Context) {

    val allNotes: Flow<Map<String, String>> = context.notesDataStore.data.map { prefs ->
        buildMap {
            for ((key, value) in prefs.asMap()) {
                val name = key.name
                val text = value as? String
                if (name.startsWith(PREFIX) && !text.isNullOrBlank()) {
                    put(name.removePrefix(PREFIX), text)
                }
            }
        }
    }

    suspend fun saveNote(dateKey: String, note: String) {
        val prefKey = stringPreferencesKey(PREFIX + dateKey)
        context.notesDataStore.edit { prefs ->
            val trimmed = note.trim()
            if (trimmed.isEmpty()) {
                prefs.remove(prefKey)
            } else {
                prefs[prefKey] = trimmed
            }
        }
    }

    suspend fun deleteNote(dateKey: String) {
        val prefKey = stringPreferencesKey(PREFIX + dateKey)
        context.notesDataStore.edit { prefs ->
            prefs.remove(prefKey)
        }
    }

    companion object {
        private const val PREFIX = "note_"
    }
}
