package com.example.freshflow.features.support.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpSupportScreen(
    navController: NavController
) {

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("Help Center")
                },

                navigationIcon = {

                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = null
                        )
                    }
                }
            )
        }

    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),

            contentPadding =
                PaddingValues(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {

            item {

                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    modifier =
                        Modifier.fillMaxWidth(),

                    label = {
                        Text("Search help...")
                    },

                    leadingIcon = {
                        Icon(
                            Icons.Default.Search,
                            null
                        )
                    }
                )
            }

            item {

                Text(
                    text = "FAQ Categories",
                    style =
                        MaterialTheme.typography
                            .titleLarge
                )
            }

            item {

                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    SupportCategory(
                        "Orders",
                        Icons.Default.Inventory
                    )

                    SupportCategory(
                        "Payments",
                        Icons.Default.Payments
                    )
                }
            }

            item {

                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    SupportCategory(
                        "Refunds",
                        Icons.Default.CurrencyExchange
                    )

                    SupportCategory(
                        "Delivery",
                        Icons.Default.LocalShipping
                    )
                }
            }

            item {

                Text(
                    text = "Contact Us",
                    style =
                        MaterialTheme.typography
                            .titleLarge
                )
            }

            item {

                ContactCard(
                    title = "Chat With Us",
                    subtitle =
                        "Live agents available 24/7",

                    icon = Icons.Default.Chat
                )
            }

            item {

                ContactCard(
                    title = "Email Support",
                    subtitle =
                        "Response within 4 hours",

                    icon = Icons.Default.Email
                )
            }

            item {

                ContactCard(
                    title = "Call Hotline",
                    subtitle =
                        "Mon - Fri, 9 AM - 6 PM",

                    icon = Icons.Default.Call
                )
            }

            item {

                Text(
                    text = "Popular Articles",
                    style =
                        MaterialTheme.typography
                            .titleLarge
                )
            }

            item {

                ArticleItem(
                    "How do I change my address?"
                )
            }

            item {

                ArticleItem(
                    "How can I track my order?"
                )
            }

            item {

                ArticleItem(
                    "Refund policy explained"
                )
            }

            item {

                Spacer(
                    modifier =
                        Modifier.height(50.dp)
                )
            }
        }
    }
}

@Composable
fun SupportCategory(
    title: String,
    icon: ImageVector
) {

    Card(
        modifier = Modifier.width(160.dp)
    ) {

        Column(
            modifier =
                Modifier.padding(16.dp)
        ) {

            Icon(
                icon,
                contentDescription = null
            )

            Spacer(
                modifier =
                    Modifier.height(8.dp)
            )

            Text(title)
        }
    }
}

@Composable
fun ContactCard(
    title: String,
    subtitle: String,
    icon: ImageVector
) {

    Card {

        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
        ) {

            Icon(
                icon,
                contentDescription = null
            )

            Spacer(
                modifier =
                    Modifier.width(12.dp)
            )

            Column {

                Text(title)

                Text(
                    subtitle,
                    color =
                        MaterialTheme.colorScheme
                            .onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun ArticleItem(
    title: String
) {

    Card {

        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),

            horizontalArrangement =
                Arrangement.SpaceBetween
        ) {

            Text(title)

            Icon(
                Icons.Default.ChevronRight,
                contentDescription = null
            )
        }
    }
}