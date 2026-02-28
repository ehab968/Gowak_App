package com.example.gowakapp.data.datasource.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.gowakapp.data.model.WeatherAlertEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WeatherAlertDao {
    @Insert
    suspend fun insertAlert(alert: WeatherAlertEntity): Long

    @Query("SELECT * FROM weather_alerts WHERE id = :id")
    suspend fun getAlertById(id: Long): WeatherAlertEntity?

    @Query("DELETE FROM weather_alerts WHERE id = :id")
    suspend fun deleteAlertById(id: Long)

    @Query("SELECT * FROM weather_alerts")
    fun getAllAlerts(): Flow<List<WeatherAlertEntity>>
}