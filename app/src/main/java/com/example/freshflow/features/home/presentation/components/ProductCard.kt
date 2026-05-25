package com.example.freshflow.features.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class ProductItem(
    val name: String,
    val qty: String,
    val price: String
)

@Composable
fun ProductCard(
    product: ProductItem
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(Color(0xFFE8F5E9))
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                product.name,
                fontWeight = FontWeight.Bold
            )

            Text(
                product.qty,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    product.price,
                    fontWeight = FontWeight.Bold
                )

                IconButton(
                    onClick = {}
                ) {
                    Icon(Icons.Default.Add, null)
                }
            }
        }
    }
}