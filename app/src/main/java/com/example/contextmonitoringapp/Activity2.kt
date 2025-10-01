package com.example.contextmonitoringapp

import android.os.Bundle
import android.widget.Button
import android.widget.RatingBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class Activity2 : AppCompatActivity() {

    private var heartRate: Int = 0
    private var respiratoryRate: Int = 0
    private lateinit var healthDataDao: HealthDataDao

    override fun onCreate(savedInstanceState: Bundle?) {
        // Standard setup
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_2)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Symptom Logging"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Initialize the DAO
        healthDataDao = AppDatabase.getInstance(this).healthDataDao()

        // Retrieve heart rate and respiratory rate from the Activity1
        heartRate = intent.getIntExtra("HEART_RATE", 0)
        respiratoryRate = intent.getIntExtra("RESPIRATORY_RATE", 0)

        // Configure UI elements
        val nauseaRatingBar: RatingBar = findViewById(R.id.nauseaRatingBar)
        val headacheRatingBar: RatingBar = findViewById(R.id.headacheRatingBar)
        val diarrheaRatingBar: RatingBar = findViewById(R.id.diarrheaRatingBar)
        val soreThroatRatingBar: RatingBar = findViewById(R.id.soreThroatRatingBar)
        val feverRatingBar: RatingBar = findViewById(R.id.feverRatingBar)
        val muscleAcheRatingBar: RatingBar = findViewById(R.id.muscleAcheRatingBar)
        val smellTasteRatingBar: RatingBar = findViewById(R.id.smellTasteRatingBar)
        val coughRatingBar: RatingBar = findViewById(R.id.coughRatingBar)
        val shortnessOfBreathRatingBar: RatingBar = findViewById(R.id.shortnessOfBreathRatingBar)
        val feelingTiredRatingBar: RatingBar = findViewById(R.id.feelingTiredRatingBar)
        val uploadSymptomsButton: Button = findViewById(R.id.uploadSymptomsButton)

        uploadSymptomsButton.setOnClickListener {
            val nauseaRating = nauseaRatingBar.rating.toInt()
            val headacheRating = headacheRatingBar.rating.toInt()
            val diarrheaRating = diarrheaRatingBar.rating.toInt()
            val soreThroatRating = soreThroatRatingBar.rating.toInt()
            val feverRating = feverRatingBar.rating.toInt()
            val muscleAcheRating = muscleAcheRatingBar.rating.toInt()
            val smellTasteRating = smellTasteRatingBar.rating.toInt()
            val coughRating = coughRatingBar.rating.toInt()
            val shortnessOfBreathRating = shortnessOfBreathRatingBar.rating.toInt()
            val feelingTiredRating = feelingTiredRatingBar.rating.toInt()

            val healthRecord = HealthData(
                heartRate = heartRate,
                respiratoryRate = respiratoryRate,
                nauseaRating = nauseaRating,
                headacheRating = headacheRating,
                diarrheaRating = diarrheaRating,
                soreThroatRating = soreThroatRating,
                feverRating = feverRating,
                muscleAcheRating = muscleAcheRating,
                smellTasteLossRating = smellTasteRating,
                coughRating = coughRating,
                shortnessOfBreathRating = shortnessOfBreathRating,
                feelingTiredRating = feelingTiredRating
            )

            lifecycleScope.launch {
                healthDataDao.insert(healthRecord)
                Toast.makeText(this@Activity2, "Data saved successfully!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}