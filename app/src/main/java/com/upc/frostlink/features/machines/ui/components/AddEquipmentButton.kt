package com.upc.frostlink.features.machines.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.upc.frostlink.R
import com.upc.frostlink.ui.theme.FrostLinkPrimary
import com.upc.frostlink.ui.theme.White

@Composable
fun AddEquipmentButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_add),
            contentDescription = "Add Equipment",
            tint = White,
            modifier = Modifier
                .size(24.dp)
                .background(
                    color = FrostLinkPrimary,
                    shape = CircleShape
                )
                .padding(12.dp)
        )
    }
}
