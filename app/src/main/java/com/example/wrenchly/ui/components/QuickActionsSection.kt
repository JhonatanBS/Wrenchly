package com.example.wrenchly.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.wrenchly.R

@Composable
fun QuickActionsSection(onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(bottom = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,

        ) {
        QuickActionButton(
            icon = R.drawable.ic_gasoline,
            description = "Abastecer",
            onClick = onClick
        )

        QuickActionButton(
            icon = R.drawable.ic_location,
            description = "Oficinas",
            onClick = onClick
        )

        QuickActionButton(
            icon = R.drawable.ic_checklist,
            description = "Checklist",
            onClick = onClick
        )

        QuickActionButton(
            icon = R.drawable.ic_document,
            description = "Registros",
            onClick = onClick
        )
    }
}