package com.example.freshflow.features.wishlist.presentation.components

import com.example.freshflow.features.product.data.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

object WishlistRepository {

    private val _wishlistProducts =
        MutableStateFlow<List<Product>>(emptyList())

    val wishlistProducts =
        _wishlistProducts.asStateFlow()

    fun toggle(product: Product) {

        val current =
            _wishlistProducts.value.toMutableList()

        if (current.any { it.id == product.id }) {

            current.removeAll {
                it.id == product.id
            }

        } else {

            current.add(product)
        }

        _wishlistProducts.value = current
    }

    fun remove(productId: Int) {

        _wishlistProducts.value =
            _wishlistProducts.value.filter {
                it.id != productId
            }
    }
}