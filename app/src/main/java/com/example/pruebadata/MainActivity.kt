package com.example.pruebadata

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pruebadata.ui.theme.PruebaDataTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            // 1. Get the DataStore singleton instance
            val dataStoreInstance = LocalContext.current.themeDataStore

            // 2. Create the ViewModel, injecting the DataStore instance via the Factory
            val viewModel: ThemeViewModel = viewModel(
                factory = ThemeViewModelFactory(dataStore = dataStoreInstance)
            )

            // 3. Observe the dark mode state (Flow -> State) from the ViewModel
            val isDark by viewModel.isDarkModeState.collectAsStateWithLifecycle()

            // 4. Apply the application theme based on the value read from DataStore
            PruebaDataTheme(darkTheme = isDark) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    SettingsScreen(viewModel = viewModel)
                }
            }
        }
    }
}

// -------------------------------------------------------------------
// THEME SETTINGS SCREEN (SettingsScreen)
// CORRECCIÓN: Se añade @OptIn(ExperimentalMaterial3Api::class) aquí
// -------------------------------------------------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: ThemeViewModel) {

    // Observe the DataStore state for UI recomposition
    val isDarkMode by viewModel.isDarkModeState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            // CenterAlignedTopAppBar requiere la anotación @OptIn
            CenterAlignedTopAppBar(
                title = { Text("Configuración de Tema", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {

            // ----------------------------------------------------
            // Theme Preference Block (The Switch)
            // ----------------------------------------------------
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Filled.ShoppingCart,
                        contentDescription = "Theme Icon",
                        modifier = Modifier.size(32.dp).padding(end = 8.dp),
                        tint = MaterialTheme.colorScheme.secondary
                    )
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Tema de la Aplicación",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = if (isDarkMode) "Actual: Modo Oscuro" else "Actual: Modo Claro",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    // The Switch calls the ViewModel function to save the new state to DataStore
                    Switch(
                        checked = isDarkMode,
                        onCheckedChange = { isEnabled ->
                            viewModel.toggleDarkMode(isEnabled)
                        },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = MaterialTheme.colorScheme.primary,
                            checkedTrackColor = MaterialTheme.colorScheme.primaryContainer,
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // ----------------------------------------------------
            // Venta de Ropa (Visual Feedback)
            // ----------------------------------------------------
            Text(
                "Vista Previa de la Tienda",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth().height(120.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(MaterialTheme.colorScheme.secondaryContainer, RoundedCornerShape(8.dp))
                    ) {
                        Text("🧥", modifier = Modifier.align(Alignment.Center), style = MaterialTheme.typography.headlineLarge)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Abrigo de Invierno", style = MaterialTheme.typography.titleMedium)
                        Text("S/. 229 ", color = MaterialTheme.colorScheme.error)
                        Text("En stock", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PruebaDataTheme(darkTheme = false) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Preview de la Configuración", style = MaterialTheme.typography.headlineSmall)
            Switch(checked = false, onCheckedChange = {})
        }
    }
}