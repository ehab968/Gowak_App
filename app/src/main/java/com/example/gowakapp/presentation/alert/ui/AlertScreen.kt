package com.example.gowakapp.presentation.alert.ui

import android.Manifest
import android.content.Intent
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R
import com.example.gowakapp.core.components.AppTopBar
import com.example.gowakapp.core.components.LoadingState
import com.example.gowakapp.core.utils.hasExactAlarmPermission
import com.example.gowakapp.presentation.alert.ui.components.AlarmFloatingButton
import com.example.gowakapp.presentation.alert.ui.components.AlertScreenBody
import com.example.gowakapp.presentation.alert.ui.components.NoAlertScreen
import com.example.gowakapp.presentation.alert.ui.components.TimePickerBottomSheet
import com.example.gowakapp.presentation.alert.ui.components.hasNotificationPermission
import com.example.gowakapp.presentation.alert.viewmodel.AlertState
import com.example.gowakapp.presentation.alert.viewmodel.AlertViewModel
import com.example.gowakapp.presentation.home.view_model.HomeViewModel

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun AlertScreen(
    alertViewModel: AlertViewModel,
    homeViewModel: HomeViewModel,
    snackBarHostState: SnackbarHostState
) {
    val context = LocalContext.current
    var showSheet by remember { mutableStateOf(false) }
    val notificationPermissionLauncher =
        rememberLauncherForActivityResult(contract = ActivityResultContracts.RequestPermission())
        { isGranted ->
            if (isGranted) {
                showSheet = true
            } else {
                Toast.makeText(context, "Notification permission required", Toast.LENGTH_SHORT)
                    .show()
                val intent = Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
                    putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
                }
                context.startActivity(intent)
            }
        }
    val state = alertViewModel.alertUiState.collectAsState().value
    val currentWeatherState = homeViewModel.currentWeatherState.collectAsState()
    val currentWeather = currentWeatherState.value

    Column {
        AppTopBar(text = stringResource(R.string.alerts))
        Spacer(modifier = Modifier.height(18.dp))
        Box(modifier = Modifier.fillMaxSize()) {
            when (state) {
                is AlertState.Loading -> {
                    LoadingState()
                }

                is AlertState.Success -> {
                    if (state.data.isEmpty()) {
                        NoAlertScreen()
                    } else {
                        AlertScreenBody(
                            state.data,
                            onDeleteClick = { alertId ->
                                alertViewModel.deleteAlert(alertId)
                            })
                    }
                }

                is AlertState.Error -> {
                    Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
                }
            }
            AlarmFloatingButton {
                if (!hasExactAlarmPermission(context)) {

                    val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM)
                    context.startActivity(intent)

                    return@AlarmFloatingButton
                }
                if (hasNotificationPermission(context)) {
                    showSheet = true
                } else {
                    notificationPermissionLauncher.launch(
                        Manifest.permission.POST_NOTIFICATIONS
                    )
                }
            }
            if (showSheet) {
                TimePickerBottomSheet(
                    onDismiss = { showSheet = false },
                    onAddClick = { startMillis, endMillis, alertType ->
                        showSheet = false
                        alertViewModel.addAlarm(
                            startTime = startMillis,
                            endTime = endMillis,
                            weatherDesc = currentWeather.weatherDescription,
                            temp = currentWeather.temperature.toString(),
                            city = currentWeather.cityName,
                            alertType = alertType
                        )
                    }
                )
            }
        }
    }


    LaunchedEffect(alertViewModel.alertEvent) {
        alertViewModel.alertEvent.collect { messageId ->
            snackBarHostState.showSnackbar(
                message = context.resources.getString(messageId),
                duration = SnackbarDuration.Short,
                actionLabel = context.resources.getString(R.string.dismiss)
            )
        }
    }
}





