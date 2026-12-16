package com.example.playlistmaker

import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlin.collections.toMutableList

class SearchHistory(private val prefs: SharedPreferences) {
    private val gson = Gson()
    private val key = "reading_history_key"
    fun getHistory(): List<Track> {
        val json = prefs.getString(key, null) ?: return emptyList()
        val type = object : TypeToken<List<Track>>() {}.type
        return gson.fromJson(json, type) ?: emptyList()
    }

    fun saveTrack(track: Track){
        val history = getHistory().toMutableList()
        history.removeAll { it.trackId == track.trackId }
        history.add(0, track)
            if (history.size > 10) {
                history.removeAt(10)
            }
            val json = gson.toJson(history)
        prefs.edit().putString(key, json).apply()
    }

        fun clearHistory() {
            prefs.edit().remove(key).apply()
        }
    }
