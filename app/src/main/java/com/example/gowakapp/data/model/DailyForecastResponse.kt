package com.example.gowakapp.data.model

data class DailyForecastResponse(
    val city: City,
    val cod: String,
    val message: Double,
    val cnt: Int,
    val list: List<DailyItem>
)
