package com.example.contextmonitoringapp

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/*
This function returns an instance of the AppDatabase.

This code was adapted from a Medium article:
https://medium.com/@biz.vishalbarot/a-step-by-step-guide-to-android-room-database-585ae375aae5
 */
@Database(entities = [HealthData::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun healthDataDao(): HealthDataDao
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        fun getInstance(context: Context): AppDatabase {
            // synchronized block ensures that only one thread can execute this code at a time
           return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                        context.applicationContext,
                        AppDatabase::class.java,
                        "health_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}