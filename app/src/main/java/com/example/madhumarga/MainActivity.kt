package com.example.madhumarga

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val btnHive = findViewById<Button>(R.id.btnHive)
        val btnInspection = findViewById<Button>(R.id.btnInspection)
        val btnHarvest = findViewById<Button>(R.id.btnHarvest)
        val btnFlora = findViewById<Button>(R.id.btnFlora)

        val btnComparison =
            findViewById<Button>(R.id.btnComparison)

        btnHive.setOnClickListener {
            startActivity(
                Intent(this, HiveRegisterActivity::class.java)
            )
        }

        btnInspection.setOnClickListener {
            startActivity(
                Intent(this, InspectionActivity::class.java)
            )
        }

        btnHarvest.setOnClickListener {
            startActivity(
                Intent(this, HarvestActivity::class.java)
            )
        }

        btnFlora.setOnClickListener {

            startActivity(
                Intent(this, FloraActivity::class.java)
            )
        }

        btnComparison.setOnClickListener {

            startActivity(
                Intent(this, ComparisonActivity::class.java)
            )
        }
    }
}