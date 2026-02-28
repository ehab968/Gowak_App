package com.example.gowakapp.core.alerts

import androidx.room.TypeConverter

enum class AlertType {
    ALARM,
    NOTIFICATION
}

class AlertTypeConverter {

    @TypeConverter
    fun fromType(type: AlertType): String = type.name

    @TypeConverter
    fun toType(value: String): AlertType =
        AlertType.valueOf(value)
}