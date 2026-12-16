package com.example.playlistmaker

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate

class App: Application() {
    var savedTheme = false
    override fun onCreate() {
        super.onCreate()
        val sharedPrefs = getSharedPreferences("theme_prefs", MODE_PRIVATE)
        savedTheme = sharedPrefs.getBoolean("dark_theme", false)
        switchTheme(savedTheme)
    }
        fun switchTheme(darkThemeEnabled: Boolean) {
            savedTheme = darkThemeEnabled
            AppCompatDelegate.setDefaultNightMode(
                if (darkThemeEnabled) {
                    AppCompatDelegate.MODE_NIGHT_YES
                } else {
                    AppCompatDelegate.MODE_NIGHT_NO
                }
            )
        }
    }


