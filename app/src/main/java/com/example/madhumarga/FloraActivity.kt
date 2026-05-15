package com.example.madhumarga

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class FloraActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_flora)

        val monthSpinner =
            findViewById<Spinner>(R.id.monthSpinner)

        val checkFlowers =
            findViewById<Button>(R.id.checkFlowers)

        val flowerResult =
            findViewById<TextView>(R.id.flowerResult)

        val months = arrayOf(
            "January",
            "February",
            "March",
            "April",
            "May",
            "June"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            months
        )

        monthSpinner.adapter = adapter

        checkFlowers.setOnClickListener {

            val selectedMonth =
                monthSpinner.selectedItem.toString()

            val flowers = when(selectedMonth) {

                "January" ->
                    "🌻 Sunflower blooming"

                "February" ->
                    "🌼 Mustard flowers blooming"

                "March" ->
                    "🌳 Neem flowers blooming"

                "April" ->
                    "🥭 Mango blossoms blooming"

                "May" ->
                    "🌺 Wild forest flowers blooming"

                else ->
                    "🌸 Mixed seasonal flowers blooming"
            }

            flowerResult.text = flowers
        }
    }
}