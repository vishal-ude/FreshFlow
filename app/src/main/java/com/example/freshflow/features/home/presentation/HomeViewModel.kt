package com.example.freshflow.features.home.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.freshflow.features.product.data.FakeProducts
import com.example.freshflow.features.wishlist.presentation.components.WishlistRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject


@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        Log.d("SUPABASE", "Connected")
        loadProducts()
    }

    private fun loadProducts() {
        viewModelScope.launch {

            _uiState.value =
                _uiState.value.copy(
                    isLoading = true
                )

            kotlinx.coroutines.delay(1200)

            try {

                val products =
                    FakeProducts.products

                _uiState.value =
                    _uiState.value.copy(
                        products = products,
                        isLoading = false
                    )

            } catch (e: Exception) {

                e.printStackTrace()

                _uiState.value =
                    _uiState.value.copy(
                        isLoading = false
                    )
            }
        }
    }

    fun toggleFavorite(productId: Int) {

        val updatedProducts =
            _uiState.value.products.map { product ->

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

        _uiState.value =
            _uiState.value.copy(
                products = updatedProducts
            )
    }
}