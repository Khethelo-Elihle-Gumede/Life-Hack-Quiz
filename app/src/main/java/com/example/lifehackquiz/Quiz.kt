package com.example.lifehackquiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import com.example.lifehackquiz.ui.theme.ScoreActivity
import org.w3c.dom.Text
import kotlin.time.Instant

class Quiz : ComponentActivity() {

    private lateinit var questionText: TextView
    private lateinit var feedbackText: TextView
    private var currentIndex = 0
    private var score = 0

    private val questions = arrayOf(
        "Drinking water improves focus" to true,
        "Putting phone in rice fixes water damage" to false,
        "Cold showers boost alertness" to true,
        "Cracking knuckles causes arthritis" to false,
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        questionText = findViewById(R.id.tvQuestion)
        feedbackText = findViewById(R.id.tvFeedback)

        val btnTrue = findViewById<Button>(R.id.btnTrue)
        val btnFalse = findViewById<Button>(R.id.btnFalse)
        val btnNext = findViewById<Button>(R.id.btnNext)

        loadQuestion()

        btnTrue.setOnClickListener {  checkAnswer(true) }
        btnFalse.setOnClickListener { checkAnswer(false) }

        btnNext.setOnClickListener {
            currentIndex ++
            if (currentIndex <  questions.size) {
                loadQuestion()
                feedbackText.text = ""
            } else {
                val intent = Intent( this, ScoreActivity::class.java)
                intent.putExtra("score" , score)
                intent.putExtra("total" , questions.size)
                startActivity(intent)
                finish()
            }
        }
    }
    private fun loadQuestion() {
        questionText.text =
            questions[currentIndex].first
    }

    private fun checkAnswer(answer: Boolean) {
        val correct = questions[currentIndex].second

        if (answer == correct) {
            feedbackText.text = "Correct!"
            score++
        } else {
            feedbackText.text = "Wrong!"
        }
    }
}