package com.example.freshflow.features.address.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.freshflow.features.address.data.Address

@Composable
fun AddressCard(
    address: Address,
    onEditClick: () -> Unit = {}
) {

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(20.dp),

        border =
            if (address.isDefault)
                BorderStroke(
                    2.dp,
                    MaterialTheme.colorScheme.primary
                )
            else null,

        colors = CardDefaults.cardColors(
            containerColor =
                MaterialTheme.colorScheme.surface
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

                Row(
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
                                when (address.title) {
                                    "Home" ->
                                        Icons.Default.Home

                                    "Work" ->
                                        Icons.Default.Work

                                    else ->
                                        Icons.Default.LocationOn
                                },

                            contentDescription = null,

                            modifier =
                                Modifier.padding(10.dp)
                        )
                    }

                    Spacer(
                        modifier = Modifier.width(12.dp)
                    )

                    Column {

                        Row(
                            verticalAlignment =
                                Alignment.CenterVertically
                        ) {

                            Text(
                                text = address.title,
                                style =
                                    MaterialTheme.typography
                                        .titleMedium
                            )

                            if (address.isDefault) {

                                Spacer(
                                    modifier =
                                        Modifier.width(8.dp)
                                )

                                AssistChip(
                                    onClick = {},
                                    label = {
                                        Text("Default")
                                    }
                                )
                            }
                        }
                    }
                }

                IconButton(
                    onClick = onEditClick
                ) {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = null
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = address.address,
                color =
                    MaterialTheme.colorScheme
                        .onSurfaceVariant
            )
        }
    }
}