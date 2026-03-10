package com.example.cocktails.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CocktailResponse(
    @SerialName("drinks") val drinks: List<CocktailDto>? = null
)

@Serializable
data class CocktailDto(
    @SerialName("idDrink") val id: String,
    @SerialName("strDrink") val name: String,
    @SerialName("strCategory") val category: String? = null,
    @SerialName("strAlcoholic") val alcoholic: String? = null,
    @SerialName("strGlass") val glass: String? = null,
    @SerialName("strInstructions") val instructions: String? = null,
    @SerialName("strDrinkThumb") val thumbnailUrl: String? = null,
)

data class Cocktail(
    val id: String,
    val name: String,
    val category: String,
    val description: String,
    val imageUrl: String,
)

fun CocktailDto.toDomain() = Cocktail(
    id = id,
    name = name,
    category = category.orEmpty(),
    description = instructions.orEmpty(),
    imageUrl = thumbnailUrl.orEmpty(),
)
