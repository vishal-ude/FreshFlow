package com.example.freshflow.features.productdetail.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProductDetailViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        ProductDetailUiState()
    )

    val uiState: StateFlow<ProductDetailUiState> =
        _uiState.asStateFlow()

    fun increaseQty() {
        _uiState.value = _uiState.value.copy(
            quantity = _uiState.value.quantity + 1
        )
    }

    fun decreaseQty() {
        if (_uiState.value.quantity > 1) {
            _uiState.value = _uiState.value.copy(
                quantity = _uiState.value.quantity - 1
            )
        }
    }
}