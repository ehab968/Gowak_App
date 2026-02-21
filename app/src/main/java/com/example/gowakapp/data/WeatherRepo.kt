package com.example.gowakapp.data

import android.content.Context
import com.example.gowakapp.data.datasource.local.WeatherLocalDataSource
import com.example.gowakapp.data.datasource.remote.WeatherRemoteDataSource
import com.example.gowakapp.data.model.DailyForecastResponse
import com.example.gowakapp.data.model.FavoriteModel
import com.example.gowakapp.data.model.HourlyForecastResponse
import kotlinx.coroutines.flow.Flow

class WeatherRepo(context: Context) {
    private val weatherRemoteDataSource = WeatherRemoteDataSource()
    private val localDataSource = WeatherLocalDataSource(context)

    // remote data source functions
    suspend fun getHourlyForecast(lat: Double, lon: Double): HourlyForecastResponse {
        return weatherRemoteDataSource.getHourlyForecast(lat, lon)
    }

    suspend fun getDailyForecast(lat: Double, lon: Double): DailyForecastResponse {
        return weatherRemoteDataSource.getDailyForecast(lat, lon)
    }

    // local data source functions
    suspend fun addFavorite(favoriteModel: FavoriteModel) =
        localDataSource.insertFavorite(favoriteModel)

    suspend fun removeFavorite(id: Int) =
        localDataSource.deleteFavorite(id)

    fun getAllFavorites(): Flow<List<FavoriteModel>> = localDataSource.getAllFavorites()

    fun getFavorite(lat: Double, lon: Double): Flow<FavoriteModel> {
        return localDataSource.getFavorite(lat, lon)
    }

    fun isFavorite(lat: Double, lon: Double): Flow<Boolean> {
        return localDataSource.isFavorite(lat, lon)
    }
}