package com.example.freshflow.features.home.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DealSection() {

    val deals = listOf(
        ProductItem("Avocado", "2 units", "₹120"),
        ProductItem("Blueberries", "125g", "₹180"),
        ProductItem("Greek Yogurt", "500g", "₹220")
    )

    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Best Deals")
            Text("See all")
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(deals) {
                Box(
                    modifier = Modifier.width(180.dp)
                ) {
                    ProductCard(it)
                }
            }
        }
    }
}