package com.example.freshflow.features.orders.data

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import javax.inject.Inject

class OrderRepository @Inject constructor(
    private val supabase: SupabaseClient
) {

    suspend fun placeOrder(order: OrderEntity) {
        supabase
            .from("orders")
            .insert(order)
    }

    suspend fun getLatestOrder(): Order? {
        return try {
            supabase
                .from("orders")
                .select()
                .decodeList<OrderSupabaseDto>()
                .lastOrNull()
                ?.toOrder()
        } catch (e: Exception) {
            null
        }
    }

    suspend fun getRiderLiveLocation(orderId: String): RiderLiveData? {
        return try {
            supabase
                .from("orders")
                .select {
                    filter { eq("order_id", orderId) }
                }
                .decodeSingle<RiderLiveData>()
        } catch (e: Exception) {
            null
        }
    }
}

@kotlinx.serialization.Serializable
data class RiderLiveData(
    val rider_lat: Double = 0.0,
    val rider_lng: Double = 0.0,
    val order_step: Int = 1
)