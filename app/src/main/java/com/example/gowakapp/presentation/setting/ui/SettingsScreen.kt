package com.example.gowakapp.presentation.setting.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R
import com.example.gowakapp.core.components.AppTopBar
import com.example.gowakapp.core.utils.AppConstants
import com.example.gowakapp.presentation.setting.ui.components.LanguageBox
import com.example.gowakapp.presentation.setting.ui.components.TemperatureBox
import com.example.gowakapp.presentation.setting.ui.components.WindSpeedBox
import com.example.gowakapp.presentation.setting.viewmodel.SettingsViewModel


@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    tempUnits: String,
    language: String,
    windUnit: String
) {
    Column(
        Modifier
            .fillMaxSize()
    ) {
        AppTopBar(stringResource(id = R.string.settings))
        Spacer(modifier = Modifier.height(32.dp))
        TemperatureBox(
            celsiusSelected = tempUnits == AppConstants.METRIC,
            fahrenheitSelected = tempUnits == AppConstants.IMPERIAL,
            kelvinSelected = tempUnits == AppConstants.STANDARD,
            onCelsiusClick = { viewModel.setTempUnits(AppConstants.METRIC) },
            onFahrenheitClick = { viewModel.setTempUnits(AppConstants.IMPERIAL) },
            onKelvinClick = { viewModel.setTempUnits(AppConstants.STANDARD) }
        )

        Spacer(modifier = Modifier.height(24.dp))

        LanguageBox(
            englishSelected = language == AppConstants.ENGLISH,
            arabicSelected = language == AppConstants.ARABIC,
            onEnglishClick = { viewModel.setLanguage(AppConstants.ENGLISH) },
            onArabicClick = { viewModel.setLanguage(AppConstants.ARABIC) }
        )

        Spacer(modifier = Modifier.height(24.dp))

        WindSpeedBox(
            meterSelected = windUnit == AppConstants.METER_SEC,
            mileSelected = windUnit == AppConstants.MILE_HOUR,
            onMeterClick = { viewModel.setWindUnit(AppConstants.METER_SEC) },
            onMileClick = { viewModel.setWindUnit(AppConstants.MILE_HOUR) }
        )
    }
}









