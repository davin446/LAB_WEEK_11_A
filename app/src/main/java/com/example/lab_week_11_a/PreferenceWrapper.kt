package com.example.lab_week_11_a

import android.content.SharedPreferences
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

class PreferenceWrapper(private val sharedPreferences: SharedPreferences) {

    // LiveData to notify observers when stored text changes
    private val textLiveData = MutableLiveData<String>()

    init {
        // Register listener so wrapper updates LiveData when prefs change
        sharedPreferences.registerOnSharedPreferenceChangeListener { _, key ->
            when (key) {
                KEY_TEXT -> {
                    textLiveData.postValue(sharedPreferences.getString(KEY_TEXT, "") ?: "")
                }
            }
        }
    }

    // Save text into SharedPreferences
    fun saveText(text: String) {
        sharedPreferences.edit()
            .putString(KEY_TEXT, text)
            .apply()
    }

    // Expose LiveData of text (initial value pushed)
    fun getText(): LiveData<String> {
        textLiveData.postValue(sharedPreferences.getString(KEY_TEXT, "") ?: "")
        return textLiveData
    }

    companion object {
        const val KEY_TEXT = "keyText"
    }
}
