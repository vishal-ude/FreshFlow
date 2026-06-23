package com.example.freshflow.features.cart.data


data class Coupon(
    val code: String,
    val minOrderAmount: Int,
    val discountAmount: Int
)