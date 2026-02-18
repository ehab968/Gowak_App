package com.example.gowakapp.data

import com.example.gowakapp.data.datasource.remote.WeatherRemoteDataSource
import com.example.gowakapp.data.model.WeatherResponse

class WeatherRepo {
    private val weatherRemoteDataSource = WeatherRemoteDataSource()

    suspend fun getHourlyForecast(lat: Double, lon: Double): WeatherResponse {
        return weatherRemoteDataSource.getHourlyForecast(lat, lon)
    }
}