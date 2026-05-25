package com.example.freshflow.features.auth.presentation.otp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

@Composable
fun OtpScreen(
    navController: NavController,
    phone: String,
    viewModel: OtpViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val snackbar = remember { SnackbarHostState() }

    LaunchedEffect(state.errorMessage) {
        state.errorMessage?.let {
            snackbar.showSnackbar(it)
            viewModel.clearError()
        }
    }

    LaunchedEffect(state.verifySuccess) {
        if (state.verifySuccess) {
            navController.navigate("home") {
                popUpTo("login") { inclusive = true }
            }
        }
    }

//    LaunchedEffect(state.verifySuccess) {
//        if (state.verifySuccess) {
//            if (state.isNewUser) {
//                navController.navigate("profile_setup")
//            } else {
//                navController.navigate("location")
//            }
//        }
//    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbar) }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFFF9F9FF),
                            Color(0xFFEFFFF6)
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(modifier = Modifier.height(80.dp))

                Text(
                    "FreshFlow",
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF006D3C)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    "Enter your 6-digit code",
                    style = MaterialTheme.typography.headlineSmall
                )

                Text(
                    "Sent to +91 $phone",
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(40.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    repeat(6) { index ->
                        BasicTextField(
                            value = state.otp[index],
                            onValueChange = {
                                viewModel.updateOtp(index, it)
                            },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number
                            ),
                            textStyle = TextStyle(
                                fontSize = 24.sp
                            ),
                            modifier = Modifier
                                .size(50.dp)
                                .background(
                                    Color.White,
                                    RoundedCornerShape(12.dp)
                                )
                                .padding(14.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(30.dp))

                if (state.resendTimer > 0) {
                    Text("Resend in ${state.resendTimer}s")
                } else {
                    TextButton(
                        onClick = {
                            viewModel.resendOtp(phone)
                        }
                    ) {
                        Text("Resend OTP")
                    }
                }

                Spacer(modifier = Modifier.height(30.dp))

                Button(
                    onClick = {
                        viewModel.verifyOtp(phone)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = !state.isLoading
                ) {
                    if (state.isLoading) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    } else {
                        Text("Verify")
                    }
                }
            }
        }
    }
}