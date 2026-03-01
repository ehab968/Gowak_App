package com.example.gowakapp.data.datasource.remote

import com.example.gowakapp.data.model.DailyForecastResponse
import com.example.gowakapp.data.model.HourlyForecastResponse

class FakeRemoteDataSource : WeatherRemoteDataSource {
    override suspend fun getHourlyForecast(
        lat: Double,
        lon: Double,
        units: String,
        language: String
    ): HourlyForecastResponse {
        TODO("Not yet implemented")
    }

    override suspend fun getDailyForecast(
        lat: Double,
        lon: Double,
        units: String,
        language: String
    ): DailyForecastResponse {
        TODO("Not yet implemented")
    }

}