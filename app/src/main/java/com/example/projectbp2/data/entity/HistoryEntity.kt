package com.example.projectbp2.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "history")
data class HistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val transactionDate: Long, // timestamp
    val totalPrice: Int,
    val itemsSummary: String // e.g. "Kulkas (1), TV (1)"
)
