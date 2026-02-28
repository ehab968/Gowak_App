package com.example.gowakapp.presentation.alert.viewmodel

import com.example.gowakapp.data.model.WeatherAlertEntity

sealed class AlertState {
    object Loading : AlertState()
    data class Success(val data: List<WeatherAlertEntity>) : AlertState()
    data class Error(val message: String) : AlertState()
}