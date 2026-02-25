package com.example.gowakapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "weather_alerts")
data class WeatherAlertEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val timeInMillis: Long,
    val message: String,
    val isEnabled: Boolean = true
)
