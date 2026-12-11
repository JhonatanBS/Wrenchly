package com.example.wrenchly.ui.screens.home

import androidx.compose.runtime.Composable
import com.example.wrenchly.ui.components.ScreenContainer
import com.example.wrenchly.ui.components.UserProfile
import com.example.wrenchly.ui.components.VehicleDropdown

@Composable
fun HomeScreen() {
    ScreenContainer {
        UserProfile(
            greeting = "Bem vindo",
            name = "Rafael",
            onClick = {}
        )

        VehicleDropdown()
    }
}