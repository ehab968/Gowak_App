package com.example.gowakapp.presentation.alert.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.core.alerts.AlertType
import com.example.gowakapp.presentation.setting.ui.components.RadioButtonItem

@Composable
fun AlertTypeSection(
    selectedType: AlertType,
    onTypeSelected: (AlertType) -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {

        RadioButtonItem(
            text = "Alarm",
            selected = selectedType == AlertType.ALARM,
            onClick = { onTypeSelected(AlertType.ALARM) }
        )

        Spacer(Modifier.width(8.dp))

        RadioButtonItem(
            text = "Notification",
            selected = selectedType == AlertType.NOTIFICATION,
            onClick = { onTypeSelected(AlertType.NOTIFICATION) }
        )
    }
}