package com.example.freshflow.features.orders.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.freshflow.features.orders.data.Order

@Composable
fun ActiveOrderCard(
    order: Order,
    onTrackClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Column {

                    Text(
                        text = "ORDER #${order.id}",
                        style =
                            MaterialTheme.typography.labelMedium
                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(
                        text = "Arriving in 12 mins",
                        style =
                            MaterialTheme.typography.titleMedium,

                        fontWeight = FontWeight.Bold
                    )
                }

                StatusChip(
                    status = order.status
                )
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Divider()

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.SpaceBetween,

                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Text(
                    text = "₹${order.amount}",
                    style =
                        MaterialTheme.typography.titleLarge,

                    color =
                        MaterialTheme.colorScheme.primary,

                    fontWeight = FontWeight.Bold
                )

                Button(
                    onClick = onTrackClick
                ) {

                    Icon(
                        Icons.Default.NearMe,
                        contentDescription = null
                    )

                    Spacer(
                        modifier = Modifier.width(6.dp)
                    )

                    Text("Track Order")
                }
            }
        }
    }
}