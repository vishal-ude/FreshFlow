package com.example.freshflow.features.product.data

import com.example.freshflow.features.product.data.ProductResponse
import retrofit2.http.GET

interface ProductApi {
    @GET("product")
    suspend fun getProducts(): ProductResponse
}