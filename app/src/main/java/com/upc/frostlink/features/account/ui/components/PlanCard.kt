package com.upc.frostlink.features.account.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.upc.frostlink.features.account.domain.model.SubscriptionPlan
import com.upc.frostlink.shared.ui.components.PrimaryButton
import com.upc.frostlink.ui.theme.FrostLinkLightest
import com.upc.frostlink.ui.theme.FrostLinkPrimary
import com.upc.frostlink.ui.theme.Gray700

@Composable
fun PlanCard(
    plan: SubscriptionPlan,
    onUpdateClick: (String) -> Unit,
    isUpdating: Boolean = false,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = FrostLinkLightest
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Plan Title
            Text(
                text = plan.name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = FrostLinkPrimary
            )
            
            // Plan Description
            Text(
                text = "(${plan.description})",
                fontSize = 14.sp,
                color = Gray700
            )
            
            // Price
            Text(
                text = "${plan.currency} ${String.format("%.2f", plan.price)} / month",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = FrostLinkPrimary
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Update Button
            PrimaryButton(
                text = if (isUpdating) "Updating..." else "Update",
                onClick = { onUpdateClick(plan.id) },
                enabled = !isUpdating
            )
        }
    }
}
