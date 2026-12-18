package com.example.wrenchly.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.wrenchly.ui.components.WrenchlyBottomBar
import com.example.wrenchly.ui.screens.add.AddScreen
import com.example.wrenchly.ui.screens.costs.CostsScreen
import com.example.wrenchly.ui.screens.history.HistoryScreen
import com.example.wrenchly.ui.screens.home.HomeScreen
import com.example.wrenchly.ui.screens.notification.NotificationScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            WrenchlyBottomBar(
                navigationItem = currentRoute ?: NavigationItem.HOME,
                currentNavigation = { route ->
                    navController.navigate(route) {
                        launchSingleTop =
                            true // Prevents duplicate destinations at the top of the back stack.
                        restoreState = true // Restores the destination's previous state.
                    }
                }
            )
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = NavigationItem.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = NavigationItem.HOME) {
                HomeScreen(viewModel = viewModel())
            }

            composable(route = NavigationItem.HISTORY) {
                HistoryScreen()
            }

            composable(route = NavigationItem.ADD) {
                AddScreen()
            }

            composable(route = NavigationItem.NOTIFICATION) {
                NotificationScreen()
            }

            composable(route = NavigationItem.COSTS) {
                CostsScreen()
            }
        }
    }
}