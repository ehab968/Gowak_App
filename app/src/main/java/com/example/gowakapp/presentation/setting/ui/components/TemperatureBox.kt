package com.example.gowakapp.presentation.setting.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R
import com.example.gowakapp.core.components.AppCustomBox

@Composable
fun TemperatureBox(
    celsiusSelected: Boolean,
    fahrenheitSelected: Boolean,
    kelvinSelected: Boolean,
    onCelsiusClick: () -> Unit,
    onFahrenheitClick: () -> Unit,
    onKelvinClick: () -> Unit
) {
    AppCustomBox(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Column(Modifier.padding(bottom = 8.dp)) {
            BoxTitle(
                boxTitle = stringResource(id = R.string.temperature_unit),
                iconId = R.drawable.ic_temprature
            )

            Column(horizontalAlignment = Alignment.Start) {
                RadioButtonItem(
                    stringResource(id = R.string.celsius),
                    selected = celsiusSelected,
                    onClick = onCelsiusClick
                )
                RadioButtonItem(
                    stringResource(id = R.string.fahrenheit),
                    selected = fahrenheitSelected,
                    onClick = onFahrenheitClick
                )
                RadioButtonItem(
                    stringResource(id = R.string.kelvin),
                    selected = kelvinSelected,
                    onClick = onKelvinClick
                )
            }
        }
    }
}