package com.example.gowakapp.data.model

import com.google.gson.annotations.SerializedName

data class ForecastItem(

    @SerializedName("dt")
    val dateTimeUnix: Long,

    @SerializedName("main")
    val main: MainData,

    @SerializedName("weather")
    val weather: List<WeatherData>,

    @SerializedName("clouds")
    val clouds: Clouds,

    @SerializedName("wind")
    val wind: Wind,

    @SerializedName("visibility")
    val visibility: Int,

    @SerializedName("pop")
    val probabilityOfPrecipitation: Double,

    @SerializedName("dt_txt")
    val dateTimeText: String
)

data class Wind(

    @SerializedName("speed")
    val speed: Double,

    @SerializedName("deg")
    val degree: Int,

    @SerializedName("gust")
    val gust: Double?
)

data class Clouds(

    @SerializedName("all")
    val cloudPercentage: Int
)



