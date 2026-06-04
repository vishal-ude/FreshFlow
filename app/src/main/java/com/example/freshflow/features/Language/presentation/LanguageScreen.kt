package com.example.freshflow.features.language.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Language
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freshflow.features.language.presentation.components.LanguageCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguageScreen(
    navController: NavController,
    viewModel: LanguageViewModel = viewModel()
) {

    val state by viewModel
        .uiState
        .collectAsStateWithLifecycle()

    var saved by remember {
        mutableStateOf(false)
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("Language")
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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Surface(
                shape = MaterialTheme.shapes.extraLarge,
                color =
                    MaterialTheme.colorScheme
                        .primaryContainer,

                modifier = Modifier
                    .size(90.dp)
                    .align(Alignment.CenterHorizontally)
            ) {

                Box(
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        Icons.Default.Language,
                        contentDescription = null,
                        modifier = Modifier.size(42.dp)
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Text(
                text = "Choose Language",
                style =
                    MaterialTheme.typography
                        .headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text(
                text =
                    "Select your preferred language for FreshFlow.",

                color =
                    MaterialTheme.colorScheme
                        .onSurfaceVariant
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                items(state.languages) { language ->

                    LanguageCard(
                        language = language,

                        selected =
                            state.selectedLanguage ==
                                    language.code,

                        onClick = {
                            viewModel.selectLanguage(
                                language.code
                            )
                        }
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Button(
                onClick = {

                    saved = true

                    // Later:
                    // DataStore save language
                },

                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text =
                        if (saved)
                            "Saved ✓"
                        else
                            "Confirm Selection"
                )
            }

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text =
                    "More languages coming soon",

                modifier =
                    Modifier.align(
                        Alignment.CenterHorizontally
                    ),

                color =
                    MaterialTheme.colorScheme
                        .onSurfaceVariant
            )
        }
    }
}