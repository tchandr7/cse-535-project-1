package com.example.contextmonitoringapp

// Imports
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// --- Defining data using Room entity ---
// https://developer.android.com/training/data-storage/room/defining-data
@Entity(tableName = "health_records")
data class HealthData(

    // Required primary key definition
    @PrimaryKey(autoGenerate = true) val id: Int = 0,

    // Vital Signs Measurement
    @ColumnInfo(name = "heart_rate_in_bpm") val heartRate: Int,
    @ColumnInfo(name = "respiratory_rate_in_breaths_per_min") val respiratoryRate: Int,

    // Symptom Ratings
    @ColumnInfo(name = "nausea_rating") val nauseaRating: Int,
    @ColumnInfo(name = "headache_rating") val headacheRating: Int,
    @ColumnInfo(name = "diarrhea_rating") val diarrheaRating: Int,
    @ColumnInfo(name = "sore_throat_rating") val soreThroatRating: Int,
    @ColumnInfo(name = "fever_rating") val feverRating: Int,
    @ColumnInfo(name = "muscle_ache_rating") val muscleAcheRating: Int,
    @ColumnInfo(name = "smell_taste_loss_rating") val smellTasteLossRating: Int,
    @ColumnInfo(name = "cough_rating") val coughRating: Int,
    @ColumnInfo(name = "shortness_of_breath_rating") val shortnessOfBreathRating: Int,
    @ColumnInfo(name = "feeling_tired_rating") val feelingTiredRating: Int
)