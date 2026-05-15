package com.example.madhumarga

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class HiveRegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hive_register)

        val hiveIdInput = findViewById<EditText>(R.id.hiveId)
        val locationInput = findViewById<EditText>(R.id.location)
        val saveHive = findViewById<Button>(R.id.saveHive)

        val db = AppDatabase.getDatabase(this)

        saveHive.setOnClickListener {
            val hiveIdText = hiveIdInput.text.toString()
            val locationText = locationInput.text.toString()

            if (hiveIdText.isNotEmpty() && locationText.isNotEmpty()) {
                lifecycleScope.launch {
                    val newHive = Hive(hiveId = hiveIdText, location = locationText)
                    db.hiveDao().insertHive(newHive)

                    runOnUiThread {
                        Toast.makeText(
                            this@HiveRegisterActivity,
                            "Hive Saved Successfully",
                            Toast.LENGTH_SHORT
                        ).show()

                        hiveIdInput.text.clear()
                        locationInput.text.clear()
                        startActivity(
                            Intent(this@HiveRegisterActivity, HiveListActivity::class.java)
                        )
                    }
                }
            } else {
                Toast.makeText(
                    this,
                    "Please enter all fields",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
