package com.example.gowakapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.gowakapp.core.alerts.AlertType

@Entity(tableName = "weather_alerts")
data class WeatherAlertEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val startTime: Long,
    val endTime: Long,
    val isEnabled: Boolean = true,
    val alertType: AlertType
)
