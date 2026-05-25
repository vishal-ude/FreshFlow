package com.example.freshflow.features.home.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RecommendedSection() {

    val products = listOf(
        ProductItem("Bell Peppers", "3 units", "₹90"),
        ProductItem("Tomatoes", "250g", "₹40"),
        ProductItem("Farm Milk", "1 litre", "₹65"),
        ProductItem("Salad Mix", "100g", "₹120")
    )

    Column(
        modifier = Modifier.padding(horizontal = 16.dp)
    ) {
        Text("Recommended for You")

        Spacer(modifier = Modifier.height(12.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.height(500.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(products) {
                ProductCard(it)
            }
        }
    }
}