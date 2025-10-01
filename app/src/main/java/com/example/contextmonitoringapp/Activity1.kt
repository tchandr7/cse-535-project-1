package com.example.contextmonitoringapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import java.io.BufferedReader
import java.io.InputStreamReader

class Activity1 : AppCompatActivity() {

    // --- UI Elements ---
    private lateinit var heartRateResultTextView: TextView
    private lateinit var measureHeartRateButton: Button
    private lateinit var respiratoryRateResultTextView: TextView
    private lateinit var measureRespiratoryRateButton: Button
    private lateinit var uploadSignsButton: Button

    // --- Data variables to hold results ---
    private var heartRate: Int? = null
    private var respiratoryRate: Int? = null

    // --- Activity Result Launchers ---
    private val videoPickerLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            calculateHeartRate(uri)
        } else {
            Toast.makeText(this, "No video selected.", Toast.LENGTH_SHORT).show()
        }
    }

    // Generative AI Used: Gemini (Google, September 19, 2025)
    // Purpose: Needed help writing a function to read data from a CSV file using Kotlin and returns a data format that can be used by respiratoryRateCalculator.kt
    // Prompt: "Write a Kotlin function for an Android app that reads a text file from the assets folder. The file contains one float number on each line. The function should take the filename as an argument and return a MutableList<Float>. Make sure to handle lines that are blank or not valid numbers."
    private fun readCsvFromAssets(assetName: String): MutableList<Float> {
        val data = mutableListOf<Float>()
        BufferedReader(InputStreamReader(assets.open(assetName))).useLines { lines ->
            lines.forEach { line ->
                line.toFloatOrNull()?.let { data.add(it) }
            }
        }
        return data
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_1)

        // --- Standard Setup ---
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Vitals Check (Emulator)"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // --- UI Elements Configured for Emulator Testing ---
        heartRateResultTextView = findViewById(R.id.heartRateResultTextView)
        measureHeartRateButton = findViewById(R.id.measureHeartRateButton)
        respiratoryRateResultTextView = findViewById(R.id.respiratoryRateResultTextView)
        measureRespiratoryRateButton = findViewById(R.id.measureRespiratoryRateButton)
        uploadSignsButton = findViewById(R.id.uploadSignsButton)

        // --- Button Listeners Configured for Emulator Testing ---
        measureHeartRateButton.setOnClickListener {
            videoPickerLauncher.launch("video/*")
        }
        measureRespiratoryRateButton.setOnClickListener {
            val xValues = readCsvFromAssets("data/CSVBreatheX.csv")
            val yValues = readCsvFromAssets("data/CSVBreatheY.csv")
            val zValues = readCsvFromAssets("data/CSVBreatheZ.csv")
            calculateRespiratoryRateFromFiles(xValues, yValues, zValues)
        }
        uploadSignsButton.setOnClickListener {
            val intent = Intent(this, Activity2::class.java).apply {
                putExtra("HEART_RATE", heartRate)
                putExtra("RESPIRATORY_RATE", respiratoryRate)
            }
            startActivity(intent)
        }
    }

    private fun calculateHeartRate(uri: Uri) {
        heartRateResultTextView.text = "Result: Calculating..."
        lifecycleScope.launch {
            try {
                heartRate = heartRateCalculator(uri,this@Activity1)
                heartRateResultTextView.text = "Result: $heartRate BPM"
            } catch (e: Exception) {
                heartRateResultTextView.text = "Result: Error"
                Toast.makeText(this@Activity1, "Error calculating heart rate.", Toast.LENGTH_SHORT).show()
                e.printStackTrace()
            }
        }
    }
    private fun calculateRespiratoryRateFromFiles(x: MutableList<Float>, y: MutableList<Float>, z: MutableList<Float>) {
        respiratoryRateResultTextView.text = "Result: Calculating..."
        lifecycleScope.launch {
            try{
                respiratoryRate = respiratoryRateCalculator(x, y, z)
                respiratoryRateResultTextView.text = "Result: $respiratoryRate breaths/min"
            } catch (e: Exception) {
                respiratoryRateResultTextView.text = "Result: Error"
                Toast.makeText(this@Activity1, "Error calculating respiratory rate.", Toast.LENGTH_SHORT).show()
                e.printStackTrace()
            }
        }
    }
}