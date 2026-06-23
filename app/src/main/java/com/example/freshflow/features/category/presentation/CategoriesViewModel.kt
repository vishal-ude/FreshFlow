package com.example.freshflow.features.category.presentation

import androidx.lifecycle.ViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BakeryDining
import androidx.compose.material.icons.filled.Egg
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.LocalGroceryStore
import com.example.freshflow.features.product.data.FakeProducts
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.lifecycle.viewModelScope
import com.example.freshflow.features.wishlist.presentation.components.WishlistRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class CategoriesViewModel : ViewModel() {

    private val allProducts = FakeProducts.products

    private val _uiState = MutableStateFlow(
        CategoriesUiState(
            categories = listOf(
                CategoryModel("Fruits", Icons.Default.LocalGroceryStore, emptyList()),
                CategoryModel("Vegetables", Icons.Default.LocalFlorist, emptyList()),
                CategoryModel("Dairy", Icons.Default.Egg, emptyList()),
                CategoryModel("Bakery", Icons.Default.BakeryDining, emptyList()),
                CategoryModel("Snacks", Icons.Default.Fastfood, emptyList()),
                CategoryModel("Beverages", Icons.Default.LocalDrink, emptyList())
            )
        )
    )

    val uiState: StateFlow<CategoriesUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            delay(1500)

            loadCategoryProducts()

            _uiState.value = _uiState.value.copy(
                isLoading = false
            )
        }
    }

    private fun loadCategoryProducts() {
        val updatedCategories = _uiState.value.categories.map { category ->
            category.copy(
                subCategories = allProducts.filter {
                    it.category.lowercase() == category.name.lowercase()
                }
            )
        }
        _uiState.value = _uiState.value.copy(categories = updatedCategories)
    }

    fun toggleFavorite(productId: Int) {

        val updatedCategories =
            _uiState.value.categories.map { category ->

                category.copy(
                    subCategories =
                        category.subCategories.map { product ->

                            if (product.id == productId) {

                                val updated =
                                    product.copy(
                                        isFavorite =
                                            !product.isFavorite
                                    )

                                WishlistRepository.toggle(updated)

                                updated

                            } else {
                                product
                            }
                        }
                )
            }

        _uiState.value =
            _uiState.value.copy(
                categories = updatedCategories
            )
    }

    fun selectCategory(index: Int) {
        _uiState.value = _uiState.value.copy(selectedIndex = index)
    }
}