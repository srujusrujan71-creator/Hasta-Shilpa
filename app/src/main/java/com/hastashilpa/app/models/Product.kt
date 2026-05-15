package com.hastashilpa.app.models

// Data class to hold product information
data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val imageRes: Int,        // Drawable resource ID
    val width: String,
    val height: String,
    val bambooPoles: String,
    val caneQuantity: String,
    val difficulty: String,
    val materialsRequired: String
)