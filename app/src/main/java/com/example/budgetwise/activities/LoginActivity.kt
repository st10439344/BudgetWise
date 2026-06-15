package com.example.budgetwise.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.budgetwise.R
import android.util.Log

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val username = findViewById<EditText>(R.id.etUsername)
        val password = findViewById<EditText>(R.id.etPassword)
        val loginBtn = findViewById<Button>(R.id.btnLogin)
        val goRegister = findViewById<TextView>(R.id.tvGoRegister)

        loginBtn.setOnClickListener {
            Log.d("LoginActivity", "User attempting login: $username")
            Log.d("LoginActivity", "Login successful")

            val user = username.text.toString().trim()
            val pass = password.text.toString().trim()

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // TEMP VALIDATION (we replace with Room DB later)
            if (user.length < 3 || pass.length < 4) {
                Toast.makeText(this, "Invalid credentials format", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Welcome $user 💰", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, DashboardActivity::class.java))
                finish()
            }
        }

        goRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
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
