package com.example.wrenchly.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.wrenchly.ui.components.ScreenContainer
import com.example.wrenchly.ui.components.UserProfile
import com.example.wrenchly.ui.components.VehicleDropdown

@Composable
fun HomeScreen() {
    ScreenContainer {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            UserProfile(
                greeting = "Bem-vindo,",
                name = "Rafael",
                onClick = {}
            )
            VehicleDropdown()
        }
    }
}