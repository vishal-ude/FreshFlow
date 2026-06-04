package com.example.freshflow.features.product.data
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val thumbnail: String,
    val category: String,
    val unit: String = "1 unit",
    val isFavorite: Boolean = false
) : Parcelable