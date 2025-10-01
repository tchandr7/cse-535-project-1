package com.example.contextmonitoringapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

/*
Activity 0 page for the project / app

References:
https://kotlinlang.org/docs/properties.html#late-initialized-properties-and-variables
https://developer.android.com/guide/topics/ui/notifiers/toasts
https://developer.android.com/guide/components/activities/activity-lifecycle#oncreate
https://enobongndedde.medium.com/creating-an-onclick-listener-in-kotlin-c28ce2793ea6
 */

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // --- Database Setup ---
        var healthDataDao = AppDatabase.getInstance(this).healthDataDao()

        // --- UI Setup ---
        val recordDataButton: Button = findViewById(R.id.recordDataButton)
        val deleteDataButton: Button = findViewById(R.id.deleteDataButton)

        // Go from Activity0 to Activity1 page
        recordDataButton.setOnClickListener {
            val intent = Intent(this, Activity1::class.java)
            startActivity(intent)
        }

        // NEW: Add a click listener to the delete button
        deleteDataButton.setOnClickListener {
            lifecycleScope.launch {
                healthDataDao.clearAllTables()
                Toast.makeText(this@MainActivity, "All data deleted.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}