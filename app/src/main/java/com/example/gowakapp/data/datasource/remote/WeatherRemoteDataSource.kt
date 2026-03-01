package com.example.gowakapp.data.datasource.remote

import com.example.gowakapp.data.model.DailyForecastResponse
import com.example.gowakapp.data.model.HourlyForecastResponse

interface WeatherRemoteDataSource {

    suspend fun getHourlyForecast(
        lat: Double,
        lon: Double,
        units: String,
        language: String
    ): HourlyForecastResponse

    suspend fun getDailyForecast(
        lat: Double,
        lon: Double,
        units: String,
        language: String
    ): DailyForecastResponse
}