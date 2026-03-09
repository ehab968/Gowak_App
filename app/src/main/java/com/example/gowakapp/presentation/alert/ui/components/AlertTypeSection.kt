package com.example.gowakapp.presentation.alert.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R
import com.example.gowakapp.core.alerts.AlertType
import com.example.gowakapp.presentation.setting.ui.components.RadioButtonItem

@Composable
fun AlertTypeSection(
    selectedType: AlertType,
    onTypeSelected: (AlertType) -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {

        RadioButtonItem(
            text = stringResource(R.string.alarm),
            selected = selectedType == AlertType.ALARM,
            onClick = { onTypeSelected(AlertType.ALARM) }
        )

        Spacer(Modifier.width(8.dp))

        RadioButtonItem(
            text = stringResource(R.string.notification),
            selected = selectedType == AlertType.NOTIFICATION,
            onClick = { onTypeSelected(AlertType.NOTIFICATION) }
        )
    }
}