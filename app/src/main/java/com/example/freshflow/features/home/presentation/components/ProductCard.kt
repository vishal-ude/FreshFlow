package com.example.freshflow.features.home.presentation.components

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.freshflow.core.components.AppCard
import com.example.freshflow.features.cart.presentation.CartRepository
import com.example.freshflow.features.product.data.Product

@Composable
fun ProductCard(
    product: Product,
    onFavoriteClick: () -> Unit = {},
    onProductClick: (Product) -> Unit
) {

    val context = LocalContext.current

    AppCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onProductClick(product)
            }
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            ) {

                AsyncImage(
                    model = product.thumbnail,
                    contentDescription = product.title,
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant,
                            RoundedCornerShape(14.dp)
                        ),
                    contentScale = ContentScale.Crop
                )

                Card(
                    modifier = Modifier
                        .padding(8.dp)
                        .align(Alignment.TopEnd),
                    shape = CircleShape,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 6.dp
                    )
                ) {
                    IconButton(
                        onClick = {
                            onFavoriteClick()
                        },

                    ) {
                        Icon(
                            imageVector =
                                if (product.isFavorite)
                                    Icons.Default.Favorite
                                else
                                    Icons.Default.FavoriteBorder,
                            contentDescription = "Wishlist",
                            tint =
                                if (product.isFavorite)
                                    Color.Red
                                else
                                    MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Fresh Pick",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = product.title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = product.unit,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.SpaceBetween,
                verticalAlignment =
                    Alignment.CenterVertically
            ) {
                Text(
                    text = "₹${product.price}",
                    style = MaterialTheme.typography.titleMedium
                )

                OutlinedButton(
                    onClick = {
                        CartRepository.addToCart(product)
                        Toast.makeText(
                            context,
                            "${product.title} Added to cart 🛒",
                            Toast.LENGTH_SHORT
                        ).show()

                    },

                    border = BorderStroke(
                        1.5.dp,
                        MaterialTheme.colorScheme.primary
                    ),

                    shape = RoundedCornerShape(12.dp),

                    contentPadding = PaddingValues(0.dp),

                    modifier = Modifier.size(
                        width = 42.dp,
                        height = 42.dp
                    )
                ) {

                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add To Cart",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}