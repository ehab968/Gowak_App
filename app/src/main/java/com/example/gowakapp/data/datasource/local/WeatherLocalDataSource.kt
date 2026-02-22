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

    fun getFavoriteById(id: Int): Flow<FavoriteModel> {
        return favoriteDao.getFavoriteById(id)
    }

    fun isFavorite(lat: Double, lon: Double): Flow<Boolean> {
        return favoriteDao.isFavorite(lat, lon)
    }

}