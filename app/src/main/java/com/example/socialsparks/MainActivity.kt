package com.example.socialsparks

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import android.view.animation.AlphaAnimation

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputTime = findViewById<EditText>(R.id.inputTime)
        val resultText = findViewById<TextView>(R.id.resultText)
        val btnSuggest = findViewById<Button>(R.id.btnSuggest)
        val btnReset = findViewById<Button>(R.id.btnReset)
        val fadeIn = AlphaAnimation(0f, 1f)
        fadeIn.duration = 500
        resultText.startAnimation(fadeIn)

        btnSuggest.setOnClickListener {
            val time = inputTime.text.toString().trim().lowercase()

            Toast.makeText(this, "Finding your spark", Toast.LENGTH_SHORT).show()

            val suggestion = when (time) {
                "morning" -> "Send a 'Good morning' text to a family member"
                "mid-morning" -> "Reach out to a colleague with a 'Thank you'"
                "afternoon" -> "Share a funny meme with a friend"
                "snack time" -> "Send a 'Thinking of you' message"
                "dinner" -> "Call someone for a 5 minute chat"
                "night" -> "Comment on a friend's post"
                else -> "Invalid output. Please enter a valid time of day."
            }

            resultText.text = suggestion

        }
        btnReset.setOnClickListener {
            inputTime.text.clear()
            resultText.text = ""

        }
    }
}