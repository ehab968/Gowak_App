package com.example.gowakapp.data.datasource.remote

import com.example.gowakapp.core.network.RetrofitFactory
import com.example.gowakapp.data.model.WeatherResponse
import retrofit2.Response

class WeatherRemoteDataSource {

    private val apiService = RetrofitFactory.apiService

    suspend fun getForecast(lat: Double, lon: Double): Response<WeatherResponse> {
        return apiService.getForecast(
            latitude = lat,
            longitude = lon
        )
    }
}