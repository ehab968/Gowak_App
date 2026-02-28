package com.example.gowakapp.core.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.gowakapp.core.alerts.AlertTypeConverter
import com.example.gowakapp.data.datasource.local.FavoriteDao
import com.example.gowakapp.data.datasource.local.WeatherAlertDao
import com.example.gowakapp.data.model.FavoriteModel
import com.example.gowakapp.data.model.WeatherAlertEntity

@Database(entities = [FavoriteModel::class, WeatherAlertEntity::class], version = 10)
@TypeConverters(AlertTypeConverter::class)
abstract class AppDataBase : RoomDatabase() {
    abstract fun favoriteDao(): FavoriteDao

    abstract fun weatherAlertDao(): WeatherAlertDao

    companion object {
        @Volatile
        private var INSTANCE: AppDataBase? = null

        fun getInstance(ctx: Context): AppDataBase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    ctx.applicationContext, AppDataBase::class.java, "weather_database"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}