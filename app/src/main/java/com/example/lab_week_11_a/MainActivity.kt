package com.example.lab_week_11_a

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Get PreferenceWrapper from application
        val preferenceWrapper = (application as PreferenceApplication).preferenceWrapper

        // Create ViewModel with factory to pass constructor parameter
        val preferenceViewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return PreferenceViewModel(preferenceWrapper) as T
            }
        })[PreferenceViewModel::class.java]

        // Observe text LiveData and update TextView when changed
        val textView = findViewById<TextView>(R.id.activity_main_text_view)
        preferenceViewModel.getText().observe(this) { text ->
            textView.text = text
        }

        // Save text on button click
        val editText = findViewById<EditText>(R.id.activity_main_edit_text)
        findViewById<Button>(R.id.activity_main_button).setOnClickListener {
            val input = editText.text.toString()
            preferenceViewModel.saveText(input)
            // optional: clear input
            editText.text.clear()
        }
    }
}
