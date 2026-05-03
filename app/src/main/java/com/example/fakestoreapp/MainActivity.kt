package com.example.fakestoreapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.fakestoreapp.ui.theme.FakeStoreAppTheme
import androidx.navigation.navArgument
import androidx.navigation.compose.composable
import com.example.fakestoreapp.screen.ProductDetailScreen
import com.example.fakestoreapp.screen.ProductsScreen


//Vamos a hacer el uso de una API Fake Store API
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FakeStoreAppTheme {
                setContent {
                    FakeStoreAppTheme {
                        val navController = rememberNavController()
                        // Quitamos el Scaffold de aquí para que no estorbe
                        NavHost(
                            navController = navController,
                            startDestination = "products"
                        ) {
                            composable(route = "products") {
                                ProductsScreen(navController = navController)
                            }
                            composable(
                                route = "products/{id}",
                                arguments = listOf(navArgument("id") { type = NavType.IntType })
                            ) { backStack ->
                                val id = backStack.arguments?.getInt("id") ?: 0
                                ProductDetailScreen(
                                    id = id,
                                    onBackClick = { navController.popBackStack() }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FakeStoreAppTheme {
        Greeting("Android")
    }
}