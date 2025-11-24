package com.apps_moviles.escalabilidad_taller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.apps_moviles.escalabilidad_taller.ui.theme.Escalabilidad_tallerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Escalabilidad_tallerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ProductTabsScreen()
                }
            }
        }
    }
}

// Data class de productos
data class Product(
    val id: Int,
    val name: String,
    val image: String
)

// Generador de la lista de productos
fun generateProducts(): List<Product> {
    return List(500) { index ->
        Product(
            id = index,
            name = "Producto #$index",
            image = "https://picsum.photos/200?random=$index"
        )
    }
}

// -----------------------------------------------------
// PANTALLA CON TABS
// -----------------------------------------------------
@Composable
fun ProductTabsScreen() {
    val tabs = listOf("LazyColumn", "LazyRow")
    var selectedTab by remember { mutableStateOf(0) }

    Column(modifier = Modifier.fillMaxSize()) {

        // Espacio para separar los tabs del borde superior
        Spacer(modifier = Modifier.height(25.dp))

        // Tabs
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        // Manejo de tab seleccionado
        when (selectedTab) {
            0 -> ProductListScreen()      // LazyColumn
            1 -> ProductRowScreen()       // LazyRow
        }
    }
}

// LAZY COLUMN
@Composable
fun ProductListScreen() {
    val products = remember { generateProducts() }

    Column(modifier = Modifier.fillMaxSize()) {

        Text(
            text = "Lista Dinámica Escalable (LazyColumn)",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(12.dp)
        ) {
            items(
                items = products,
                key = { it.id }
            ) { product ->
                ProductCard(product)
            }
        }
    }
}
// LAZY ROW
@Composable
fun ProductRowScreen() {
    val products = remember { generateProducts() }

    Column(modifier = Modifier.fillMaxSize()) {

        Text(
            text = "Lista Horizontal (LazyRow)",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )

        LazyRow(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = products,
                key = { it.id }
            ) { product ->
                ProductCardHorizontal(product)
            }
        }
    }
}
// CARD - VERTICAL
@Composable
fun ProductCard(product: Product) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .background(Color(0xFFF7F7F7))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            AsyncImage(
                model = product.image,
                contentDescription = "Product image",
                modifier = Modifier
                    .size(70.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "ID: ${product.id}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
        }
    }
}

// CARD - HORIZONTAL
@Composable
fun ProductCardHorizontal(product: Product) {
    Card(
        modifier = Modifier
            .width(180.dp)
            .height(220.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .background(Color(0xFFF7F7F7))
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            AsyncImage(
                model = product.image,
                contentDescription = "Product image",
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = product.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
