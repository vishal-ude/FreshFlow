package com.example.freshflow.features.wishlist.presentation.components

import android.R.attr.onClick
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.freshflow.core.components.AppCard
import com.example.freshflow.features.product.data.Product

@Composable
fun WishlistCard(
    product: Product,
    onRemove: () -> Unit,
    onAddToCart: () -> Unit,
    onClick: () -> Unit
) {

    AppCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
    ){

        Column {

            Box {

                AsyncImage(
                    model = product.thumbnail,
                    contentDescription = product.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp),
                    contentScale = ContentScale.Crop
                )

                Card(
                    modifier = Modifier
                        .padding(8.dp)
                        .align(Alignment.TopEnd),

                    shape = CircleShape
                ) {

                    IconButton(
                        onClick = onRemove
                    ) {

                        Icon(
                            Icons.Default.Favorite,
                            contentDescription = null,
                            tint = Color.Red
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.padding(12.dp)
            ) {

                Text(
                    text = product.title,
                    style =
                        MaterialTheme.typography.titleSmall
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(
                    text = product.unit,
                    color =
                        MaterialTheme.colorScheme
                            .onSurfaceVariant
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement =
                        Arrangement.SpaceBetween,
                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Text(
                        text = "₹${product.price}",
                        style =
                            MaterialTheme.typography
                                .titleMedium,

                        color =
                            MaterialTheme.colorScheme
                                .primary
                    )

                    FilledIconButton(
                        onClick = onAddToCart
                    ) {

                        Icon(
                            Icons.Default.ShoppingCart,
                            contentDescription = null
                        )
                    }
                }
            }
        }
    }
}