package com.example.freshflow.features.checkout.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CheckoutViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CheckoutUiState())
    val uiState: StateFlow<CheckoutUiState> = _uiState.asStateFlow()

    fun updateNote(note: String) {
        _uiState.value = _uiState.value.copy(
            deliveryNote = note
        )
    }

    fun selectPayment(method: String) {
        _uiState.value = _uiState.value.copy(
            selectedPayment = method
        )
    }
}