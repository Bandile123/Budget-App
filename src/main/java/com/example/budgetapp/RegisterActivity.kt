package com.example.budgetapp

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val registerBtn = findViewById<Button>(R.id.registerBtn)
        registerBtn.setOnClickListener {
            val user = User(usernameInput.text.toString(), emailInput.text.toString(), passwordInput.text.toString())
            db.userDao().insert(user)
            Toast.makeText(this, "Account Registered!", Toast.LENGTH_SHORT).show()
        }

    }
}