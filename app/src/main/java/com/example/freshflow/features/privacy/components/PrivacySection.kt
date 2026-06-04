package com.example.freshflow.features.privacy.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
fun PrivacySection(
    icon: ImageVector,
    title: String,
    content: List<String>
) {

    Card {

        Column(
            modifier =
                Modifier.padding(16.dp)
        ) {

            Row {

                Icon(
                    icon,
                    contentDescription = null
                )

                Spacer(
                    modifier =
                        Modifier.width(8.dp)
                )

                Text(
                    title,
                    style =
                        MaterialTheme.typography
                            .titleLarge
                )
            }

            Spacer(
                modifier =
                    Modifier.height(12.dp)
            )

            content.forEach {

                Text(
                    text = "• $it"
                )

                Spacer(
                    modifier =
                        Modifier.height(6.dp)
                )
            }
        }
    }
}