package com.example.gowakapp.presentation.home.view_model

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.gowakapp.data.WeatherRepo
import com.example.gowakapp.data.model.DailyForecastResponse
import com.example.gowakapp.data.model.HourlyForecastResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(val weatherRepo: WeatherRepo) : ViewModel() {
    private val _hourlyState =
        MutableStateFlow<HomeUiState<HourlyForecastResponse>>(HomeUiState.Loading)
    val hourlyState: StateFlow<HomeUiState<HourlyForecastResponse>> = _hourlyState
    private val _dailyState =
        MutableStateFlow<HomeUiState<DailyForecastResponse>>(HomeUiState.Loading)

    val dailyState: StateFlow<HomeUiState<DailyForecastResponse>> = _dailyState

    private var currentLat: Double? = null
    private var currentLon: Double? = null

    fun getHourlyWeather(lat: Double, lon: Double) {
        currentLat = lat
        currentLon = lon

        _hourlyState.value = HomeUiState.Loading
        viewModelScope.launch {
            try {
                val data = weatherRepo.getHourlyForecast(lat, lon)
                _hourlyState.value = HomeUiState.Success(data)
            } catch (e: Exception) {
                _hourlyState.value = HomeUiState.Error(e.message ?: "")
            }
        }
    }


    fun getDailyWeather(lat: Double, lon: Double) {

        _dailyState.value = HomeUiState.Loading

        viewModelScope.launch {
            try {
                val data = weatherRepo.getDailyForecast(lat, lon)
                _dailyState.value = HomeUiState.Success(data)
            } catch (e: Exception) {
                _dailyState.value =
                    HomeUiState.Error(e.message ?: "")
            }
        }
    }

    fun loadWeather(lat: Double, lon: Double) {
        getHourlyWeather(lat, lon)
        getDailyWeather(lat, lon)
    }

    fun reloadWeather() {
        Log.d("TAG", "reloadWeather: currentLat=$currentLat, currentLon=$currentLon")
        getHourlyWeather(currentLat ?: return, currentLon ?: return)
    }

}


class HomeViewModelFactory() : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val weatherRepo = WeatherRepo()
        return HomeViewModel(weatherRepo) as T
    }
}