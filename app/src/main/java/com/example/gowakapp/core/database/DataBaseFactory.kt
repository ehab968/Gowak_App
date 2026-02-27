package com.example.gowakapp.core.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.gowakapp.data.datasource.local.FavoriteDao
import com.example.gowakapp.data.datasource.local.WeatherAlertDao
import com.example.gowakapp.data.model.FavoriteModel
import com.example.gowakapp.data.model.WeatherAlertEntity

@Database(entities = [FavoriteModel::class, WeatherAlertEntity::class], version = 9)
abstract class FavoriteWeatherDataBase : RoomDatabase() {
    abstract fun favoriteDao(): FavoriteDao

    abstract fun weatherAlertDao(): WeatherAlertDao

    companion object {
        @Volatile
        private var INSTANCE: FavoriteWeatherDataBase? = null

        fun getInstance(ctx: Context): FavoriteWeatherDataBase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    ctx.applicationContext, FavoriteWeatherDataBase::class.java, "favorite_database"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}