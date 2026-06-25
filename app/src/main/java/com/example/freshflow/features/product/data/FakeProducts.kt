package com.example.freshflow.features.product.data

// हा इम्पॉर्ट असणे अत्यंत गरजेचे आहे, ज्यामुळे Product क्लास ओळखला जाईल
import com.example.freshflow.features.product.data.Product

object FakeProducts {
    val products = listOf(
        Product(
            id = 1,
            title = "Fresh Apple",
            price = 120.0,
            image = "https://images.unsplash.com/photo-1560806887-1e4cd0b6cbd6",
            category = "Fruits",
            unit = "1 kg",
            rating = 4.5,
            isFavorite = false
        ),
        Product(
            id = 2,
            title = "Organic Banana",
            price = 50.0,
            image = "https://images.unsplash.com/photo-1571771894821-ce9b6c11b08e",
            category = "Fruits",
            unit = "1 Dozen",
            rating = 4.2,
            isFavorite = false
        ),
        Product(
            id = 3,
            title = "Fresh Broccoli",
            price = 80.0,
            image = "https://images.unsplash.com/photo-1515671145453-2aae68bf51bf",
            category = "Vegetables",
            unit = "500 g",
            rating = 4.6,
            isFavorite = false
        ),
        Product(
            id = 4,
            title = "Carrot Local",
            price = 40.0,
            image = "https://images.unsplash.com/photo-1598170845058-32b9d6a5da37",
            category = "Vegetables",
            unit = "1 kg",
            rating = 4.0,
            isFavorite = false
        ),
        Product(
            id = 5,
            title = "Amul Fresh Milk",
            price = 28.0,
            image = "https://images.unsplash.com/photo-1550583724-b2692b85b150",
            category = "Dairy",
            unit = "500 ml",
            rating = 4.7,
            isFavorite = false
        )
    )
}