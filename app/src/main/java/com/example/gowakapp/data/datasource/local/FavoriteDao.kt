package com.example.gowakapp.data.datasource.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.gowakapp.data.model.FavoriteModel
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteModel)

    @Query("SELECT * FROM favorites")
    fun getAllFavorites(): Flow<List<FavoriteModel>>

    @Query("DELETE FROM favorites WHERE id = :id")
    suspend fun deleteFavorite(id: Int)

    @Query(
        "SELECT * FROM favorites WHERE latitude = :lat AND longitude = :lon LIMIT 1"
    )
    fun getFavorite(lat: Double, lon: Double): Flow<FavoriteModel>

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE latitude = :lat AND longitude = :lon)")
    fun isFavorite(lat: Double, lon: Double): Flow<Boolean>
}