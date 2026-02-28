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
    suspend fun getHourlyForecast(
        lat: Double, lon: Double, units: String, language: String
    ): HourlyForecastResponse {
        return weatherRemoteDataSource.getHourlyForecast(lat, lon, units, language)
    }

    suspend fun getDailyForecast(
        lat: Double, lon: Double, units: String, language: String
    ): DailyForecastResponse {
        return weatherRemoteDataSource.getDailyForecast(lat, lon, units, language)
    }


    // local data source functions
    suspend fun addFavorite(favoriteModel: FavoriteModel) =
        localDataSource.insertFavorite(favoriteModel)

    suspend fun removeFavorite(id: Int) =
        localDataSource.deleteFavorite(id)

    fun getAllFavorites(): Flow<List<FavoriteModel>> = localDataSource.getAllFavorites()

    fun getFavoriteById(id: Int): Flow<FavoriteModel> {
        return localDataSource.getFavoriteById(id)
    }

    fun isFavorite(lat: Double, lon: Double): Flow<Boolean> {
        return localDataSource.isFavorite(lat, lon)
    }
}