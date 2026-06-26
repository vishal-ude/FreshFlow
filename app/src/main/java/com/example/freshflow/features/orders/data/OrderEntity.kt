package com.example.freshflow.features.orders.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OrderEntity(

    val order_id: String,

    val address: String,

    val total_amount: Double,

    val item_count: Int,

    val status: String = "Placed"

)

@Serializable
data class OrderSupabaseDto(
    @SerialName("order_id")
    val id: String = "",          // ← "id" se "order_id" map karo

    val title: String = "",
    val date: String = "",
    val item_count: Int = 0,      // ← yeh already match karta hai
    val status: String = "ACTIVE",
    val delivery_partner: String = "",
    val delivery_partner_rating: Float = 0f,
    val delivery_partner_phone: String = "",
    val store_lat: Double = 0.0,
    val store_lng: Double = 0.0,
    val rider_lat: Double = 0.0,
    val rider_lng: Double = 0.0,
    val customer_lat: Double = 0.0,
    val customer_lng: Double = 0.0,
    val order_step: Int = 1,

    @SerialName("total_amount")
    val amount: Double = 0.0,
) {
    fun toOrder() = Order(
        id = id,
        title = title,
        date = date,
        amount = amount,
        itemCount = item_count,   // ← item_count → itemCount
        status = when (status) {
            "DELIVERED" -> OrderStatus.DELIVERED
            "CANCELLED" -> OrderStatus.CANCELLED
            else -> OrderStatus.ACTIVE
        },
        imageUrls = emptyList(),
        delivery_partner = delivery_partner,
        delivery_partner_rating = delivery_partner_rating,
        delivery_partner_phone = delivery_partner_phone,
        store_lat = store_lat,
        store_lng = store_lng,
        rider_lat = rider_lat,
        rider_lng = rider_lng,
        customer_lat = customer_lat,
        customer_lng = customer_lng,
        order_step = order_step
    )
}