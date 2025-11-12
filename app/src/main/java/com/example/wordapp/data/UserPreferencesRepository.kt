package com.example.wordapp.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.work.impl.model.Preference
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import androidx.datastore.preferences.core.Preferences

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

class UserPreferencesRepository(private val context: Context) {
    private object PreferencesKeys {
        val DISPLAY_MODE = stringPreferencesKey("display_mode")
    }

    val userPreferencesFlow: Flow<UserPreferences> = context.dataStore.data
        .map { preferences ->
            val displayModeString = preferences[PreferencesKeys.DISPLAY_MODE] ?: DisplayMode.BOTH.name
            UserPreferences(
                displayMode = DisplayMode.valueOf(displayModeString)
            )
        }

    suspend fun updateDisplayMode(displayMode: DisplayMode) {
        context.dataStore.edit {preferences ->
            preferences[PreferencesKeys.DISPLAY_MODE] = displayMode.name
        }
    }
}