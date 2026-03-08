package com.alexander.chefrecipre.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun CategoryCard(category: String, onCategoryClick: (String) -> Unit) {
    // Card es el contenedor principal que da ese aspecto de targeta
    Card(
        modifier = Modifier
            .fillMaxWidth() // Hace que la tarjeta ocupe todo el ancho disponible de la pantalla
            .padding(8.dp)  // Espacio exterior, una magen
            .clickable {
                // aca se coloca la navegacion de la lista que me llevara a otras pantallas
                //aca ejecuto la accion pasandole el nombre de la categoria
                onCategoryClick(category)
            },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp) // ESto crea una sombra para la tarjeta
    ) {
        // Todo lo que ponga aquí adentro es el contenido de la tarjeta
        Text(
            text = category,
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp), // Espacio interior para que el texto respire
            style = MaterialTheme.typography.titleLarge, // Usamos la tipografía del sistema
            textAlign = TextAlign.Center // Centramos el texto
        )
    }
}