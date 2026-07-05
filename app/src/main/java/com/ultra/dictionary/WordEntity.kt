package com.ultra.dictionary

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "search_history")
data class SearchHistory(
    @PrimaryKey val word: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "favorites")
data class FavoriteWord(
    @PrimaryKey val word: String,
    val definition: String // Simplified; store serialized WordEntry if needed
)