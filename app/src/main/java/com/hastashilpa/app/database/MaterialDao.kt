package com.hastashilpa.app.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

// DAO = Data Access Object
// Defines all database operations
@Dao
interface MaterialDao {

    // Insert a new record
    @Insert
    suspend fun insertRecord(record: MaterialRecord)

    // Get all records, newest first
    @Query("SELECT * FROM material_records ORDER BY id DESC")
    fun getAllRecords(): LiveData<List<MaterialRecord>>

    // Delete all records
    @Query("DELETE FROM material_records")
    suspend fun deleteAllRecords()
}