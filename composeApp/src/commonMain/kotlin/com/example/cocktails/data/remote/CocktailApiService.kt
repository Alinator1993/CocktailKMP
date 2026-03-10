package com.example.cocktails.data.remote

import com.example.cocktails.data.model.CocktailResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class CocktailApiService(private val client: HttpClient) {

    companion object {
        private const val BASE_URL = "https://www.thecocktaildb.com/api/json/v1/1"
    }

    /** Search cocktails by name. Pass empty string to get defaults. */
    suspend fun searchCocktails(query: String): CocktailResponse {
        return client.get("$BASE_URL/search.php") {
            parameter("s", query)
        }.body()
    }
}
