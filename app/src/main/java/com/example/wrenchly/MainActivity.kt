package com.example.wrenchly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.wrenchly.ui.screens.home.HomeScreen
import com.example.wrenchly.ui.theme.WrenchlyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WrenchlyTheme {
                HomeScreen(viewModel())
            }
        }
    }
}