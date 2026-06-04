package com.example.freshflow.features.privacy.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Cookie
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.freshflow.features.privacy.presentation.components.PrivacySection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyScreen(
    navController: NavController
) {

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("Privacy Policy")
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
        },

        bottomBar = {

            Surface(
                tonalElevation = 8.dp
            ) {

                Button(
                    onClick = {
                        navController.popBackStack()
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {

                    Text("I Understand")
                }
            }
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

                Card {

                    Column(
                        modifier =
                            Modifier.padding(20.dp)
                    ) {

                        Text(
                            text =
                                "Your Data, Protected",

                            style =
                                MaterialTheme
                                    .typography
                                    .headlineSmall,

                            color =
                                MaterialTheme
                                    .colorScheme
                                    .primary
                        )

                        Spacer(
                            modifier =
                                Modifier.height(8.dp)
                        )

                        Text(
                            text =
                                "At FreshFlow, we treat privacy as a fundamental right and secure all customer information."
                        )
                    }
                }
            }

            item {

                PrivacySection(
                    icon = Icons.Default.Inventory2,
                    title = "Data Collection",
                    content = listOf(
                        "Name, Email and Phone Number",
                        "Delivery Address Information",
                        "Secure Payment Details"
                    )
                )
            }

            item {

                PrivacySection(
                    icon = Icons.Default.Security,
                    title = "Security Measures",
                    content = listOf(
                        "TLS / SSL Encryption",
                        "Secure Cloud Storage",
                        "Restricted Data Access"
                    )
                )
            }

            item {

                PrivacySection(
                    icon = Icons.Default.Cookie,
                    title = "Cookies Policy",
                    content = listOf(
                        "Essential Cookies",
                        "Analytics Cookies",
                        "Personalized Shopping Experience"
                    )
                )
            }

            item {

                Card {

                    Column(
                        modifier =
                            Modifier.padding(16.dp)
                    ) {

                        Text(
                            text =
                                "Last Updated",

                            fontWeight =
                                FontWeight.Bold
                        )

                        Spacer(
                            modifier =
                                Modifier.height(4.dp)
                        )

                        Text(
                            text =
                                "October 24, 2023"
                        )
                    }
                }
            }

            item {
                Spacer(
                    modifier =
                        Modifier.height(80.dp)
                )
            }
        }
    }
}