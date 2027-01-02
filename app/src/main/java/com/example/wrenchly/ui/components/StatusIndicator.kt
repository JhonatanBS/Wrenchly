package com.example.wrenchly.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.wrenchly.ui.theme.Success

@Composable
fun StatusIndicator(notice: String) {
    Surface(
        modifier = Modifier.widthIn(min = 142.dp),
        shape = RoundedCornerShape(25.dp),
        color = Success
    ) {
        Text(
            modifier = Modifier
                .padding(
                    horizontal = 14.dp,
                    vertical = 3.dp
                ),
            text = notice,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.surface,
            textAlign = TextAlign.Center,
        )
    }
}