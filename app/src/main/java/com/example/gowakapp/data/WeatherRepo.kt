package com.example.gowakapp.data

import com.example.gowakapp.data.datasource.remote.WeatherRemoteDataSource
import com.example.gowakapp.data.model.DailyForecastResponse
import com.example.gowakapp.data.model.HourlyForecastResponse

class WeatherRepo {
    private val weatherRemoteDataSource = WeatherRemoteDataSource()

    suspend fun getHourlyForecast(lat: Double, lon: Double): HourlyForecastResponse {
        return weatherRemoteDataSource.getHourlyForecast(lat, lon)
    }

    suspend fun getDailyForecast(lat: Double, lon: Double): DailyForecastResponse {
        return weatherRemoteDataSource.getDailyForecast(lat, lon)
    }

}