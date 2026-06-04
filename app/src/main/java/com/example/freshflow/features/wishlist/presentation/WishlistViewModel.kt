package com.example.freshflow.features.wishlist.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.freshflow.features.product.data.Product
import com.example.freshflow.features.wishlist.presentation.components.WishlistRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class WishlistViewModel : ViewModel() {

    val uiState =

        WishlistRepository
            .wishlistProducts

            .map {
                WishlistUiState(
                    products = it
                )
            }

            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(),
                WishlistUiState()
            )

    fun removeFromWishlist(
        productId: Int
    ) {
        WishlistRepository.remove(productId)
    }
}