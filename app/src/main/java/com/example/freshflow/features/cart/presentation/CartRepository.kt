package com.example.freshflow.features.cart.presentation

import com.example.freshflow.features.cart.data.Coupon
import com.example.freshflow.features.product.data.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

object CartRepository {

    private val _cartItems =
        MutableStateFlow<List<CartItem>>(emptyList())

    val cartItems =
        _cartItems.asStateFlow()

    fun addToCart(product: Product, quantity: Int = 1) {

        val current =
            _cartItems.value.toMutableList()

        val index =
            current.indexOfFirst {
                it.product.id == product.id
            }

        if (index >= 0) {

            current[index] =
                current[index].copy(
                    quantity =
                        current[index].quantity + 1
                )

        } else {

            current.add(
                CartItem(
                    product = product,
                    quantity = 1
                )
            )
        }

        _cartItems.value = current
    }

    val coupons = listOf(

        Coupon(
            code = "FRESH20",
            minOrderAmount = 500,
            discountAmount = 20
        ),

        Coupon(
            code = "FRESH50",
            minOrderAmount = 1000,
            discountAmount = 50
        ),

        Coupon(
            code = "FRESH100",
            minOrderAmount = 2000,
            discountAmount = 100
        )
    )

    fun increaseQty(index: Int) {

        val current =
            _cartItems.value.toMutableList()

        current[index] =
            current[index].copy(
                quantity =
                    current[index].quantity + 1
            )

        _cartItems.value = current
    }

    fun decreaseQty(index: Int) {

        val current =
            _cartItems.value.toMutableList()

        if (current[index].quantity > 1) {

            current[index] =
                current[index].copy(
                    quantity =
                        current[index].quantity - 1
                )

        } else {

            current.removeAt(index)
        }

        _cartItems.value = current
    }

    private val _discount =
        MutableStateFlow(0)

    val discount =
        _discount.asStateFlow()

    fun setDiscount(value: Int) {
        _discount.value = value
    }

    fun clearCart() {
        _cartItems.value = emptyList()
        _discount.value = 0
    }
}