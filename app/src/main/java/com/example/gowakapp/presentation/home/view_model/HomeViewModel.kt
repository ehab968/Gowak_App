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
import java.net.SocketTimeoutException
import java.net.UnknownHostException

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
        _hourlyState.value = HomeUiState.Loading
        viewModelScope.launch {
            try {
                val data = weatherRepo.getHourlyForecast(lat, lon)
                _hourlyState.value = HomeUiState.Success(data)
            } catch (e: Exception) {

                when (e) {

                    is UnknownHostException -> {
                        _hourlyState.value = HomeUiState.NoInternet
                    }

                    is SocketTimeoutException -> {
                        _hourlyState.value =
                            HomeUiState.Error("Connection Timeout")
                    }

                    else -> {
                        _hourlyState.value =
                            HomeUiState.Error(e.message ?: "Something went wrong")
                    }
                }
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

                when (e) {

                    is UnknownHostException -> {
                        _dailyState.value = HomeUiState.NoInternet
                    }

                    is SocketTimeoutException -> {
                        _dailyState.value =
                            HomeUiState.Error("Connection Timeout")
                    }

                    else -> {
                        _dailyState.value =
                            HomeUiState.Error(e.message ?: "Something went wrong")
                    }
                }
            }
        }
    }

    fun loadWeather(lat: Double, lon: Double) {
        currentLat = lat
        currentLon = lon
        Log.d("MAP_TEST", "New Lat: $lat, New Lon: $lon")
        getHourlyWeather(lat, lon)
        getDailyWeather(lat, lon)
    }

    fun loadInitialWeather(lat: Double, lon: Double) {
        if (currentLat == null && currentLon == null) {
            loadWeather(lat, lon)
        }
    }

    fun reloadWeather() {
        Log.d("TAG", "reloadWeather: currentLat=$currentLat, currentLon=$currentLon")
        loadWeather(currentLat ?: return, currentLon ?: return)
    }

}


class HomeViewModelFactory() : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val weatherRepo = WeatherRepo()
        return HomeViewModel(weatherRepo) as T
    }
}