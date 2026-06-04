package com.example.freshflow.features.payment.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.freshflow.features.payment.data.PaymentMethod
import com.example.freshflow.features.payment.data.PaymentType

@Composable
fun PaymentCard(
    payment: PaymentMethod
) {

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(20.dp),

        border =
            if (payment.isPrimary)
                BorderStroke(
                    2.dp,
                    MaterialTheme.colorScheme.primary
                )
            else null
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment =
                Alignment.CenterVertically
        ) {

            Surface(
                shape = CircleShape,
                color =
                    MaterialTheme.colorScheme
                        .primaryContainer
            ) {

                Icon(
                    imageVector =
                        when(payment.type) {

                            PaymentType.CARD ->
                                Icons.Default.CreditCard

                            PaymentType.UPI ->
                                Icons.Default.Payments

                            PaymentType.WALLET ->
                                Icons.Default.AccountBalanceWallet
                        },

                    contentDescription = null,

                    modifier =
                        Modifier.padding(10.dp)
                )
            }

            Spacer(
                modifier = Modifier.width(12.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = payment.title,
                    style =
                        MaterialTheme.typography
                            .titleMedium
                )

                Text(
                    text = payment.subtitle,
                    color =
                        MaterialTheme.colorScheme
                            .onSurfaceVariant
                )
            }

            if (payment.isPrimary) {

                AssistChip(
                    onClick = {},
                    label = {
                        Text("Primary")
                    }
                )
            }
        }
    }
}