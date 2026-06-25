package com.example.freshflow.features.product.data

import android.util.Log
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import javax.inject.Inject

class ProductRepository @Inject constructor(
    private val supabase: SupabaseClient
) {

    suspend fun getProducts(): List<Product> {
        Log.d("SUPABASE", "Start Fetch")

        val response = supabase
            .from("product")
            .select()

        Log.d("SUPABASE", "Raw response: ${response.data}")

        val products = response.decodeList<Product>()
        products.firstOrNull()?.let {
            Log.d("SUPABASE", "image: ${it.image}, thumbnail: ${it.thumbnail}")
        }

        return products
    }

}
