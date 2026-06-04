package com.example.freshflow.features.cart.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class CartViewModel : ViewModel() {

    val uiState =

        CartRepository.cartItems

            .map {

                CartUiState(
                    items = it
                )
            }

            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(),
                CartUiState()
            )

    fun increaseQty(index: Int) {
        CartRepository.increaseQty(index)
    }

    fun decreaseQty(index: Int) {
        CartRepository.decreaseQty(index)
    }
}