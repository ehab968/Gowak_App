package com.example.gowakapp.presentation.home.view_model

data class CurrentWeather(
    val weatherDescription: String = "",
    val cityName: String = "",
    val temperature: Int? = null,
)
