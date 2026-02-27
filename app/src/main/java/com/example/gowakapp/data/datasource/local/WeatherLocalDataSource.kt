package com.example.gowakapp.data.datasource.local

import android.content.Context
import com.example.gowakapp.core.database.FavoriteWeatherDataBase
import com.example.gowakapp.data.model.FavoriteModel
import com.example.gowakapp.data.model.WeatherAlertEntity
import kotlinx.coroutines.flow.Flow

class WeatherLocalDataSource(context: Context) {

    private val favoriteDao: FavoriteDao =
        FavoriteWeatherDataBase.getInstance(context).favoriteDao()

    private val alertDao: WeatherAlertDao =
        FavoriteWeatherDataBase.getInstance(context).weatherAlertDao()

    // favorite functions
    suspend fun insertFavorite(favoriteModel: FavoriteModel) {
        favoriteDao.insertFavorite(favoriteModel)
    }

    suspend fun deleteFavorite(id: Int) {
        favoriteDao.deleteFavorite(id)
    }

    fun getAllFavorites(): Flow<List<FavoriteModel>> {
        return favoriteDao.getAllFavorites()
    }

    fun getFavoriteById(id: Int): Flow<FavoriteModel> {
        return favoriteDao.getFavoriteById(id)
    }

    fun isFavorite(lat: Double, lon: Double): Flow<Boolean> {
        return favoriteDao.isFavorite(lat, lon)
    }

    // alert functions

    suspend fun insertAlert(alert: WeatherAlertEntity): Long {
        return alertDao.insertAlert(alert)
    }

    suspend fun deleteAlert(alert: WeatherAlertEntity) {
        alertDao.deleteAlert(alert)
    }

    suspend fun deleteAlertById(id: Long) {
        alertDao.deleteAlertById(id)
    }

    fun getAllAlerts(): Flow<List<WeatherAlertEntity>> {
        return alertDao.getAllAlerts()
    }
}