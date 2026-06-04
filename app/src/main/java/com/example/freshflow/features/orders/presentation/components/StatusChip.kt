package com.example.freshflow.features.orders.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.freshflow.features.orders.data.OrderStatus

@Composable
fun StatusChip(
    status: OrderStatus
) {

    val backgroundColor = when(status) {
        OrderStatus.ACTIVE -> Color(0xFFFFF3E0)
        OrderStatus.DELIVERED -> Color(0xFFE8F5E9)
        OrderStatus.CANCELLED -> Color(0xFFFFEBEE)
    }

    val textColor = when(status) {
        OrderStatus.ACTIVE -> Color(0xFFFF9800)
        OrderStatus.DELIVERED -> Color(0xFF2E7D32)
        OrderStatus.CANCELLED -> Color(0xFFD32F2F)
    }

    Row(
        modifier = Modifier
            .background(
                backgroundColor,
                RoundedCornerShape(50)
            )
            .padding(
                horizontal = 10.dp,
                vertical = 6.dp
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = when(status) {
                OrderStatus.ACTIVE ->
                    Icons.Default.LocalShipping

                OrderStatus.DELIVERED ->
                    Icons.Default.CheckCircle

                OrderStatus.CANCELLED ->
                    Icons.Default.Cancel
            },
            contentDescription = null,
            tint = textColor,
            modifier = Modifier.size(16.dp)
        )

        Spacer(modifier = Modifier.width(4.dp))

        Text(
            text = status.name,
            color = textColor,
            style = MaterialTheme.typography.labelMedium
        )
    }
}