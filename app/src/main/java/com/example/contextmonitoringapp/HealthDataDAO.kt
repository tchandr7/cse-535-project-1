package com.example.contextmonitoringapp

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

/*
File to perform Create and Delete operations on the local database

References:
https://developer.android.com/training/data-storage/room#dao
https://stackoverflow.com/a/49545016
 */

@Dao
interface HealthDataDao {
    // Add data to the database from current instance of HealthData
    @Insert
    suspend fun insert(healthData: HealthData)

    // Delete all records from the database
    // health_records is a table defined in HealthData.kt
    @Query("DELETE FROM health_records")
    suspend fun clearAllTables()
}
