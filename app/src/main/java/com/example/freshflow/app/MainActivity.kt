package com.example.freshflow.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.freshflow.core.navigation.FreshFlowNavGraph
import com.example.freshflow.ui.theme.FreshFlowTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FreshFlowTheme {
                FreshFlowNavGraph()
            }
        }
    }
}