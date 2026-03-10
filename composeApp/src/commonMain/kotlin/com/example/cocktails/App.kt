package com.example.cocktails

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.example.cocktails.ui.screens.CocktailListScreen
import org.koin.compose.KoinApplication

@Composable
fun App() {
    KoinApplication(application = { modules(appModule) }) {
        MaterialTheme {
            CocktailListScreen()
        }
    }
}
