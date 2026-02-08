package com.irsalhamdi.registrationapp

import android.content.Intent
import android.os.Bundle
import android.widget.Spinner
import android.widget.ArrayAdapter
import android.widget.EditText
import androidx.core.view.ViewCompat
import androidx.activity.enableEdgeToEdge
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {
    private lateinit var spinnerTitle: Spinner
    private lateinit var buttonCreateAccount: MaterialButton
    private lateinit var firstName: EditText
    private lateinit var lastName: EditText
    private lateinit var email: EditText
    private lateinit var phone: EditText
    private lateinit var password: EditText


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        getElementById()
        setupSpinner()
        setupButton()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun getElementById() {
        spinnerTitle = findViewById(R.id.spinner_title)
        buttonCreateAccount = findViewById(R.id.button_create_account)
        firstName = findViewById(R.id.edit_text_first_name)
        lastName = findViewById(R.id.edit_text_last_name)
        email = findViewById(R.id.edit_text_email)
        phone = findViewById(R.id.edit_text_phone)
        password = findViewById(R.id.edit_text_password)
    }

    private fun setupSpinner() {
        val titles = arrayOf("Mr", "Mrs", "Miss")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, titles)

        spinnerTitle.adapter = adapter
    }

    private fun setupButton() {
        buttonCreateAccount.setOnClickListener {
            createAccount()
        }
    }

    private fun createAccount() {
        val user = User(
            title = spinnerTitle.selectedItem.toString(),
            firstName = firstName.text.toString(),
            lastName = lastName.text.toString(),
            email = email.text.toString(),
            phone = phone.text.toString(),
            password = password.text.toString()
        )

        val intent = Intent(this, SummaryActivity::class.java)
        intent.putExtra("user", user)
        startActivity(intent)

        finish()
    }
}