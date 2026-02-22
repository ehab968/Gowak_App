//package com.example.gowakapp.core.utils
//
//import com.example.gowakapp.R
//
//object WeatherIconMapper {
//
//    fun fromMain(main: String?): WeatherCondition {
//        return when (main?.uppercase()) {
//            "CLEAR" -> WeatherCondition.CLEAR
//            "CLOUDS" -> WeatherCondition.CLOUDS
//            "RAIN" -> WeatherCondition.RAIN
//            "DRIZZLE" -> WeatherCondition.DRIZZLE
//            "THUNDERSTORM" -> WeatherCondition.THUNDERSTORM
//            "SNOW" -> WeatherCondition.SNOW
//            "MIST" -> WeatherCondition.MIST
//            "FOG" -> WeatherCondition.FOG
//            "HAZE" -> WeatherCondition.HAZE
//            "DUST" -> WeatherCondition.DUST
//            "SMOKE" -> WeatherCondition.SMOKE
//            else -> WeatherCondition.UNKNOWN
//        }
//    }
//
//    fun getIcon(main: String?): Int {
//        return when (fromMain(main)) {
//            WeatherCondition.CLEAR -> R.drawable.sun
//            WeatherCondition.CLOUDS -> R.drawable.cloud_cloudy
//            WeatherCondition.RAIN -> R.drawable.cloud_rain
//            WeatherCondition.DRIZZLE -> R.drawable.cloud_drizzle
//            WeatherCondition.THUNDERSTORM -> R.drawable.cloud_thunder
//            WeatherCondition.SNOW -> R.drawable.cloud_snow
//            WeatherCondition.MIST,
//            WeatherCondition.FOG,
//            WeatherCondition.HAZE -> R.drawable.cloud_fog
//
//            WeatherCondition.DUST,
//            WeatherCondition.SMOKE -> R.drawable.cloud_windy
//
//            WeatherCondition.UNKNOWN -> R.drawable.sun
//        }
//    }
//}