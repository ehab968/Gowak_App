package com.example.gowakapp.presentation.alert.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.gowakapp.R
import com.example.gowakapp.core.alerts.AlarmScheduler
import com.example.gowakapp.core.alerts.AlertType
import com.example.gowakapp.core.alerts.NotificationScheduler
import com.example.gowakapp.data.WeatherRepo
import com.example.gowakapp.data.model.WeatherAlertEntity
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AlertViewModel(
    val repository: WeatherRepo,
    val alarmScheduler: AlarmScheduler,
    val notificationScheduler: NotificationScheduler
) :
    ViewModel() {

    private val _alertUiState = MutableStateFlow<AlertState>(AlertState.Loading)
    val alertUiState: StateFlow<AlertState> = _alertUiState

    private val _alertEvent = MutableSharedFlow<Int>()
    val alertEvent: SharedFlow<Int> = _alertEvent

    init {
        getAllAlerts()
    }

    fun getAllAlerts() {
        viewModelScope.launch {
            _alertUiState.value = AlertState.Loading
            try {
                repository.getAllAlerts().collect { alertList ->
                    _alertUiState.value = AlertState.Success(alertList)
                }
            } catch (e: Exception) {
                _alertUiState.value = AlertState.Error(e.message ?: "An error occurred")
                e.printStackTrace()
            }
        }
    }

    fun deleteAlert(alertId: Long) {
        viewModelScope.launch {
            val alert = repository.getAlertById(alertId)

            try {
                repository.deleteAlertById(alertId)
                alert?.let { alert ->
                    when (alert.alertType) {
                        AlertType.ALARM -> alarmScheduler.cancel(alertId.toInt())
                        AlertType.NOTIFICATION -> notificationScheduler.cancel(alertId.toInt())
                    }
                }
                _alertEvent.emit(R.string.alert_deleted_successfully)
            } catch (e: Exception) {
                _alertEvent.emit(R.string.failed_to_delete_alert)
                e.printStackTrace()
            }
        }
    }


    fun addAlarm(
        startTime: Long,
        endTime: Long,
        weatherDesc: String,
        temp: String,
        city: String,
        alertType: AlertType
    ) {

        viewModelScope.launch {
            try {
                val id = repository.insertAlert(
                    WeatherAlertEntity(
                        startTime = startTime,
                        endTime = endTime,
                        alertType = alertType
                    )
                )
                when (alertType) {
                    AlertType.ALARM -> {
                        alarmScheduler.schedule(
                            alertId = id.toInt(),
                            start = startTime,
                            end = endTime,
                            weatherDesc = weatherDesc,
                            temp = temp,
                            city = city
                        )
                    }

                    AlertType.NOTIFICATION -> {
                        notificationScheduler.schedule(
                            alertId = id.toInt(),
                            triggerAt = startTime,
                            weatherDesc = weatherDesc,
                            temp = temp,
                            city = city
                        )
                    }
                }

                _alertEvent.emit(R.string.alert_added_successfully)

            } catch (e: Exception) {
                _alertEvent.emit(R.string.failed_to_add_alert)
                e.printStackTrace()
            }

        }
    }
}

class AlertViewModelFactory(val context: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repository = WeatherRepo(context)
        val alarmScheduler = AlarmScheduler(context)
        val notificationScheduler = NotificationScheduler(context)
        return AlertViewModel(repository, alarmScheduler, notificationScheduler) as T

    }
}