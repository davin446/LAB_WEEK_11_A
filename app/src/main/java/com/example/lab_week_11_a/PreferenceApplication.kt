package com.example.lab_week_11_a

import android.app.Application
import android.content.Context
import android.content.SharedPreferences

class PreferenceApplication : Application() {
    lateinit var preferenceWrapper: PreferenceWrapper
        private set

    override fun onCreate() {
        super.onCreate()
        val prefs: SharedPreferences = getSharedPreferences("prefs", Context.MODE_PRIVATE)
        preferenceWrapper = PreferenceWrapper(prefs)
    }
}
