package com.example.freshflow.features.home.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SearchBar() {
    OutlinedTextField(
        value = "",
        onValueChange = {},
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        placeholder = {
            Text("Search fresh groceries...")
        },
        leadingIcon = {
            Icon(Icons.Default.Search, null)
        },
        trailingIcon = {
            Row {
                Icon(Icons.Default.Mic, null)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.Default.QrCodeScanner, null)
            }
        }
    )
}