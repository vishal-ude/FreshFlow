package com.example.freshflow.features.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.freshflow.core.navigation.Routes

@Composable
fun PremiumHomeHeader(
    onCategorySelected: (String?) -> Unit,
    onWishlistClick: () -> Unit

    )
{


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.background
            )
    ) {

        Spacer(modifier = Modifier.height(10.dp))

        // TOP DELIVERY BAR

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 18.dp,
                    vertical = 10.dp
                ),

            horizontalArrangement =
                Arrangement.SpaceBetween,

            verticalAlignment =
                Alignment.CenterVertically
        ) {

            // LEFT SIDE - LOCATION

            Row(
                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(
                            MaterialTheme.colorScheme.primary
                        ),

                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = Color.White
                    )
                }

                Spacer(
                    modifier = Modifier.width(12.dp)
                )

                Column {

                    Text(
                        text = "Delivery in 10 mins",
                        style =
                            MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(2.dp)
                    )

                    Text(
                        text = "Pune, Maharashtra",
                        style =
                            MaterialTheme.typography.bodySmall,
                        color =
                            MaterialTheme.colorScheme
                                .onSurfaceVariant
                    )
                }
            }

            // RIGHT SIDE - ICONS

            Row(
                horizontalArrangement =
                    Arrangement.spacedBy(6.dp),

                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Card(
                    shape = CircleShape,
                    colors = CardDefaults.cardColors(
                        containerColor =
                            MaterialTheme.colorScheme.surface
                    )
                ) {

                    IconButton(
                        onClick = {
                            onWishlistClick()
                        },
                        modifier = Modifier.size(40.dp)
                    ) {

                        Icon(
                            Icons.Default.Favorite,
                            contentDescription = null,
                            tint = Color.Red
                        )
                    }
                }

                Card(
                    shape = CircleShape,
                    colors = CardDefaults.cardColors(
                        containerColor =
                            MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 6.dp
                    )
                ) {

                    IconButton(
                        onClick = {},
                        modifier = Modifier.size(40.dp)
                    ) {

                        Icon(
                            Icons.Default.Notifications,
                            contentDescription = null
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))

        // REAL SEARCH BAR

//        OutlinedTextField(
//            value = search,
//
//            onValueChange = {
//                search = it
//            },
//
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(horizontal = 18.dp),
//
//            placeholder = {
//                Text(
//                    "Search fruits, snacks, drinks..."
//                )
//            },
//
//            leadingIcon = {
//                Icon(
//                    Icons.Default.Search,
//                    contentDescription = null,
//
//                    tint =
//                        MaterialTheme.colorScheme.primary
//                )
//            },
//
//            singleLine = true,
//
//            shape = RoundedCornerShape(22.dp),
//
//            colors = OutlinedTextFieldDefaults.colors(
//
//                focusedContainerColor =
//                    MaterialTheme.colorScheme.surface,
//
//                unfocusedContainerColor =
//                    MaterialTheme.colorScheme.surface,
//
//                focusedBorderColor =
//                    MaterialTheme.colorScheme.primary,
//
//                unfocusedBorderColor =
//                    MaterialTheme.colorScheme.surfaceVariant
//            )
//        )
//
//        Spacer(modifier = Modifier.height(18.dp))

        // PREMIUM OFFER CARD

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp),

            shape = RoundedCornerShape(30.dp),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 10.dp
            )
        ) {

            Box(
                modifier = Modifier
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF12B76A),
                                Color(0xFF34D399)
                            )
                        )
                    )
            ) {

                Column(
                    modifier = Modifier.padding(24.dp)
                ) {

                    Text(
                        text = "FreshFlow 🚀",

                        style =
                            MaterialTheme.typography.headlineSmall,

                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(
                        text =
                            "Get fresh groceries delivered instantly at your doorstep.",

                        style =
                            MaterialTheme.typography.bodyMedium,

                        color =
                            Color.White.copy(alpha = 0.9f)
                    )

                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )

                    Button(
                        onClick = {},

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White
                        ),

                        shape = RoundedCornerShape(16.dp)
                    ) {

                        Text(
                            text = "Shop Now",
                            color = Color.Black,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // CATEGORY CHIPS

        var selectedChip by remember {
            mutableStateOf("all")
        }
        LazyRow(
            contentPadding = PaddingValues(
                horizontal = 18.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(
                listOf(
                    "All" to "all",
                    "🥦 Grocery" to "fruits",
                    "🍔 Snacks" to "snacks",
                    "🥛 Dairy" to "dairy",
                    "💄 Beauty" to "personal",
                    "🌾 Grains" to "grains",
                    "🧼 Cleaning" to "cleaning"
                )
            ) { (title, category) ->

                Card(
                    onClick = {

                        selectedChip = category

                        if (category == "all") {
                            onCategorySelected(null)
                        } else {
                            onCategorySelected(category)
                        }
                    },

                    shape = RoundedCornerShape(18.dp),

                    colors = CardDefaults.cardColors(

                        containerColor =

                            if (selectedChip == category)
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.surface
                    ),

                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )
                ) {

                    Text(
                        text = title,

                        modifier = Modifier.padding(
                            horizontal = 18.dp,
                            vertical = 12.dp
                        ),

                        color =

                            if (selectedChip == category)
                                MaterialTheme.colorScheme.onPrimary
                            else
                                MaterialTheme.colorScheme.onSurface,

                        style =
                            MaterialTheme.typography.bodyMedium,

                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))
    }
}