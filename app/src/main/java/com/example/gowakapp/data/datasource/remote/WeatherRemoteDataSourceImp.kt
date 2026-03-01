package com.example.gowakapp.data.datasource.remote

import com.example.gowakapp.core.network.ApiService
import com.example.gowakapp.data.model.DailyForecastResponse
import com.example.gowakapp.data.model.HourlyForecastResponse

class WeatherRemoteDataSourceImp(private val apiService: ApiService) : WeatherRemoteDataSource {


    override suspend fun getHourlyForecast(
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

    override suspend fun getDailyForecast(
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