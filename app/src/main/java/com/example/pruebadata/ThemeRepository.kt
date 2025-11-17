package com.example.pruebadata

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ThemeRepository(private val dataStore: DataStore<Preferences>) {

    // Clave DataStore para guardar el estado del modo oscuro (true/false)
    private val IS_DARK_MODE_KEY = booleanPreferencesKey("is_dark_mode")

    /**
     * Lee la preferencia del modo oscuro como un Flow.
     * Cualquier cambio en DataStore se emite automáticamente.
     */
    val isDarkModeFlow: Flow<Boolean> = dataStore.data
        .map { preferences ->
            // Valor por defecto: false (Tema Claro)
            preferences[IS_DARK_MODE_KEY] ?: false
        }

    /**
     * Función suspendida para guardar la nueva preferencia de tema.
     */
    suspend fun setDarkMode(isEnabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[IS_DARK_MODE_KEY] = isEnabled
        }
    }
}