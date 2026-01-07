package com.example.projectbp2.ui.model

data class Product(
    val name: String,
    val price: Int,
    val imageUrl: String,
    val stockCount: Int = 0,
    val bagCount: Int = 0,
    val badgeText: String = "",
    val badgeColor: String = "#800080" // Default purple
)
