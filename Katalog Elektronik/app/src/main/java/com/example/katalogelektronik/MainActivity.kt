package com.example.katalogelektronik

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.katalogelektronik.ui.theme.KatalogElektronikTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KatalogElektronikTheme {
                MainScreen()
            }
        }
    }
}

data class Product(
    val name: String,
    val image: Int,
    val stock: String,
    val price: String,
    val- val1: Int,
    val- val2: Int,
    val voucher: String? = null,
    val voucherColor: Color? = null
)

@Composable
fun MainScreen() {
    val products = listOf(
        Product("Kulkas 1 Pintu", 0, "3 Unit tersedia", "Rp 2.000.000", 6, 2, "Free Activity Voucher", Color(0xFF8A2BE2)),
        Product("Fan Cooler", 0, "3 Unit tersedia", "Rp 3.000.000", 7, 4, "Free Activity Voucher", Color(0xFF8A2BE2)),
        Product("Television Slim", 0, "7 Unit tersedia", "Rp 4.000.000", 4, 1),
        Product("Speaker Bluetooth", 0, "30 Unit tersedia", "Rp 3.000.000", 6, 2, "Best Of The Month", Color.Red),
        Product("Mesin Cuci", 0, "8 Unit tersedia", "Rp 6.500.000", 11, 6, "Free Food Voucher", Color(0xFF228B22))
    )

    Scaffold(
        topBar = { TopBar() },
        bottomBar = { BottomNavigationBar() }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .background(Color(0xFFF0F0F0))
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(products) { product ->
                ProductCard(product)
            }
        }
    }
}

@Composable
fun TopBar() {
    var text by remember { mutableStateOf(TextFieldValue("")) }
    TopAppBar(
        title = {
            TextField(
                value = text,
                onValueChange = { text = it },
                placeholder = { Text("Search") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search Icon") },
                trailingIcon = {
                    Row {
                        Icon(Icons.Filled.Mic, contentDescription = "Mic Icon")
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.Filled.Close, contentDescription = "Clear search")
                    }
                },
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Orange)
    )
}

@Composable
fun ProductCard(product: Product) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column {
            product.voucher?.let {
                Text(
                    text = it,
                    color = Color.White,
                    modifier = Modifier
                        .background(product.voucherColor ?: Color.Transparent, RoundedCornerShape(topEnd = 8.dp, bottomStart = 8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                        .align(Alignment.End)
                )
            }
            Row(modifier = Modifier.padding(16.dp)) {
                Image(
                    painter = ColorPainter(Color.Gray), // Placeholder for product image
                    contentDescription = product.name,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(product.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Call, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(product.val1.toString(), fontSize = 14.sp)
                        Spacer(modifier = Modifier.width(16.dp))
                        Icon(Icons.Filled.ShoppingCart, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(product.val2.toString(), fontSize = 14.sp)
                    }
                    Text(product.stock, fontSize = 12.sp, color = Color.Gray)
                }
            }
            Text(
                text = "Dari ${product.price}",
                color = Color.Orange,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(16.dp)
            )
        }
    }
}

@Composable
fun BottomNavigationBar() {
    var selectedItem by remember { mutableStateOf(0) }
    val items = listOf("Home", "Keranjang", "Riwayat", "Profile")
    val icons = listOf(Icons.Filled.Home, Icons.Filled.ShoppingCart, Icons.Filled.List, Icons.Filled.Person)

    NavigationBar(containerColor = Color.White) {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                icon = { Icon(icons[index], contentDescription = item) },
                label = { Text(item) },
                selected = selectedItem == index,
                onClick = { selectedItem = index },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Orange,
                    selectedTextColor = Color.Orange,
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    KatalogElektronikTheme {
        MainScreen()
    }
}