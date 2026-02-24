package com.example.gowakapp.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.gowakapp.core.utils.AppConstants
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "settings")

class SettingsDataStore(private val context: Context) {
    companion object {
        val UNITS = stringPreferencesKey("units")
        val LANGUAGE = stringPreferencesKey("language")
        val WIND_UNIT = stringPreferencesKey("wind_unit")
    }

    suspend fun saveUnits(units: String) {
        context.dataStore.edit {
            it[UNITS] = units
        }
    }

    suspend fun saveLanguage(language: String) {
        context.dataStore.edit {
            it[LANGUAGE] = language
        }
    }

    suspend fun saveWindUnit(unit: String) {
        context.dataStore.edit {
            it[WIND_UNIT] = unit
        }
    }

    val unitsFlow: Flow<String> = context.dataStore.data.map {
        it[UNITS] ?: AppConstants.METRIC
    }

    val languageFlow: Flow<String> = context.dataStore.data.map {
        it[LANGUAGE] ?: AppConstants.ENGLISH
    }
    val windUnitFlow: Flow<String> = context.dataStore.data.map {
        it[WIND_UNIT] ?: AppConstants.METER_SEC
    }

}