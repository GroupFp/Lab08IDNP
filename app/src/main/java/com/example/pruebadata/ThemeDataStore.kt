package com.example.pruebadata

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

// La instancia singleton de DataStore para las preferencias de tema.
// El archivo se guarda en disco con el nombre "app_theme_prefs"
val Context.themeDataStore: DataStore<Preferences> by preferencesDataStore(name = "app_theme_prefs")