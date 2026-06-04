package com.example.freshflow.features.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun HeroBanner() {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),

        shape = RoundedCornerShape(28.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )
    ) {

        Box(
            modifier = Modifier
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.tertiary
                        )
                    )
                )
                .fillMaxWidth()
        ) {

            Column(
                modifier = Modifier
                    .padding(24.dp)
            ) {

                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color =
                        MaterialTheme.colorScheme.surface
                            .copy(alpha = 0.2f)
                ) {

                    Row(
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 6.dp
                        ),
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Icon(
                            Icons.Default.LocalOffer,
                            contentDescription = null,
                            tint =
                                MaterialTheme.colorScheme
                                    .onPrimary
                        )

                        Spacer(
                            modifier = Modifier.width(6.dp)
                        )

                        Text(
                            text = "LIMITED OFFER",
                            color =
                                MaterialTheme.colorScheme
                                    .onPrimary
                        )
                    }
                }

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                Text(
                    text =
                        "Fresh Grocery\nDelivered Fast 🚀",

                    style =
                        MaterialTheme.typography
                            .headlineMedium,

                    fontWeight = FontWeight.Bold,

                    color =
                        MaterialTheme.colorScheme
                            .onPrimary
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text =
                        "Get fruits, vegetables and daily essentials delivered to your doorstep.",

                    color =
                        MaterialTheme.colorScheme
                            .onPrimary
                            .copy(alpha = 0.9f)
                )

                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                Button(
                    onClick = { },

                    shape =
                        RoundedCornerShape(14.dp),

                    colors =
                        ButtonDefaults.buttonColors(
                            containerColor =
                                MaterialTheme.colorScheme
                                    .surface,

                            contentColor =
                                MaterialTheme.colorScheme
                                    .primary
                        )
                ) {

                    Text("Shop Now")

                    Spacer(
                        modifier = Modifier.width(6.dp)
                    )

                    Icon(
                        Icons.Default.ArrowForward,
                        contentDescription = null
                    )
                }
            }
        }
    }
}