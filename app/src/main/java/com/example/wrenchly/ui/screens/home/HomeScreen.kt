package com.example.wrenchly.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.wrenchly.ui.components.ScreenContainer
import com.example.wrenchly.ui.components.UserProfile
import com.example.wrenchly.ui.components.VehicleDropdown
import com.example.wrenchly.ui.components.VehicleInfoCard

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

        VehicleInfoCard(
            modifier = Modifier.padding(vertical = 26.dp),
            model = "HONDA CIVIC EXL 2019",
            licensePlate = "BRA2E19",
            mileage = "48.213",
            lastMileageUpdate = "22 nov 2026"
        )
    }
}