package com.example.gowakapp.data.datasource.local

import android.content.Context
import com.example.gowakapp.core.database.FavoriteWeatherDataBase
import com.example.gowakapp.data.model.FavoriteModel
import kotlinx.coroutines.flow.Flow

class WeatherLocalDataSource(context: Context) {
    private val favoriteDao: FavoriteDao =
        FavoriteWeatherDataBase.getInstance(context).favoriteDao()

    suspend fun insertFavorite(favoriteModel: FavoriteModel) {
        favoriteDao.insertFavorite(favoriteModel)
    }

    suspend fun deleteFavorite(id: Int) {
        favoriteDao.deleteFavorite(id)
    }

    fun getAllFavorites(): Flow<List<FavoriteModel>> {
        return favoriteDao.getAllFavorites()
    }

    fun getFavorite(lat: Double, lon: Double): Flow<FavoriteModel> {
        return favoriteDao.getFavorite(lat, lon)
    }

    fun isFavorite(lat: Double, lon: Double): Flow<Boolean> {
        return favoriteDao.isFavorite(lat, lon)
    }

}