package com.example.gowakapp.data.datasource.remote

import com.example.gowakapp.core.network.RetrofitFactory
import com.example.gowakapp.data.model.WeatherResponse

class WeatherRemoteDataSource {

    private val apiService = RetrofitFactory.apiService

    suspend fun getHourlyForecast(lat: Double, lon: Double): WeatherResponse {
        return apiService.getHourlyForecast(
            latitude = lat,
            longitude = lon
        )
    }
}