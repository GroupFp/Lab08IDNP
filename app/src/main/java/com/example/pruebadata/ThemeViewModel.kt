package com.example.pruebadata

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// ----------------------------------------------------
// 2A. VIEW MODEL: Maneja el estado para la UI
// ----------------------------------------------------
class ThemeViewModel(private val repository: ThemeRepository) : ViewModel() {

    /**
     * Estado observable para Compose.
     * Recoge los datos del Repositorio y los convierte a un StateFlow.
     */
    val isDarkModeState: StateFlow<Boolean> = repository.isDarkModeFlow
        .stateIn(
            scope = viewModelScope,
            // Detiene la colección 5 segundos después de que ya no hay observadores
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false // El valor por defecto al iniciar la app
        )

    /**
     * Lógica para alternar el modo oscuro, llamada desde la UI (el Switch).
     */
    fun toggleDarkMode(isEnabled: Boolean) {
        // Ejecuta la operación de guardado en el ámbito de la coroutine del ViewModel
        viewModelScope.launch {
            repository.setDarkMode(isEnabled)
        }
    }
}

// ----------------------------------------------------
// 2B. VIEW MODEL FACTORY: Necesaria para inyectar DataStore
// ----------------------------------------------------
class ThemeViewModelFactory(private val dataStore: DataStore<Preferences>) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ThemeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            // Crea el Repositorio y se lo pasa al ViewModel
            return ThemeViewModel(ThemeRepository(dataStore)) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}