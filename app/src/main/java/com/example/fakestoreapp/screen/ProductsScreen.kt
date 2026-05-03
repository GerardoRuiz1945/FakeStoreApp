package com.example.fakestoreapp.screen

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text // Import temporal para ejemplo
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.fakestoreapp.components.components.ProductItem
import com.example.fakestoreapp.models.Product
import com.example.fakestoreapp.models.ProductItem
// IMPORTANTE: Asegúrate de que ProductItem sea el COMPOSABLE de tu carpeta UI/Components
// import com.example.fakestoreapp.components.ProductItem
import com.example.fakestoreapp.services.ProductsService
import com.example.fakestoreapp.ui.theme.FakeStoreAppTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductsScreen(
    innerPadding: PaddingValues = PaddingValues(10.dp),
    navController: NavController = rememberNavController()
) {
    val BASE_URL = "https://fakestoreapi.com/"
    var products by remember { mutableStateOf(listOf<Product>()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(key1 = true) {
        try {
            val retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()

            // Corregido: Usamos el nombre correcto de la interfaz (ProductsService)
            val productService = retrofit.create(ProductsService::class.java)

            // Usamos withContext para la operación de red
            val result = withContext(Dispatchers.IO) {
                productService.getAllProducts()
            }

            products = result
            isLoading = false
        } catch (e: Exception) {
            Log.e("ProductsScreen", "Error: ${e.message}")
            isLoading = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Fake Store", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding) // <--- ¡AQUÍ ES DONDE SE USA!
        ) {
            if (isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
        } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2), //dos columnas
                    modifier = Modifier
                        .fillMaxSize(),
                    contentPadding = PaddingValues(8.dp)
                ) {
                    items(products) { product ->
                        ProductItem(
                            product =product,
                            onClick = {
                                navController.navigate("products/${product.id}")
                            }
                        )
                    }
                }
            }
        }
    }

}

/*// Ejemplo de cómo debe ser el componente para que no te dé error de parámetros
@Composable
fun ProductCard(product: Product, onClick: () -> Unit) {
    // Aquí iría tu Card con la imagen y el texto
    Text(text = product.title, modifier = Modifier.padding(8.dp))
}*/


@Preview(showSystemUi = true, showBackground = true)
@Composable // Quitamos el @Composable extra que tenías arriba
fun ProductsScreenPreview() {
    FakeStoreAppTheme {
        ProductsScreen()
    }
}