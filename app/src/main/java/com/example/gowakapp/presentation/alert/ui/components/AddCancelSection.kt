package com.example.gowakapp.presentation.alert.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R
import com.example.gowakapp.core.alerts.AlertType
import com.example.gowakapp.ui.theme.ColorManager


@Composable
fun AddCancelSection(
    startTime: Long?,
    endTime: Long?,
    alertType: AlertType,
    onAddClick: (Long, Long, AlertType) -> Unit,
    onDismiss: () -> Unit
) {
    val isValid = isRangeValid(startTime, endTime)
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        AddCancelButton(
            onClick = {
                if (isValid) {
                    onAddClick(startTime!!, endTime!!, alertType)
                }
            },
            enabled = isValid,
            textId = R.string.add,
            color = ColorManager.Green
        )

        AddCancelButton(onClick = onDismiss, textId = R.string.cancel, color = ColorManager.Red)
    }
    Spacer(modifier = Modifier.height(8.dp))

    if (startTime != null && isInPast(startTime)) {
        Text(
            text = stringResource(R.string.start_time_cannot_be_in_the_past),
            color = Color.Red
        )
    } else if (startTime != null && endTime != null && endTime <= startTime) {
        Text(
            text = stringResource(R.string.end_time_must_be_after_start_time),
            color = Color.Red
        )
    }
}

private fun isInPast(timeInMillis: Long): Boolean {
    return timeInMillis <= System.currentTimeMillis()
}

private fun isRangeValid(start: Long?, end: Long?): Boolean {
    if (start == null || end == null) return false
    if (isInPast(start)) return false
    if (end <= start) return false
    return true
}