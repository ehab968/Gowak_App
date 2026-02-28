package com.example.gowakapp.core.utils

fun convertWindSpeed(speedMs: Double, windUnit: String): Double {
    return when (windUnit) {
        AppConstants.MILE_HOUR -> speedMs * 2.237
        else -> speedMs
    }
}