package com.example.wrenchly.ui.navigation

object NavigationItem {
    const val HOME = "home"
    const val HISTORY = "history"
    const val ADD = "add"
    const val NOTIFICATION = "notification"
    const val COSTS = "costs"
    const val GARAGE = "garage"

    val bottomBarItems = setOf(
        HOME,
        HISTORY,
        ADD,
        GARAGE,
        COSTS
    )
}