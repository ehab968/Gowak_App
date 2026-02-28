package com.example.gowakapp.core.network

import com.example.gowakapp.data.model.DailyForecastResponse
import com.example.gowakapp.data.model.HourlyForecastResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET(ApiConstants.HOURLY_ENDPOINT)
    suspend fun getHourlyForecast(
        @Query("lat") latitude: Double,
        @Query("lon") longitude: Double,
        @Query("appid") apiKey: String = ApiConstants.API_KEY,
        @Query("units") units: String,
        @Query("lang") language: String,
        @Query("cnt") count: Int = 24
    ): HourlyForecastResponse

    @GET(ApiConstants.DAILY_ENDPOINT)
    suspend fun getDailyForecast(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("appid") apiKey: String = ApiConstants.API_KEY,
        @Query("units") units: String,
        @Query("lang") language: String,
        @Query("cnt") count: Int = 7
    ): DailyForecastResponse
}