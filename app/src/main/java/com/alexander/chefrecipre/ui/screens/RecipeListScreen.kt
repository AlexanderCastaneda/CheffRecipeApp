package com.alexander.chefrecipre.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.alexander.chefrecipre.data.MockData // Importa mi set de datos de prueba para la app para poder hacer el filtrado

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeListScreen(
    category: String,
    onRecipeClick: (String) -> Unit, // <-- aca olvide el parametro de la funcion lamda
    onNavigateBack: () -> Unit       // <-- 2. Pedimos la función para volver
) {
    val filteredRecipes = MockData.recipe.filter { it.category == category }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Recetas de $category") }, // Un toque UX extra
                navigationIcon = {
                    IconButton(onClick = { onNavigateBack() }) { // <-- Ya no marca error
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier.padding(paddingValues) // <-- aca tuve error el padding del Scaffold
        ) {
            items(filteredRecipes) { recipe ->
                Text(
                    text = recipe.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onRecipeClick(recipe.name) }
                        .padding(16.dp)
                )
            }
        }
    }
}

