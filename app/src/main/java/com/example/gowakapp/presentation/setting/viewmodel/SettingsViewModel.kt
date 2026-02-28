package com.example.gowakapp.presentation.setting.viewmodel

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.gowakapp.core.utils.AppConstants
import com.example.gowakapp.data.datastore.SettingsDataStore
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(private val settingsDataStore: SettingsDataStore) : ViewModel() {
    val tempUnitsState = settingsDataStore.unitsFlow
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            AppConstants.METRIC
        )

    val languageState = settingsDataStore.languageFlow
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            AppConstants.ENGLISH
        )

    val windState = settingsDataStore.windUnitFlow
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            AppConstants.METER_SEC
        )

    fun setTempUnits(newUnits: String) {
        viewModelScope.launch {
            settingsDataStore.saveUnits(newUnits)
        }
    }

    fun setLanguage(newLanguage: String) {
        viewModelScope.launch {
            settingsDataStore.saveLanguage(newLanguage)
            val localeList = LocaleListCompat.forLanguageTags(newLanguage)
            AppCompatDelegate.setApplicationLocales(localeList)
        }
    }

    fun setWindUnit(newUnit: String) {
        viewModelScope.launch {
            settingsDataStore.saveWindUnit(newUnit)
        }
    }

}

class SettingsViewModelFactory(
    private val context: Context
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val dataStore = SettingsDataStore(context)
        return SettingsViewModel(dataStore) as T
    }
}