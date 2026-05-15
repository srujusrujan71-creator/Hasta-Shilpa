package com.hastashilpa.app.database

import androidx.room.Entity
import androidx.room.PrimaryKey

// This is our database table
@Entity(tableName = "material_records")
data class MaterialRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val productName: String,
    val bambooPoles: Int,
    val caneQuantity: Double,
    val hoursWorked: Double,
    val dateAdded: String
)