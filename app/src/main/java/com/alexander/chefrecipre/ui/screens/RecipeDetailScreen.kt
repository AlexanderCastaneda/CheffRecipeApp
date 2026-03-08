package com.alexander.chefrecipre.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.alexander.chefrecipre.data.MockData

@OptIn(ExperimentalMaterial3Api::class) // Necesario porque TopAppBar evoluciona constantemente en Compose
@Composable
// 1. Agregamos el parámetro para la acción de volver
fun RecipeDetailScreen(recipeName: String, onNavigateBack: () -> Unit) {
    val recipe = MockData.recipe.find { it.name == recipeName }

    // 2. Usamos Scaffold como contenedor principal
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Detalle de la Receta") },
                navigationIcon = {
                    IconButton(onClick = { onNavigateBack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        if (recipe != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues) // ¡CRÍTICO! Esto evita que la TopAppBar tape el título
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(text = recipe.name, style = MaterialTheme.typography.headlineLarge)
                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "Ingredientes:", style = MaterialTheme.typography.titleLarge)
                recipe.ingredients.forEach { ingredient -> Text(text = "- $ingredient") }
                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "Pasos de preparación:", style = MaterialTheme.typography.titleLarge)
                recipe.steps.forEach { step -> Text(text = "- $step") }
                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "Tiempo: ${recipe.cookTimeMinutes} min")
            }
        } else {
            // Pantalla de error centrada
            Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
                Text("Error: Receta no encontrada")
            }
        }
    }
}