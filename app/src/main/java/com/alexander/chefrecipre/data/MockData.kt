package com.alexander.chefrecipre.data

import com.alexander.chefrecipre.model.Recipe

object MockData {
    val recipe = listOf(
        Recipe(
            name = "Pasta a la Boloñesa",
            category = "Almuerzos",
            imageResId = 0,
            ingredients = listOf("Pasta", "Salsa de tomate", "Queso parmesano"),
            steps = listOf("Cocinar la pasta", "Agregar salsa de tomate", "Servir con queso parmesano"),
            cookTimeMinutes = 30
        ),
        Recipe(
            name = "Changua",
            category = "Desayunos",
            imageResId = 0,
            ingredients = listOf("Leche", "Huevo", "Cilantro"),
            steps = listOf("Hevir leche", "Agregar huevos", "Servir con cilantro"),
            cookTimeMinutes = 10
        ),
        Recipe(
            name = "Arroz Mixto",
            category = "Almuerzos",
            imageResId = 0,
            ingredients = listOf("Arroz", "Pechuga de pollo", "Salchica", "Cebolla", "Carne de res", "Carne de cerdo"),
            steps = listOf("Cocinar el arroz", "En otra olla coninar la pechuga de pollo y desmechar",
                "Agregar salchicha, cebolla, carne de res y cerdo"),
            cookTimeMinutes = 120
        ),
        Recipe(
            name = "Patacon pisao",
            category = "Cena",
            imageResId = 0,
            ingredients = listOf("Platano verde", "Sal", "Carne de res", "Cilantro", "Ajo"),
            steps = listOf("Pelar pltanos y cotarlo en rebanadas de 3 a 4 cm", "Fritar los platanos en abundante aceite",
                "Aplastar platanos y darles forma de cuenco", "Rellenar con carne desmechada"),
            cookTimeMinutes = 45
        ),
        Recipe(
            name = "Gelatina",
            category = "Postre",
            imageResId = 0,
            ingredients = listOf("Gelatina de cualquier marca", "agua", "Leche condensada"),
            steps = listOf("Poner a hervir agua en una olla", "Agregar gelatina", "Servir con leche condensada"),
            cookTimeMinutes = 15
        )
    )
}