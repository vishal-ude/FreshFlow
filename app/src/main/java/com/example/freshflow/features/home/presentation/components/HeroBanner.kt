package com.example.freshflow.features.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun HeroBanner() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        Box(
            modifier = Modifier
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color(0xFF12B76A),
                            Color(0xFF006D3C)
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Column {
                Text(
                    "FLASH SALE",
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    "Fresh Harvest\nUp to 40% Off",
                    color = Color.White,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(onClick = {}) {
                    Text("Shop Now")
                }
            }
        }
    }
}