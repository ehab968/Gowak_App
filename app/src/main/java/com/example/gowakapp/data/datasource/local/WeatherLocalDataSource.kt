package com.example.gowakapp.data.datasource.local

import com.example.gowakapp.data.model.FavoriteModel
import com.example.gowakapp.data.model.WeatherAlertEntity
import kotlinx.coroutines.flow.Flow


interface WeatherLocalDataSource {

    // favorite functions

    suspend fun insertFavorite(favoriteModel: FavoriteModel)

    suspend fun deleteFavorite(id: Int)

    fun getAllFavorites(): Flow<List<FavoriteModel>>

    fun getFavoriteById(id: Int): Flow<FavoriteModel>

    fun isFavorite(lat: Double, lon: Double): Flow<Boolean>


    // alert functions

    suspend fun insertAlert(alert: WeatherAlertEntity): Long

    suspend fun getAlertById(id: Long): WeatherAlertEntity?

    suspend fun deleteAlertById(id: Long)
    fun getAllAlerts(): Flow<List<WeatherAlertEntity>>
}