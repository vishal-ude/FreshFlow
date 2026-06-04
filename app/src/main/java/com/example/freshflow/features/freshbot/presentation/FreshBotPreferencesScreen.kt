package com.example.freshflow.features.freshbot.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freshflow.core.components.AppCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FreshBotPreferencesScreen(
    navController: NavController,
    viewModel: FreshBotViewModel = viewModel()
) {

    val state by viewModel
        .uiState
        .collectAsStateWithLifecycle()

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("FreshBot AI")
                },

                navigationIcon = {

                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            Icons.Default.ArrowBack,
                            null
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

                AppCard {

                    Column(
                        modifier =
                            Modifier.padding(20.dp)
                    ) {

                        Icon(
                            Icons.Default.Psychology,
                            contentDescription = null,
                            modifier =
                                Modifier.size(48.dp)
                        )

                        Spacer(
                            modifier =
                                Modifier.height(12.dp)
                        )

                        Text(
                            text = "FreshBot AI",
                            style =
                                MaterialTheme.typography
                                    .headlineSmall
                        )

                        Text(
                            text =
                                "Personalize your grocery assistant"
                        )
                    }
                }
            }

            item {

                PreferenceSwitch(
                    title = "Voice Responses",
                    subtitle =
                        "FreshBot will speak answers aloud",

                    checked =
                        state.voiceResponses,

                    onCheckedChange = {
                        viewModel.toggleVoice()
                    }
                )
            }

            item {

                PreferenceSwitch(
                    title = "Show Recipes",
                    subtitle =
                        "Recipe recommendations",

                    checked =
                        state.showRecipes,

                    onCheckedChange = {
                        viewModel.toggleRecipes()
                    }
                )
            }

            item {

                PreferenceSwitch(
                    title = "Order Suggestions",
                    subtitle =
                        "AI detects missing items",

                    checked =
                        state.orderSuggestions,

                    onCheckedChange = {
                        viewModel.toggleSuggestions()
                    }
                )
            }

            item {

                AppCard(
                    modifier =
                        Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier =
                            Modifier.padding(20.dp)
                    ) {

                        Text(
                            text =
                                "Premium Intelligence",

                            style =
                                MaterialTheme
                                    .typography
                                    .titleLarge
                        )

                        Spacer(
                            modifier =
                                Modifier.height(8.dp)
                        )

                        Text(
                            text =
                                "FreshBot learns shopping habits and improves recommendations."
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PreferenceSwitch(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: () -> Unit
) {

    AppCard {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            horizontalArrangement =
                Arrangement.SpaceBetween
        ) {

            Column(
                modifier =
                    Modifier.weight(1f)
            ) {

                Text(title)

                Text(
                    subtitle,
                    color =
                        MaterialTheme.colorScheme
                            .onSurfaceVariant
                )
            }

            Switch(
                checked = checked,
                onCheckedChange = {
                    onCheckedChange()
                }
            )
        }
    }
}