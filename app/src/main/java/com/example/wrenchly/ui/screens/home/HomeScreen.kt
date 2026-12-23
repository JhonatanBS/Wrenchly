package com.example.wrenchly.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.wrenchly.R
import com.example.wrenchly.ui.components.MaintenanceAlertCard
import com.example.wrenchly.ui.components.QuickActionsSection
import com.example.wrenchly.ui.components.ScreenContainer
import com.example.wrenchly.ui.components.ServiceHistoryItem
import com.example.wrenchly.ui.components.UserProfile
import com.example.wrenchly.ui.components.VehicleInfoCard

@Composable
fun HomeScreen(viewModel: HomeViewModel, navigateToNotifications: () -> Unit) {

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

            Surface(
                onClick = navigateToNotifications,
                color = Color.Transparent
            ) {
                Icon(
                    modifier = Modifier.size(24.dp),
                    painter = painterResource(
                        R.drawable.ic_notification

                    ),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }

        VehicleInfoCard(
            modifier = Modifier.padding(vertical = 26.dp),
            model = "HONDA CIVIC EXL 2019",
            licensePlate = "BRA2E19",
            mileage = "48.213",
            lastMileageUpdate = "22 nov 2026"
        )

        MaintenanceAlertCard(
            modifier = Modifier
                .padding(bottom = 26.dp),
            dueDate = "até 14 dez 2026",
            serviceName = "Troca de óleo e filtro",
            serviceDescription = "Óleo 5W30 síntetico faltam 1887 km",
            startValue = "40.100 km",
            endValue = "50.100 km"
        )

        QuickActionsSection(onClick = {})

        ServiceHistoryItem(
            serviceDate = "Último serviço 22 nov. 2026",
            serviceName = "Alinhamento e balanceamento",
            servicePrice = "R$ 80,00"
        )
    }
}