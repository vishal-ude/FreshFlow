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

    suspend fun getLatestOrder(): OrderEntity? {

        return supabase
            .from("orders")
            .select()
            .decodeList<OrderEntity>()
            .lastOrNull()
    }
}