package com.example.refline

import android.app.Application

class RefLineApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        SettingsManager(this).applySettings()
    }
}
