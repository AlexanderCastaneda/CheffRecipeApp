package com.alexander.chefrecipre.model

data class Recipe(
    val name: String,
    val category: String, // esto es clave para la pantalla principal, filtro la categoria a la que pertenece la receta
    val imageResId: Int,  // Nombre más descriptivo para un recurso Int
    val ingredients: List<String>,
    val steps: List<String>,
    val cookTimeMinutes: Int
)
