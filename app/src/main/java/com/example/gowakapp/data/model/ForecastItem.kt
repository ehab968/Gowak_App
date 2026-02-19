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


data class City(

    @SerializedName("id")
    val id: Int,

    @SerializedName("name")
    val name: String,

    @SerializedName("country")
    val country: String,

    @SerializedName("timezone")
    val timezone: Int,

    @SerializedName("sunrise")
    val sunrise: Long,

    @SerializedName("sunset")
    val sunset: Long
)

data class MainData(

    @SerializedName("temp")
    val temperature: Double,

    @SerializedName("feels_like")
    val feelsLike: Double,

    @SerializedName("temp_min")
    val minTemperature: Double,

    @SerializedName("temp_max")
    val maxTemperature: Double,

    @SerializedName("pressure")
    val pressure: Int,

    @SerializedName("humidity")
    val humidity: Int
)

data class WeatherData(

    @SerializedName("id")
    val id: Int,

    @SerializedName("main")
    val main: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("icon")
    val icon: String
)