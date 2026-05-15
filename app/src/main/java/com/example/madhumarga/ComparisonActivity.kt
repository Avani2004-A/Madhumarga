package com.example.madhumarga

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ComparisonActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_comparison)

        val previousYear =
            findViewById<EditText>(R.id.previousYear)

        val currentYear =
            findViewById<EditText>(R.id.currentYear)

        val compareButton =
            findViewById<Button>(R.id.compareButton)

        val comparisonResult =
            findViewById<TextView>(R.id.comparisonResult)

        compareButton.setOnClickListener {

            val previous =
                previousYear.text.toString()

            val current =
                currentYear.text.toString()

            if (
                previous.isNotEmpty() &&
                current.isNotEmpty()
            ) {

                val previousValue =
                    previous.toInt()

                val currentValue =
                    current.toInt()

                val difference =
                    currentValue - previousValue

                val result = when {

                    difference > 0 ->
                        "📈 Increase of $difference kg"

                    difference < 0 ->
                        "📉 Decrease of ${-difference} kg"

                    else ->
                        "➖ No change in harvest"
                }

                comparisonResult.text =
                    result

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