package com.example.gowakapp.presentation.home.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.gowakapp.data.WeatherRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(val weatherRepo: WeatherRepo) : ViewModel() {
    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState

    fun getWeather(lat: Double, lon: Double) {
        _uiState.value = HomeUiState.Loading
        viewModelScope.launch {
            val result = weatherRepo.getForecast(lat, lon)
            result.onSuccess { weatherResponse ->
                _uiState.value = HomeUiState.Success(weatherResponse)
            }
            result.onFailure { ex ->
                _uiState.value = HomeUiState.Error(ex.message!!)
            }
        }
    }
}

class HomeViewModelFactory() : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val weatherRepo = WeatherRepo()
        return HomeViewModel(weatherRepo) as T
    }
}