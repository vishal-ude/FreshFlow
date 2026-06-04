package com.example.freshflow.features.payment.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freshflow.features.payment.presentation.components.PaymentCard
import com.example.freshflow.features.payment.presentation.components.SecureBanner

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentScreen(
    navController: NavController,
    viewModel: PaymentViewModel = viewModel()
) {

    val state by viewModel
        .uiState
        .collectAsStateWithLifecycle()

    Scaffold(

        topBar = {

            TopAppBar(
                title = {
                    Text(
                        "Payment Methods"
                    )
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

        floatingActionButton = {

            ExtendedFloatingActionButton(
                onClick = {

                },

                icon = {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = null
                    )
                },

                text = {
                    Text(
                        "Add Payment"
                    )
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
                Arrangement.spacedBy(14.dp)
        ) {

            item {

                SecureBanner()
            }

            item {

                Text(
                    text = "Saved Methods",
                    style =
                        MaterialTheme.typography
                            .titleLarge
                )
            }

            items(
                state.methods
            ) { payment ->

                PaymentCard(
                    payment = payment
                )
            }

            item {

                Spacer(
                    modifier = Modifier.height(100.dp)
                )
            }
        }
    }
}