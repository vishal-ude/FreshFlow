package com.example.freshflow.features.product.data

import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
@Serializable
data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val image: String,
    val category: String,
    val unit: String,
    val rating: Double,
    val thumbnail: String = "",
    @Transient val isFavorite: Boolean = false
): Parcelable