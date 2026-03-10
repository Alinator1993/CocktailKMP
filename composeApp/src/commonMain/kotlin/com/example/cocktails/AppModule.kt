package com.example.cocktails

import com.example.cocktails.data.remote.CocktailApiService
import com.example.cocktails.data.repository.CocktailRepository
import com.example.cocktails.ui.viewmodel.CocktailViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    // Ktor HttpClient
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                })
            }
        }
    }

    single { CocktailApiService(get()) }
    single { CocktailRepository(get()) }

    viewModel { CocktailViewModel(get()) }
}
