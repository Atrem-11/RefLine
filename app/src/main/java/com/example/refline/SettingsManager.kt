package com.example.refline

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

class SettingsManager(context: Context) {

    private val preferences =
        context.applicationContext.getSharedPreferences(
            "refline_settings",
            Context.MODE_PRIVATE
        )

    fun getLanguage(): String =
        preferences.getString(
            "language", "ru"
        ) ?: "ru"

    fun setLanguage(language: String) {
        preferences.edit()
            .putString("language", language)
            .apply()

        applyLanguage()
    }

    fun isDarkTheme(): Boolean =
        preferences.getBoolean("dark_theme", false)

    fun setDarkTheme(enabled: Boolean) {
        preferences.edit()
            .putBoolean("dark_theme", enabled)
            .apply()

        applyTheme()
    }

    fun applyLanguage() {
        AppCompatDelegate.setApplicationLocales(
            LocaleListCompat.forLanguageTags(
                getLanguage()
            )
        )
    }

    fun applyTheme() {
        AppCompatDelegate.setDefaultNightMode(
            if (isDarkTheme()) {
                AppCompatDelegate.MODE_NIGHT_YES
            } else {
                AppCompatDelegate.MODE_NIGHT_NO
            }
        )
    }

    fun applySettings() {
        applyTheme()
        applyLanguage()
    }
}
