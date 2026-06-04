package com.example.freshflow.features.category.presentation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BakeryDining
import androidx.compose.material.icons.filled.Egg
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.LocalGroceryStore
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.freshflow.features.product.data.Product

data class CategoryModel(
    val name: String,
    val icon: ImageVector,
    val subCategories: List<Product>
)

data class CategoriesUiState(
    val selectedIndex: Int = 0,
    val isLoading: Boolean = true,
    val categories: List<CategoryModel> = listOf(
        CategoryModel(
            "Vegetables",
            Icons.Default.LocalFlorist,
            emptyList()
        ),
        CategoryModel(
            "Fruits",
            Icons.Default.LocalGroceryStore,
            emptyList()
        ),
        CategoryModel(
            "Dairy",
            Icons.Default.Egg,
            emptyList()
        ),
        CategoryModel(
            "Snacks",
            Icons.Default.Fastfood,
            emptyList()
        ),
        CategoryModel(
            "Beverages",
            Icons.Default.LocalDrink,
            emptyList()
        ),
        CategoryModel(
            "Bakery",
            Icons.Default.BakeryDining,
            emptyList()
        )
    )
)