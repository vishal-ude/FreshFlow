package com.example.freshflow.features.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Egg
import androidx.compose.material.icons.filled.LocalGroceryStore
import androidx.compose.material.icons.filled.LocalPizza
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class CategoryItem(
    val title: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@Composable
fun CategorySection() {

    val categories = listOf(
        CategoryItem("Vegetables", Icons.Default.Spa),
        CategoryItem("Fruits", Icons.Default.LocalGroceryStore),
        CategoryItem("Dairy", Icons.Default.Egg),
        CategoryItem("Snacks", Icons.Default.LocalPizza)
    )

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        items(categories) { item ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(70.dp)
                        .background(
                            Color(0xFFE8F5E9),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(item.icon, null)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(item.title)
            }
        }
    }
}