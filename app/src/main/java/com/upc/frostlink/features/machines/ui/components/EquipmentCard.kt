package com.upc.frostlink.features.machines.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.upc.frostlink.features.machines.domain.model.Equipment
import com.upc.frostlink.features.machines.domain.model.EquipmentStatus
import com.upc.frostlink.ui.theme.FrostLinkPrimary
import com.upc.frostlink.ui.theme.Gray700

@Composable
fun EquipmentCard(
    equipment: Equipment,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Equipment Name
            Text(
                text = equipment.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )
            
            // Temperature Display
            Text(
                text = "${equipment.temperature}° C",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            
            // Status
            Text(
                text = "(${equipment.status.name.lowercase()})",
                fontSize = 14.sp,
                color = getStatusColor(equipment.status),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            
            // Location
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Location",
                    tint = Gray700,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = equipment.location,
                    fontSize = 14.sp,
                    color = Gray700
                )
            }
        }
    }
}

@Composable
private fun getStatusColor(status: EquipmentStatus): Color {
    return when (status) {
        EquipmentStatus.NORMAL -> Color.Green
        EquipmentStatus.WARNING -> Color(0xFFFF9800) // Orange
        EquipmentStatus.CRITICAL -> Color.Red
        EquipmentStatus.OFFLINE -> Color.Gray
    }
}
