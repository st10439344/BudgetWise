package com.example.budgetwise.activities

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.budgetwise.R
import android.util.Log

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val username = intent.getStringExtra("username") ?: "User"

        val welcome = findViewById<TextView>(R.id.tvWelcome)
        val budget = findViewById<TextView>(R.id.tvBudget)
        val spent = findViewById<TextView>(R.id.tvSpent)
        val remaining = findViewById<TextView>(R.id.tvRemaining)

        // SAMPLE DATA (later replaced with Room DB)
        val totalBudget = 5000
        val totalSpent = 1250
        val balance = totalBudget - totalSpent

        welcome.text = "Welcome, $username 💚"
        budget.text = "Budget: R$totalBudget"
        spent.text = "Spent: R$totalSpent"
        remaining.text = "Remaining: R$balance"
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