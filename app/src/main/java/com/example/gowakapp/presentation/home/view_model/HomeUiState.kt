package com.example.gowakapp.presentation.home.view_model

import com.example.gowakapp.data.model.WeatherResponse

sealed class HomeUiState {
    object Loading : HomeUiState()

    data class Success(
        val data: WeatherResponse
    ) : HomeUiState()

    data class Error(
        val message: String
    ) : HomeUiState()
}