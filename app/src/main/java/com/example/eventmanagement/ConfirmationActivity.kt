package com.example.eventmanagement

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        // Get data from intent
        val name = intent.getStringExtra("name") ?: ""
        val phone = intent.getStringExtra("phone") ?: ""
        val email = intent.getStringExtra("email") ?: ""
        val eventType = intent.getStringExtra("eventType") ?: ""
        val eventDate = intent.getStringExtra("eventDate") ?: ""
        val gender = intent.getStringExtra("gender") ?: ""
        val imageUriString = intent.getStringExtra("imageUri")

        // Display data
        findViewById<TextView>(R.id.tvConfirmName).text = name
        findViewById<TextView>(R.id.tvConfirmPhone).text = phone
        findViewById<TextView>(R.id.tvConfirmEmail).text = email
        findViewById<TextView>(R.id.tvConfirmEventType).text = eventType
        findViewById<TextView>(R.id.tvConfirmDate).text = eventDate
        findViewById<TextView>(R.id.tvConfirmGender).text = gender

        // Display selected image
        if (imageUriString != null) {
            val imageUri = Uri.parse(imageUriString)
            findViewById<ImageView>(R.id.ivConfirmImage).setImageURI(imageUri)
        }

        // Back to Home button
        findViewById<Button>(R.id.btnBackHome).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}
