package com.example.gowakapp.presentation.alert.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R
import com.example.gowakapp.core.alerts.AlertType
import com.example.gowakapp.core.utils.alertTimeFormat
import java.util.Calendar

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimePickerBottomSheet(
    onDismiss: () -> Unit,
    onAddClick: (Long, Long, AlertType) -> Unit
) {
    val local = LocalConfiguration.current.locales[0]

    val sheetState = rememberModalBottomSheetState()

    var startTime by remember { mutableStateOf<Long?>(null) }
    var endTime by remember { mutableStateOf<Long?>(null) }

    var showTimePicker by remember { mutableStateOf(false) }
    var selectingStart by remember { mutableStateOf(true) }

    val timePickerState = rememberTimePickerState(is24Hour = false)

    var alertType by remember { mutableStateOf(AlertType.ALARM) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color.Transparent
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF352163),
                            Color(0xFF331972)
                        )
                    )
                )
                .padding(top = 32.dp, bottom = 32.dp, start = 24.dp, end = 24.dp),
        ) {

            TimePickerButton(
                iconId = R.drawable.ic_start_duration,
                text = startTime?.let { alertTimeFormat(it, local) }
                    ?: stringResource(R.string.select_start_time)
            ) {
                selectingStart = true
                showTimePicker = true
            }

            Spacer(modifier = Modifier.height(24.dp))

            TimePickerButton(
                iconId = R.drawable.ic_end_duration2,
                text = endTime?.let { alertTimeFormat(it, local) }
                    ?: stringResource(R.string.select_end_time)
            ) {
                selectingStart = false
                showTimePicker = true
            }

            Spacer(modifier = Modifier.height(24.dp))

            AlertTypeSection(
                selectedType = alertType,
                onTypeSelected = { alertType = it }
            )

            Spacer(modifier = Modifier.height(24.dp))

            AddCancelSection(startTime, endTime, alertType, onAddClick, onDismiss)
        }
    }

    // -------- TIME PICKER DIALOG --------
    if (showTimePicker) {

        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            confirmButton = {
                Button(
                    onClick = {
                        val calendar = Calendar.getInstance().apply {
                            set(Calendar.HOUR_OF_DAY, timePickerState.hour)
                            set(Calendar.MINUTE, timePickerState.minute)
                            set(Calendar.SECOND, 0)
                        }

                        if (selectingStart) {
                            startTime = calendar.timeInMillis
                        } else {
                            endTime = calendar.timeInMillis
                        }

                        showTimePicker = false
                    }
                ) {
                    Text(stringResource(R.string.ok))
                }
            },
            dismissButton = {
                Button(onClick = { showTimePicker = false }) {
                    Text(stringResource(R.string.cancel))
                }
            },
            text = {
                TimePicker(state = timePickerState)
            }
        )
    }
}