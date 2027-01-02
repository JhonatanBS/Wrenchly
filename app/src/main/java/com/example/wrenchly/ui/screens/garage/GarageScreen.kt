package com.example.wrenchly.ui.screens.garage

import androidx.compose.runtime.Composable
import com.example.wrenchly.ui.components.ScreenContainer
import com.example.wrenchly.ui.components.ScreenHeader

@Composable
fun GarageScreen() {
    ScreenContainer {
        ScreenHeader(
            showBackButton = false,
            onGoBackClick = {}
        )
    }
}