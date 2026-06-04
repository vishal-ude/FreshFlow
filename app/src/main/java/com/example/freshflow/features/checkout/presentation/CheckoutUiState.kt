package com.example.freshflow.features.checkout.presentation

data class CheckoutUiState(
    val address: String = "122, Green Valley Estate Pune, Maharashtra",
    val deliveryNote: String = "Thank You",
    val selectedPayment: String = "UPI"
)