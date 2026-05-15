package com.example.madhumarga

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HarvestActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_harvest)

        val hiveId =
            findViewById<EditText>(R.id.harvestHiveId)

        val honeyQuantity =
            findViewById<EditText>(R.id.honeyQuantity)

        val saveHarvest =
            findViewById<Button>(R.id.saveHarvest)

        val harvestResult =
            findViewById<TextView>(R.id.harvestResult)

        val honeyProgress =
            findViewById<ProgressBar>(R.id.honeyProgress)

        val progressText =
            findViewById<TextView>(R.id.progressText)

        saveHarvest.setOnClickListener {

            val hiveIdText =
                hiveId.text.toString()

            val quantityText =
                honeyQuantity.text.toString()

            if (
                hiveIdText.isNotEmpty() &&
                quantityText.isNotEmpty()
            ) {

                val quantity =
                    quantityText.toInt()

                honeyProgress.progress = quantity

                progressText.text =
                    "Progress: $quantity%"

                harvestResult.text =
                    "🍯 Harvest Saved\n\n" +
                            "Hive ID: $hiveIdText\n" +
                            "Honey: $quantityText kg"

                Toast.makeText(
                    this,
                    "Harvest Saved Successfully",
                    Toast.LENGTH_SHORT
                ).show()

                hiveId.text.clear()
                honeyQuantity.text.clear()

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