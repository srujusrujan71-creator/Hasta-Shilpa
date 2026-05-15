package com.hastashilpa.app.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Tell Room which entities (tables) this database has
@Database(entities = [MaterialRecord::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun materialDao(): MaterialDao

    companion object {
        // Singleton pattern - only one instance of database ever
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "hasta_shilpa_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}