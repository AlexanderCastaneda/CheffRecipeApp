package com.alexander.chefrecipre.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.alexander.chefrecipre.R

@Composable
fun AppLogo() {
    // El componente Image es el encargado de pintar gráficos
    Image(
        // painterResource busca mi carpeta drawable usando el ID (R.drawable...)
        painter = painterResource(id = R.drawable.cheff_logo),
        contentDescription = "Logo de la aplicación", // etiqueta para accesibilidad
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp) // ajusta la altura
            .padding(16.dp)
    )
}