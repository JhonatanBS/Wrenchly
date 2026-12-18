package com.example.wrenchly.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.wrenchly.ui.components.MaintenanceAlertCard
import com.example.wrenchly.ui.components.QuickActionsSection
import com.example.wrenchly.ui.components.ScreenContainer
import com.example.wrenchly.ui.components.ServiceHistoryItem
import com.example.wrenchly.ui.components.UserProfile
import com.example.wrenchly.ui.components.VehicleDropdown
import com.example.wrenchly.ui.components.VehicleInfoCard
import com.example.wrenchly.ui.components.WrenchlyBottomBar
import com.example.wrenchly.ui.navigation.NavigationItem
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState

@Composable
fun HomeScreen(viewModel: HomeViewModel) {

    val selectedItem by viewModel.selectedNavigationItem.observeAsState(NavigationItem.HOME)

    Scaffold(
        bottomBar = {
            WrenchlyBottomBar(
                navigationItem = selectedItem,
                currentNavigation = viewModel::onNavigationItemSelected
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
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
    }
}