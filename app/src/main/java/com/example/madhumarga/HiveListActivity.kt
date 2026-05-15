package com.example.madhumarga

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class HiveListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hive_list)

        val hiveListText = findViewById<TextView>(R.id.hiveListText)
        val db = AppDatabase.getDatabase(this)

        lifecycleScope.launch {
            val hives = db.hiveDao().getAllHives()
            
            var displayText = ""
            for (hive in hives) {
                displayText += "Hive ID: ${hive.hiveId}\n" +
                               "Location: ${hive.location}\n\n"
            }
            
            runOnUiThread {
                if (displayText.isEmpty()) {
                    hiveListText.text = "No hives registered yet."
                } else {
                    hiveListText.text = displayText
                }
            }
        }
    }
}
