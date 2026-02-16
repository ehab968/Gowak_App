package com.example.gowakapp.data

import com.example.gowakapp.data.datasource.remote.WeatherRemoteDataSource
import com.example.gowakapp.data.model.WeatherResponse

class WeatherRepo {
    private val weatherRemoteDataSource = WeatherRemoteDataSource()

    suspend fun getForecast(lat: Double, lon: Double): Result<WeatherResponse> {
        return try {
            val response = weatherRemoteDataSource.getForecast(lat, lon)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to fetch forecast: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}