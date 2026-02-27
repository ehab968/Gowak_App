package com.example.gowakapp.presentation.alert.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.gowakapp.core.alerts.AlarmScheduler
import com.example.gowakapp.data.WeatherRepo
import com.example.gowakapp.data.model.WeatherAlertEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AlarmViewModel(val repository: WeatherRepo, val scheduler: AlarmScheduler) : ViewModel() {

    private val _alertState = MutableStateFlow<AlertState>(AlertState.Loading)
    val alertState: StateFlow<AlertState> = _alertState

    init {
        getAllAlerts()
    }

    fun getAllAlerts() {
        viewModelScope.launch {
            _alertState.value = AlertState.Loading
            try {
                repository.getAllAlerts().collect { alertList ->
                    _alertState.value = AlertState.Success(alertList)
                }
            } catch (e: Exception) {
                _alertState.value = AlertState.Error(e.message ?: "An error occurred")
            }
        }
    }


    fun addAlarm(startTime: Long, endTime: Long, message: String) {

        viewModelScope.launch {
            val id = repository.insertAlert(
                WeatherAlertEntity(
                    startTime = startTime,
                    endTime = endTime,
                    message = message
                )
            )

            scheduler.schedule(
                alertId = id.toInt(),
                start = startTime,
                end = endTime,
                message = message
            )
        }
    }
}

class AlertViewModelFactory(val context: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repository = WeatherRepo(context)
        val scheduler = AlarmScheduler(context)
        return AlarmViewModel(repository, scheduler) as T

    }
}