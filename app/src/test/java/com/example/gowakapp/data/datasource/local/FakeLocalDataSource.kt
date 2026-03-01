package com.example.gowakapp.data.datasource.local

import com.example.gowakapp.data.model.FavoriteModel
import com.example.gowakapp.data.model.WeatherAlertEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class FakeLocalDataSource : WeatherLocalDataSource {
    private val favorites = mutableListOf<FavoriteModel>()

    override suspend fun insertFavorite(favoriteModel: FavoriteModel) {
        favorites.add(favoriteModel)
    }

    override suspend fun deleteFavorite(id: Int) {
        favorites.removeIf { it.id == id }
    }

    override fun getAllFavorites(): Flow<List<FavoriteModel>> {
        return flowOf(favorites.toList())
    }

    override fun getFavoriteById(id: Int): Flow<FavoriteModel> {
        val favorite = favorites.find { it.id == id }
        return if (favorite != null) {
            flowOf(favorite)
        } else {
            flowOf()
        }
    }

    override fun isFavorite(
        lat: Double,
        lon: Double
    ): Flow<Boolean> {
        TODO("Not yet implemented")
    }

    override suspend fun insertAlert(alert: WeatherAlertEntity): Long {
        TODO("Not yet implemented")
    }

    override suspend fun getAlertById(id: Long): WeatherAlertEntity? {
        TODO("Not yet implemented")
    }

    override suspend fun deleteAlertById(id: Long) {
        TODO("Not yet implemented")
    }

    override fun getAllAlerts(): Flow<List<WeatherAlertEntity>> {
        TODO("Not yet implemented")
    }
}