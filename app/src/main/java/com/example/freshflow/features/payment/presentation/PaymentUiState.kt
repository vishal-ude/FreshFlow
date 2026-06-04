package com.example.freshflow.features.payment.presentation

import com.example.freshflow.features.payment.data.PaymentMethod

data class PaymentUiState(
    val methods: List<PaymentMethod> = emptyList()
)