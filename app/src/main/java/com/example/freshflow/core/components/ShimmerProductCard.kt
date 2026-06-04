package com.example.freshflow.core.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ShimmerProductCard() {
    Column(
        modifier = Modifier
            .width(180.dp)
            .padding(4.dp)
    ) {

        ShimmerEffect(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        ShimmerEffect(
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(18.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        ShimmerEffect(
            modifier = Modifier
                .fillMaxWidth(0.5f)
                .height(14.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            ShimmerEffect(
                modifier = Modifier
                    .width(60.dp)
                    .height(18.dp)
            )

            ShimmerEffect(
                modifier = Modifier
                    .size(36.dp)
            )
        }
    }
}