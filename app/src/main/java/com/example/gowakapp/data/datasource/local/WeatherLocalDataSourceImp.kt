package com.example.gowakapp.data.datasource.local

import com.example.gowakapp.data.model.FavoriteModel
import com.example.gowakapp.data.model.WeatherAlertEntity
import kotlinx.coroutines.flow.Flow

class WeatherLocalDataSourceImp(
    private val favoriteDao: FavoriteDao,
    private val alertDao: WeatherAlertDao
) : WeatherLocalDataSource {

    // favorite functions
    override suspend fun insertFavorite(favoriteModel: FavoriteModel) {
        favoriteDao.insertFavorite(favoriteModel)
    }

    override suspend fun deleteFavorite(id: Int) {
        favoriteDao.deleteFavorite(id)
    }

    override fun getAllFavorites(): Flow<List<FavoriteModel>> {
        return favoriteDao.getAllFavorites()
    }

    override fun getFavoriteById(id: Int): Flow<FavoriteModel> {
        return favoriteDao.getFavoriteById(id)
    }

    override fun isFavorite(lat: Double, lon: Double): Flow<Boolean> {
        return favoriteDao.isFavorite(lat, lon)
    }

    // alert functions

    override suspend fun insertAlert(alert: WeatherAlertEntity): Long {
        return alertDao.insertAlert(alert)
    }

    override suspend fun getAlertById(id: Long): WeatherAlertEntity? {
        return alertDao.getAlertById(id)
    }

    override suspend fun deleteAlertById(id: Long) {
        alertDao.deleteAlertById(id)
    }

    override fun getAllAlerts(): Flow<List<WeatherAlertEntity>> {
        return alertDao.getAllAlerts()
    }
}