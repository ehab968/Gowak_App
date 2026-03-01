package com.example.gowakapp.presentation.alert.viewmodel

import com.example.gowakapp.core.alerts.AlarmScheduler
import com.example.gowakapp.core.alerts.AlertType
import com.example.gowakapp.core.alerts.NotificationScheduler
import com.example.gowakapp.data.WeatherRepo
import com.example.gowakapp.data.model.WeatherAlertEntity
import com.example.gowakapp.utils.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AlertViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()
    private lateinit var repo: WeatherRepo
    private lateinit var alarmScheduler: AlarmScheduler
    private lateinit var notificationScheduler: NotificationScheduler
    private lateinit var viewModel: AlertViewModel

    @Before
    fun setup() {
        repo = mockk(relaxed = true)
        alarmScheduler = mockk(relaxed = true)
        notificationScheduler = mockk(relaxed = true)

        viewModel = AlertViewModel(
            repo,
            alarmScheduler,
            notificationScheduler
        )
    }

    @Test
    fun addAlarm_alarmType_callsAlarmScheduler() = runTest {

        // Given the repo successfully inserts the alert and returns an ID
        coEvery { repo.insertAlert(any()) } returns 1L

        // When adding an alarm alertType
        viewModel.addAlarm(
            startTime = 1000,
            endTime = 2000,
            weatherDesc = "Sunny",
            temp = "25",
            city = "Cairo",
            alertType = AlertType.ALARM
        )
        advanceUntilIdle()
        // Then the alarm scheduler should be called to schedule the alarm
        coVerify { alarmScheduler.schedule(any(), any(), any(), any(), any(), any()) }
    }

    @Test
    fun addAlarm_notificationType_callsNotificationScheduler() = runTest {

        // Given the repo successfully inserts the alert and returns an ID
        coEvery { repo.insertAlert(any()) } returns 1L

        // When adding a notification alertType
        viewModel.addAlarm(
            1000,
            2000,
            "Sunny",
            "25",
            "Cairo",
            AlertType.NOTIFICATION
        )
        advanceUntilIdle()
        // Then the notification scheduler should be called to schedule the notification
        coVerify {
            notificationScheduler.schedule(any(), any(), any(), any(), any())
        }
    }

    @Test
    fun deleteAlert_callsRepository() = runTest {

        // Given an existing alert in the repo
        val alert = WeatherAlertEntity(
            id = 1,
            startTime = 0,
            endTime = 0,
            alertType = AlertType.ALARM
        )
        // When deleting the alert
        viewModel.deleteAlert(1)
        advanceUntilIdle()
        // Then the repo should be called to delete the alert
        coVerify { repo.deleteAlertById(1) }
    }

}