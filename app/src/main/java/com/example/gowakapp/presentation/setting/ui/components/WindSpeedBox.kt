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
fun WindSpeedBox(
    meterSelected: Boolean,
    mileSelected: Boolean,
    onMeterClick: () -> Unit,
    onMileClick: () -> Unit
) {
    AppCustomBox(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Column(Modifier.padding(bottom = 8.dp)) {
            BoxTitle(
                boxTitle = stringResource(R.string.wind_speed_unit),
                iconId = R.drawable.ic_wind
            )
            Column(horizontalAlignment = Alignment.Start) {
                RadioButtonItem(
                    text = stringResource(R.string.m_s),
                    selected = meterSelected,
                    onClick = onMeterClick
                )

                RadioButtonItem(
                    text = stringResource(R.string.mil_hour),
                    selected = mileSelected,
                    onClick = onMileClick
                )
            }
        }
    }
}