package com.example.gowakapp.presentation.home.view_model

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.gowakapp.R
import com.example.gowakapp.core.utils.AppConstants
import com.example.gowakapp.data.WeatherRepo
import com.example.gowakapp.data.datastore.SettingsDataStore
import com.example.gowakapp.data.model.DailyForecastResponse
import com.example.gowakapp.data.model.FavoriteModel
import com.example.gowakapp.data.model.HourlyForecastResponse
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class HomeViewModel(val weatherRepo: WeatherRepo, val dataStore: SettingsDataStore) : ViewModel() {
    private val _hourlyState =
        MutableStateFlow<HomeUiState<HourlyForecastResponse>>(HomeUiState.Loading)
    val hourlyState: StateFlow<HomeUiState<HourlyForecastResponse>> = _hourlyState
    private val _dailyState =
        MutableStateFlow<HomeUiState<DailyForecastResponse>>(HomeUiState.Loading)

    val dailyState: StateFlow<HomeUiState<DailyForecastResponse>> = _dailyState

    private val _currentCityId = MutableStateFlow<Int?>(null)
    val currentFavorite: StateFlow<FavoriteModel?> =
        _currentCityId
            .filterNotNull()
            .flatMapLatest { id ->
                weatherRepo.getFavoriteById(id)
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                null
            )


    val windUnitState = dataStore.windUnitFlow.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        AppConstants.METER_SEC
    )

    val isFavorite: StateFlow<Boolean> = currentFavorite
        .map { it != null }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            false
        )

    private val _currentWeatherState = MutableStateFlow(CurrentWeather())
    val currentWeatherState: StateFlow<CurrentWeather> = _currentWeatherState

    private val _favoriteEvent = MutableSharedFlow<Int>()
    val favoriteEvent = _favoriteEvent

    private var currentLat: Double? = null
    private var currentLon: Double? = null
    private lateinit var favoriteModel: FavoriteModel


    init {
        viewModelScope.launch {
            combine(dataStore.unitsFlow, dataStore.languageFlow) { units, language ->
                Pair(units, language)
            }
                .distinctUntilChanged()
                .collect {
                    if (currentLat != null && currentLon != null) {
                        reloadWeather()
                    }
                }
        }
    }

    fun loadWeather(lat: Double, lon: Double) {
        currentLat = lat
        currentLon = lon


        viewModelScope.launch {
            val units = dataStore.unitsFlow.first()
            val language = dataStore.languageFlow.first()

            _hourlyState.value = HomeUiState.Loading
            _dailyState.value = HomeUiState.Loading

            try {
                val hourlyData = weatherRepo.getHourlyForecast(lat, lon, units, language)
                val dailyData = weatherRepo.getDailyForecast(lat, lon, units, language)

                _currentCityId.value = dailyData.city.id
                favoriteModel = FavoriteModel(
                    id = dailyData.city.id,
                    latitude = lat,
                    longitude = lon,
                    name = dailyData.city.name,
                    temperature = hourlyData.forecastList.first().main.temperature,
                    high = dailyData.list.first().temp.max,
                    low = dailyData.list.first().temp.min,
                    description = hourlyData.forecastList.first().weather.first().description,
                    weatherIcon = hourlyData.forecastList.first().weather.first().icon,
                )
                _currentWeatherState.value = CurrentWeather(
                    weatherDescription = hourlyData.forecastList.first().weather.first().description,
                    cityName = dailyData.city.name,
                    temperature = hourlyData.forecastList.first().main.temperature.toInt()
                )
                _hourlyState.value = HomeUiState.Success(hourlyData)
                _dailyState.value = HomeUiState.Success(dailyData)

            } catch (e: Exception) {
                handleError(e)
            }
        }
    }

    private fun handleError(e: Exception) {
        val state = when (e) {
            is UnknownHostException -> HomeUiState.NoInternet
            is SocketTimeoutException -> HomeUiState.Error("Connection Timeout")
            else -> HomeUiState.Error(e.message ?: "Something went wrong")
        }

        _hourlyState.value = state
        _dailyState.value = state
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

    fun toggleFavorite() {
        viewModelScope.launch {
            try {
                val favorite = currentFavorite.value

                if (favorite != null) {
                    weatherRepo.removeFavorite(favorite.id)
                    _favoriteEvent.emit(R.string.removed_from_favorites)
                } else {
                    weatherRepo.addFavorite(favoriteModel)
                    _favoriteEvent.emit(R.string.added_to_favorites)
                }
            } catch (e: Exception) {
                _favoriteEvent.emit(R.string.failed_to_remove_favorite)
            }
        }
    }
}

class HomeViewModelFactory(val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val weatherRepo = WeatherRepo(context)
        val dataStore = SettingsDataStore(context)
        return HomeViewModel(weatherRepo, dataStore) as T
    }
}
