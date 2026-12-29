package com.example.refline

import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SettingsActivity : AppCompatActivity() {

    private lateinit var settingsManager: SettingsManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_settings)

        settingsManager = SettingsManager(this)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.settingsRoot)
        ) { view, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        findViewById<Button>(
            R.id.settingsBackButton
        ).setOnClickListener {
            finish()
        }

        setupLanguage()
        setupTheme()
    }

    private fun setupLanguage() {

        val languageGroup = findViewById<RadioGroup>(
            R.id.languageGroup
        )

        languageGroup.check(
            if (settingsManager.getLanguage() == "en") {
                R.id.radioEnglish
            } else {
                R.id.radioRussian
            }
        )

        languageGroup.setOnCheckedChangeListener {
                _, checkedId ->

            val language =
                if (checkedId == R.id.radioEnglish) {
                    "en"
                } else {
                    "ru"
                }

            if (language != settingsManager.getLanguage()) {
                settingsManager.setLanguage(language)
            }
        }
    }

    private fun setupTheme() {

        val themeGroup = findViewById<RadioGroup>(
            R.id.themeGroup
        )

        themeGroup.check(
            if (settingsManager.isDarkTheme()) {
                R.id.radioDark
            } else {
                R.id.radioLight
            }
        )

        themeGroup.setOnCheckedChangeListener {
                _, checkedId ->

            val enabled =
                checkedId == R.id.radioDark

            if (enabled != settingsManager.isDarkTheme()) {
                settingsManager.setDarkTheme(enabled)
            }
        }
    }
}
