package com.example.freshflow.features.checkout.presentation

import com.example.freshflow.features.cart.presentation.CartItem

data class CheckoutUiState(
    val address: String = "",
    val deliveryNote: String = "",
    val selectedPayment: String = "UPI",
    val selectedUpiApp: String = "Google Pay",

    val cardNumber: String = "",
    val expiryDate: String = "",
    val cvv: String = "",

    val cartItems: List<CartItem> = emptyList(),
    val discount: Int = 0
)