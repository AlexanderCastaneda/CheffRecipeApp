package com.alexander.chefrecipre.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.alexander.chefrecipre.ui.components.AppLogo
import com.alexander.chefrecipre.ui.components.CategoryCard

@Composable
fun CategoriesScreen(categories: List<String>, onCategoryClick: (String) -> Unit) {
    // La Column apila los elementos de arriba hacia abajo
    Column {
        // esto lo coloco para un bloque invisible de 32dp de altura en la cima
        Spacer(modifier = Modifier.height(32.dp))
        // coloco el logo en la parte superior
        AppLogo()

        // Luego colco la que ocupará el resto de la pantalla
        LazyColumn {
            items(categories) { category ->
                CategoryCard(
                    category = category,
                    onCategoryClick = onCategoryClick /* Acción al hacer clic en la categoría */
                )
            }
        }
    }
}