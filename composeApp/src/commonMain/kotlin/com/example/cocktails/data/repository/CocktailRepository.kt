package com.example.cocktails.data.repository

import com.example.cocktails.data.model.Cocktail
import com.example.cocktails.data.model.toDomain
import com.example.cocktails.data.remote.CocktailApiService

class CocktailRepository(private val api: CocktailApiService) {

    suspend fun searchCocktails(query: String): Result<List<Cocktail>> {
        return try {
            val response = api.searchCocktails(query)
            val cocktails = response.drinks?.map { it.toDomain() } ?: emptyList()
            Result.success(cocktails)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
