package com.example.smsforwarder

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val emailInput = findViewById<EditText>(R.id.emailInput)
        val subjectInput = findViewById<EditText>(R.id.subjectInput)
        val forwardSwitch = findViewById<Switch>(R.id.forwardSwitch)
        val saveBtn = findViewById<Button>(R.id.saveBtn)

        val prefs = getSharedPreferences("settings", MODE_PRIVATE)

        emailInput.setText(prefs.getString("email", ""))
        subjectInput.setText(prefs.getString("subject", "Forwarded SMS"))
        forwardSwitch.isChecked = prefs.getBoolean("enabled", false)

        saveBtn.setOnClickListener {
            prefs.edit()
                .putString("email", emailInput.text.toString())
                .putString("subject", subjectInput.text.toString())
                .putBoolean("enabled", forwardSwitch.isChecked)
                .apply()

            Toast.makeText(this, "Settings Saved", Toast.LENGTH_SHORT).show()
        }
    }
}
