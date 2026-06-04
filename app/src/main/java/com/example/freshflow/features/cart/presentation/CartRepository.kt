package com.example.freshflow.features.cart.presentation

import com.example.freshflow.features.product.data.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

object CartRepository {

    private val _cartItems =
        MutableStateFlow<List<CartItem>>(emptyList())

    val cartItems =
        _cartItems.asStateFlow()

    fun addToCart(product: Product) {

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
}