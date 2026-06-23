package com.example.freshflow.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import com.example.freshflow.ui.theme.FreshFlowTheme
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import dagger.hilt.android.AndroidEntryPoint
import com.example.freshflow.core.navigation.FreshFlowNavGraph
import com.example.freshflow.ui.theme.ThemeViewModel
import androidx.compose.runtime.SideEffect



@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val themeViewModel: ThemeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)


        WindowInsetsControllerCompat(
            window,
            window.decorView
        ).isAppearanceLightStatusBars = false

        setContent {
            val isDark by themeViewModel.isDarkMode.collectAsState()
            SideEffect {

                WindowInsetsControllerCompat(
                    window,
                    window.decorView
                ).isAppearanceLightStatusBars = !isDark
            }

            FreshFlowTheme(
                darkTheme = isDark
            ) {
                FreshFlowNavGraph(
                    themeViewModel = themeViewModel
                )
            }
        }
    }
}