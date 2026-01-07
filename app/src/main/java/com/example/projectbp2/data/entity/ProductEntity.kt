package com.example.projectbp2.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val price: Int,
    val imageUrl: String,
    val description: String,
    var unit: Int // Jumlah unit yang tersedia
)
