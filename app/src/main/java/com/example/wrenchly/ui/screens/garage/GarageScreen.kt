package com.example.wrenchly.ui.screens.garage

import androidx.compose.runtime.Composable
import com.example.wrenchly.R
import com.example.wrenchly.ui.components.ScreenContainer
import com.example.wrenchly.ui.components.ScreenHeader
import com.example.wrenchly.ui.components.VehicleStatusCard

@Composable
fun GarageScreen() {
    ScreenContainer {
        ScreenHeader(
            showBackButton = false,
            onGoBackClick = {}
        )

        VehicleStatusCard(
            icon = R.drawable.ic_type_car,
            nameVehicle = "Honda Civic EXL 2019",
            licensePlate = "BRA2E19",
            mileage = "48.213",
            maintenanceStatus = "Tudo em dia"
        )
    }
}