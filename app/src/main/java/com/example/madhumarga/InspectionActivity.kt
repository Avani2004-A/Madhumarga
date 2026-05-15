package com.example.madhumarga

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class InspectionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_inspection)

        val queenPresent = findViewById<CheckBox>(R.id.queenCheck)
        val pestsFound = findViewById<CheckBox>(R.id.pestsCheck)

        val activitySpinner = findViewById<Spinner>(R.id.activitySpinner)

        val checkButton = findViewById<Button>(R.id.checkStatus)

        val resultText = findViewById<TextView>(R.id.resultText)

        val activityLevels = arrayOf(
            "Low",
            "Medium",
            "High"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            activityLevels
        )

        activitySpinner.adapter = adapter

        checkButton.setOnClickListener {

            val queenExists = queenPresent.isChecked
            val pestsExist = pestsFound.isChecked

            val activityLevel =
                activitySpinner.selectedItem.toString()

            val result = when {

                !queenExists ->
                    "⚠ Queen bee missing! Hive danger!"

                pestsExist ->
                    "⚠ Pests detected! Immediate action needed!"

                activityLevel == "Low" ->
                    "⚠ Low activity detected! Inspect hive."

                else ->
                    "✅ Hive is healthy"
            }

            resultText.text = result
        }
    }
}