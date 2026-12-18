package com.example.wrenchly.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.wrenchly.R
import com.example.wrenchly.ui.navigation.NavigationItem

@Composable
fun WrenchlyBottomBar(navigationItem: String, currentNavigation: (String) -> Unit) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.onPrimary
    ) {
        NavigationBarItem(
            selected = navigationItem == NavigationItem.HOME,
            onClick = { currentNavigation(NavigationItem.HOME) },
            icon = {
                Icon(
                    modifier = Modifier.size(20.dp),
                    painter = painterResource(R.drawable.ic_home),
                    contentDescription = "Home"
                )
            },
            label = {
                Text("Home")
            },
            colors = navigationItemColors()
        )

        NavigationBarItem(
            selected = navigationItem == NavigationItem.HISTORY,
            onClick = { currentNavigation(NavigationItem.HISTORY) },
            icon = {
                Icon(
                    modifier = Modifier.size(20.dp),
                    painter = painterResource(R.drawable.ic_history),
                    contentDescription = "Histórico"
                )
            },
            label = {
                Text("Histórico")
            },
            colors = navigationItemColors()
        )

        NavigationBarItem(
            selected = navigationItem == NavigationItem.ADD,
            onClick = { currentNavigation(NavigationItem.ADD) },
            icon = {
                Icon(
                    modifier = Modifier.size(20.dp),
                    painter = painterResource(R.drawable.ic_add),
                    contentDescription = "Adicionar"
                )
            },
            label = {
                Text("Adicionar")
            },
            colors = navigationItemColors()
        )

        NavigationBarItem(
            selected = navigationItem == NavigationItem.NOTIFICATION,
            onClick = { currentNavigation(NavigationItem.NOTIFICATION) },
            icon = {
                Icon(
                    modifier = Modifier.size(20.dp),
                    painter = painterResource(R.drawable.ic_notification),
                    contentDescription = "Lembretes"
                )
            },
            label = {
                Text("Lembretes")
            },
            colors = navigationItemColors()
        )

        NavigationBarItem(
            selected = navigationItem == NavigationItem.COSTS,
            onClick = { currentNavigation(NavigationItem.COSTS) },
            icon = {
                Icon(
                    modifier = Modifier.size(20.dp),
                    painter = painterResource(R.drawable.ic_costs),
                    contentDescription = "Gastos"
                )
            },
            label = {
                Text("Gastos")
            },
            colors = navigationItemColors(),
        )
    }
}

@Composable
private fun navigationItemColors() =
    NavigationBarItemDefaults.colors(
        selectedIconColor = MaterialTheme.colorScheme.primary,
        selectedTextColor = MaterialTheme.colorScheme.primary,
        unselectedIconColor = MaterialTheme.colorScheme.secondary,
        unselectedTextColor = MaterialTheme.colorScheme.secondary,
        indicatorColor = MaterialTheme.colorScheme.onPrimary
    )