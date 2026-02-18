package com.example.gowakapp.core.network

import com.example.gowakapp.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET(ApiConstants.HOURLY_ENDPOINT)
    suspend fun getHourlyForecast(
        @Query("lat") latitude: Double,
        @Query("lon") longitude: Double,
        @Query("appid") apiKey: String = ApiConstants.API_KEY,
        @Query("units") units: String = "metric",
        @Query("lang") language: String = "en",
        @Query("cnt") count: Int = 24
    ): WeatherResponse
}