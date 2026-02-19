package com.example.gowakapp.data.model

import com.google.gson.annotations.SerializedName

data class DailyItem(
    val dt: Long,
    val sunrise: Long,
    val sunset: Long,
    val temp: DailyTemp,
    @SerializedName("feels_like")
    val feelsLike: DailyFeelsLike,
    val pressure: Int,
    val humidity: Int,
    val weather: List<WeatherData>,
    val speed: Double,
    val deg: Int,
    val gust: Double,
    val clouds: Int,
    val pop: Double
)

data class DailyTemp(
    val day: Double,
    val min: Double,
    val max: Double,
    val night: Double,
    val eve: Double,
    val morn: Double
)

data class DailyFeelsLike(
    val day: Double,
    val night: Double,
    val eve: Double,
    val morn: Double
)
