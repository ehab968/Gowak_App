package com.example.gowakapp.data.datasource.remote

import com.example.gowakapp.core.network.RetrofitFactory
import com.example.gowakapp.data.model.DailyForecastResponse
import com.example.gowakapp.data.model.HourlyForecastResponse

class WeatherRemoteDataSource {

    private val apiService = RetrofitFactory.apiService

    suspend fun getHourlyForecast(
        lat: Double,
        lon: Double,
        units: String,
        language: String
    ): HourlyForecastResponse {
        return apiService.getHourlyForecast(
            latitude = lat,
            longitude = lon,
            units = units,
            language = language
        )
    }

    suspend fun getDailyForecast(
        lat: Double,
        lon: Double,
        units: String,
        language: String
    ): DailyForecastResponse {
        return apiService.getDailyForecast(
            lat = lat,
            lon = lon,
            units = units,
            language = language
        )
    }
}