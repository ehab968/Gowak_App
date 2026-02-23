package com.example.gowakapp.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "settings")

class SettingsDataStore(private val context: Context) {
    companion object {
        val UNITS = stringPreferencesKey("units")
        val LANGUAGE = stringPreferencesKey("language")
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

    val unitsFlow: Flow<String> = context.dataStore.data.map {
        it[UNITS] ?: "metric"
    }

    val languageFlow: Flow<String> = context.dataStore.data.map {
        it[LANGUAGE] ?: "en"
    }
}