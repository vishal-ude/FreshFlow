package com.example.freshflow.features.payment.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.freshflow.features.payment.data.PaymentMethod
import com.example.freshflow.features.payment.data.PaymentType

class PaymentViewModel : ViewModel() {

    private val _uiState =
        MutableStateFlow(
            PaymentUiState(
                methods = listOf(

                    PaymentMethod(
                        id = 1,
                        title = "•••• 4291",
                        subtitle = "Premium Debit Card",
                        type = PaymentType.CARD,
                        isPrimary = true
                    ),

                    PaymentMethod(
                        id = 2,
                        title = "alex@okaxis",
                        subtitle = "Primary UPI",
                        type = PaymentType.UPI,
                        isPrimary = true
                    ),

                    PaymentMethod(
                        id = 3,
                        title = "FreshFlow Wallet",
                        subtitle = "Balance ₹124.50",
                        type = PaymentType.WALLET
                    )
                )
            )
        )

    val uiState: StateFlow<PaymentUiState>
            = _uiState.asStateFlow()
}