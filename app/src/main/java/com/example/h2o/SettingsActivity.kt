package com.example.h2o

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // Back button to Dashboard
        val backBtn = findViewById<ImageView>(R.id.btnBack)
        backBtn.setOnClickListener {
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Settings Options Navigation
        val btnProfile = findViewById<LinearLayout>(R.id.btnProfile)
        val btnNotifications = findViewById<LinearLayout>(R.id.btnNotifications)
        val btnWaterReminder = findViewById<LinearLayout>(R.id.btnWaterReminder)
        val btnAbout = findViewById<LinearLayout>(R.id.btnAbout)
        val btnLogout = findViewById<LinearLayout>(R.id.btnLogout)

        btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        btnNotifications.setOnClickListener {
            startActivity(Intent(this, NotificationsActivity::class.java))
        }

        btnWaterReminder.setOnClickListener {
            startActivity(Intent(this, WaterReminderActivity::class.java))
        }

        btnAbout.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }

        btnLogout.setOnClickListener {
            // Clear session or shared preferences if any
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
