package com.example.freshflow.features.payment.data

enum class PaymentType {
    CARD,
    UPI,
    WALLET
}

data class PaymentMethod(
    val id: Int,
    val title: String,
    val subtitle: String,
    val type: PaymentType,
    val isPrimary: Boolean = false
)