package com.example.freshflow.features.address.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddLocationAlt
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freshflow.features.address.domain.model.AddressModel
import com.example.freshflow.features.address.presentation.components.AddressCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddressScreen(
    navController: NavController,
    viewModel: AddressViewModel = viewModel()
) {

    val state by viewModel
        .uiState
        .collectAsStateWithLifecycle()

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text(
                        "Saved Addresses"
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
                        Icons.Default.AddLocationAlt,
                        contentDescription = null
                    )
                },

                text = {
                    Text(
                        "Add Address"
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

                Text(
                    text =
                        "Manage your delivery locations",

                    style =
                        MaterialTheme.typography
                            .bodyLarge,

                    color =
                        MaterialTheme.colorScheme
                            .onSurfaceVariant
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )
            }

            items(state.addresses) { address ->

                AddressCard(
                    address = address,
                    onClick = {

                    }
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