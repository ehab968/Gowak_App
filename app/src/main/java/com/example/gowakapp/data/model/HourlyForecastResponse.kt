package com.example.gowakapp.data.model

import com.google.gson.annotations.SerializedName

data class HourlyForecastResponse(

    @SerializedName("cod")
    val cod: String,

    @SerializedName("message")
    val message: Int,

    @SerializedName("cnt")
    val count: Int,

    @SerializedName("list")
    val forecastList: List<ForecastItem>,

    @SerializedName("city")
    val city: City
)
