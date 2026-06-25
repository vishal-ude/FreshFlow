package com.example.freshflow.features.orders.data

import kotlinx.serialization.Serializable

@Serializable
data class OrderEntity(

    val order_id: String,

    val address: String,

    val total_amount: Double,

    val status: String = "Placed"

)