package com.example.budgetwise.activities

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.budgetwise.R
import android.util.Log

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val username = findViewById<EditText>(R.id.etUsername)
        val password = findViewById<EditText>(R.id.etPassword)
        val confirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val registerBtn = findViewById<Button>(R.id.btnRegister)
        val goLogin = findViewById<TextView>(R.id.tvGoLogin)

        registerBtn.setOnClickListener {

            val user = username.text.toString().trim()
            val pass = password.text.toString().trim()
            val confirm = confirmPassword.text.toString().trim()

            if (user.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (user.length < 3) {
                Toast.makeText(this, "Username too short", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (pass.length < 4) {
                Toast.makeText(this, "Password too weak", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (pass != confirm) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Account created successfully 💚", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        goLogin.setOnClickListener {
            finish()
        }
    }
}
// ---------------- REFERENCES ----------------
// MPAndroidChart Library (Graphing):
// https://github.com/PhilJay/MPAndroidChart
//
// Android Developers - Activity Lifecycle:
// https://developer.android.com/guide/components/activities/activity-lifecycle
//
// Android Toast Messages:
// https://developer.android.com/guide/topics/ui/notifiers/toasts
//
// RecyclerView Guide:
// https://developer.android.com/guide/topics/ui/layout/recyclerview