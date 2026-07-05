package com.ultra.dictionary

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WordDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToHistory(history: SearchHistory)

    @Query("SELECT * FROM search_history ORDER BY timestamp DESC LIMIT 20")
    fun getHistory(): Flow<List<SearchHistory>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(favorite: FavoriteWord)

    @Delete
    suspend fun removeFavorite(favorite: FavoriteWord)

    @Query("SELECT * FROM favorites")
    fun getFavorites(): Flow<List<FavoriteWord>>
}