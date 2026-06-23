package com.example.freshflow.features.cart.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.combine

class CartViewModel : ViewModel() {

    private val _couponCode =
        MutableStateFlow("")

    private val _discount =
        MutableStateFlow(0)

    val uiState = combine(
        CartRepository.cartItems,
        _couponCode,
        _discount
    ) { items, couponCode, discount ->

        CartUiState(
            items = items,
            couponCode = couponCode,
            discount = discount
        )

    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        CartUiState()
    )

    fun increaseQty(index: Int) {
        CartRepository.increaseQty(index)
    }

    fun decreaseQty(index: Int) {
        CartRepository.decreaseQty(index)
    }

    fun applyCoupon(code: String): Boolean {

        val total = uiState.value.items.sumOf {
            it.product.price * it.quantity
        }

        val coupon = CartRepository.coupons.find {
            it.code.equals(
                code.trim(),
                ignoreCase = true
            )
        }

        if (
            coupon != null &&
            total >= coupon.minOrderAmount
        ) {

            _couponCode.value = coupon.code
            _discount.value = coupon.discountAmount

            CartRepository.setDiscount(
                coupon.discountAmount
            )

            return true

        } else {

            _couponCode.value = ""
            _discount.value = 0

            CartRepository.setDiscount(0)

            return false
        }
    }
}