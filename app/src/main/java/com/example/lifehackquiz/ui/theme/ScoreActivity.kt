package com.example.lifehackquiz.ui.theme

import android.app.AppComponentFactory
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.core.app.AppOpsManagerCompat
import com.example.lifehackquiz.MainActivity
import com.example.lifehackquiz.R

class ScoreActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        val scoreText = findViewById<TextView>(R.id.tvScore)
        val messageText = findViewById<TextView>(R.id.tvMessage)
        val restartBtn = findViewById<Button>(R.id.btnRestart)

        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", 0)

        scoreText.text = "You scored $score / $total"

        messageText.text = if (score > total / 2) {
            "Master Hacker!"
        } else {
            "Stay Safe Online!"
        }

        restartBtn.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}