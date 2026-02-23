package com.example.gowakapp.presentation.setting.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.gowakapp.data.datastore.SettingsDataStore
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(private val settingsDataStore: SettingsDataStore) : ViewModel() {

    val units = settingsDataStore.unitsFlow
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            "metric"
        )

    val language = settingsDataStore.languageFlow
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            "en"
        )

    fun setUnits(newUnits: String) {
        viewModelScope.launch {
            settingsDataStore.saveUnits(newUnits)
        }
    }

    fun setLanguage(newLanguage: String) {
        viewModelScope.launch {
            settingsDataStore.saveLanguage(newLanguage)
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