package com.example.gowakapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteModel(

    @PrimaryKey
    val id: Int,

    val name: String,

    val latitude: Double,

    val longitude: Double,

    val temperature: Double,

    val high: Double,

    val low: Double,

    val description: String,

    val weatherIcon: String?
)