package com.example.freshflow.features.home.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.freshflow.features.product.data.Product

@Composable
fun CategoryProductsSection(
    title: String,
    products: List<Product>,
    onProductClick: (Product) -> Unit,
    onFavoriteClick: (Product) -> Unit
) {

    Column {

        Text(
            text = title.replaceFirstChar {
                it.uppercase()
            },

            style =
                MaterialTheme.typography.titleLarge,

            modifier =
                Modifier.padding(horizontal = 16.dp)
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        LazyRow(
            contentPadding =
                PaddingValues(horizontal = 16.dp),

            horizontalArrangement =
                Arrangement.spacedBy(12.dp)
        ) {

            items(products) { product ->

                Box(
                    modifier = Modifier.width(180.dp)
                ) {

                    ProductCard(
                        product = product,
                        onProductClick = onProductClick,
                        onFavoriteClick = {
                            onFavoriteClick(product)
                        }
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )
    }
}