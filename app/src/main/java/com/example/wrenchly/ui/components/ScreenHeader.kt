package com.example.wrenchly.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.wrenchly.R

@Composable
fun ScreenHeader(showBackButton: Boolean = true, onGoBackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (showBackButton) {
            Icon(
                modifier = Modifier
                    .clickable(onClick = onGoBackClick)
                    .size(20.dp)
                    .padding(end = 12.dp),
                painter = painterResource(R.drawable.ic_go_back),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )

        }

        Text(
            text = "Garagem",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}