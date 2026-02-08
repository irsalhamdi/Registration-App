package com.irsalhamdi.registrationapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.activity.enableEdgeToEdge
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri

class SummaryActivity : AppCompatActivity() {

    private lateinit var user: User
    private lateinit var text_view_full_name: TextView
    private lateinit var text_view_email: TextView
    private lateinit var text_view_phone: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_summary)

        getElementById()
        retrieveUser()
        displayUser()
        setupClickListener()
    }

    private fun getElementById() {
        text_view_full_name = findViewById(R.id.text_view_full_name)
        text_view_email = findViewById(R.id.text_view_email)
        text_view_phone = findViewById(R.id.text_view_phone_number)
    }

    private fun retrieveUser() {
        user = intent.getSerializableExtra("user") as User
    }

    private fun displayUser() {
        text_view_full_name.text = user.getFullName()
        text_view_email.text = user.email
        text_view_phone.text = user.phone
    }

    private fun setupClickListener() {
        text_view_email.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO)
            intent.data = "mailto:${user.email}".toUri()
            startActivity(intent)

            finish()
        }
        text_view_phone.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = "tel:${user.phone}".toUri()
            startActivity(intent)

            finish()
        }
    }
}