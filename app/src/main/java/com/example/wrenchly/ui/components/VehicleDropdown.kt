package com.example.wrenchly.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.wrenchly.R

@Composable
fun VehicleDropdown() {

    var expanded by rememberSaveable { mutableStateOf(false) }
    var selectedVehicle by rememberSaveable {
        mutableStateOf("Selecione")
    }

    Column(
        modifier = Modifier.width(145.dp)
    ) {
        Button(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(
                horizontal = 10.dp,
                vertical = 8.dp
            ),
            shape = RoundedCornerShape(9.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.background
            ),
            border = BorderStroke(
                1.dp,
                MaterialTheme.colorScheme.primary,
            ),
            onClick = { expanded = true }
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Icon(
                    modifier = Modifier.size(18.dp),
                    painter = painterResource(R.drawable.ic_car_selected),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )

                Text(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 6.dp),
                    text = selectedVehicle,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    maxLines = 1,
                    textAlign = TextAlign.Center,
                    overflow = TextOverflow.Ellipsis
                )

                Icon(
                    modifier = Modifier.size(14.dp),
                    painter = painterResource(R.drawable.ic_arrow_bottom),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }

        }

        DropdownMenu(
            modifier = Modifier.width(145.dp),
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            },
        ) {
            DropdownMenuItem(
                text = { Text("Nissan March") },
                onClick = {
                    selectedVehicle = "Nissan March"
                    expanded = false
                }
            )

            DropdownMenuItem(
                text = { Text("Honda Civic") },
                onClick = {
                    selectedVehicle = "Honda Civic"
                    expanded = false
                }
            )

            DropdownMenuItem(
                text = { Text("Fiat Argo") },
                onClick = {
                    selectedVehicle = "Fiat Argo"
                    expanded = false
                }
            )
        }
    }
}