package com.example.gowakapp.presentation.setting.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.core.components.AppTopBar
import com.example.gowakapp.core.utils.AppConstants
import com.example.gowakapp.presentation.setting.ui.components.LanguageBox
import com.example.gowakapp.presentation.setting.ui.components.TemperatureBox
import com.example.gowakapp.presentation.setting.viewmodel.SettingsViewModel


@Composable
fun SettingsScreen(viewModel: SettingsViewModel, units: String, language: String) {
    Column(
        Modifier
            .fillMaxSize()
    ) {
        AppTopBar("Settings")
        Spacer(modifier = Modifier.height(32.dp))
        TemperatureBox(
            celsiusSelected = units == AppConstants.METRIC,
            fahrenheitSelected = units == AppConstants.IMPERIAL,
            kelvinSelected = units == AppConstants.STANDARD,
            onCelsiusClick = { viewModel.setUnits(AppConstants.METRIC) },
            onFahrenheitClick = { viewModel.setUnits(AppConstants.IMPERIAL) },
            onKelvinClick = { viewModel.setUnits(AppConstants.STANDARD) }
        )

        Spacer(modifier = Modifier.height(24.dp))

        LanguageBox(
            englishSelected = language == AppConstants.ENGLISH,
            arabicSelected = language == AppConstants.ARABIC,
            onEnglishClick = { viewModel.setLanguage(AppConstants.ENGLISH) },
            onArabicClick = { viewModel.setLanguage(AppConstants.ARABIC) }
        )
    }
}









