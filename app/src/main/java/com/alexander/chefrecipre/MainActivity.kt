package com.alexander.chefrecipre

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.alexander.chefrecipre.data.MockData
import com.alexander.chefrecipre.ui.screens.CategoriesScreen
import com.alexander.chefrecipre.ui.screens.RecipeDetailScreen
import com.alexander.chefrecipre.ui.screens.RecipeListScreen
import com.alexander.chefrecipre.ui.theme.ChefRecipreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val categories = MockData.recipe.map { it.category }.distinct()

        setContent {
            ChefRecipreTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 1. Instanciamos el piloto de la navegación
                    val navController = rememberNavController()

                    // 2. Creamos el mapa y le decimos que empiece en la ruta "categories_route"
                    NavHost(navController = navController, startDestination = "categories_route") {

                        // --- DESTINO 1: Pantalla de Categorías ---
                        composable("categories_route") {
                            CategoriesScreen(
                                categories = categories,
                                onCategoryClick = { categoryName ->
                                    // ¡AQUÍ ESTÁ LA MAGIA!
                                    // Cuando el usuario hace clic, el CategoryCard ejecuta esta función,
                                    // recibimos el nombre (ej. "Desayunos") y le decimos al piloto que viaje a esa ruta.
                                    navController.navigate("recipes_route/$categoryName")
                                }
                            )
                        }

                        // --- DESTINO 2: Pantalla de Lista de Recetas ---
                        // Nota cómo definimos que esta ruta ESPERA una variable llamada {category}
                        composable("recipes_route/{category}") { backStackEntry ->
                            val selectedCategory = backStackEntry.arguments?.getString("category") ?: ""

                            RecipeListScreen(
                                category = selectedCategory,
                                onRecipeClick = { recipeName ->
                                    navController.navigate("detail_route/$recipeName")
                                },
                                onNavigateBack = { navController.popBackStack() } //Le digo como retroceder
                            )
                        }
                        composable("detail_route/{recipeName}") { backStackEntry ->
                            // Extraemos el nombre de la receta de la URL
                            val recipeName = backStackEntry.arguments?.getString("recipeName") ?: ""
                            // Llamamos a tu nueva pantalla
                            RecipeDetailScreen(recipeName = recipeName,
                                onNavigateBack = { navController.popBackStack() })
                        }
                    }
                }
            }
        }
    }
}