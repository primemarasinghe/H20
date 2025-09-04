package com.example.h2o

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DashboardActivity : AppCompatActivity() {

    private var dailyGoal = 2000
    private var totalIntake = 1200

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dashboard)

        // Handle system insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Profile Image Click -> Open ProfileActivity
        findViewById<ImageView>(R.id.imgProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // Settings Image Click -> Open SettingsActivity
        findViewById<ImageView>(R.id.imgSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        // Quick Add Buttons
        findViewById<Button>(R.id.btnAdd100).setOnClickListener { addWater(100) }
        findViewById<Button>(R.id.btnAdd250).setOnClickListener { addWater(250) }
        findViewById<Button>(R.id.btnAdd500).setOnClickListener { addWater(500) }

        // Initialize Progress
        updateProgress()
    }

    private fun addWater(amount: Int) {
        totalIntake += amount
        Toast.makeText(this, "+${amount}ml added!", Toast.LENGTH_SHORT).show()
        updateProgress()
    }

    private fun updateProgress() {
        val progressBar = findViewById<ProgressBar>(R.id.progressWater)
        val percent = ((totalIntake.toDouble() / dailyGoal) * 100).toInt().coerceAtMost(100)
        progressBar.progress = percent

        findViewById<TextView>(R.id.tvTotalIntake).text = "${totalIntake}ml"

    }
}
