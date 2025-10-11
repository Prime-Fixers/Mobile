package com.upc.frostlink.shared.ui.navigation

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.upc.frostlink.R
import com.upc.frostlink.ui.theme.FrostLinkPrimary
import com.upc.frostlink.ui.theme.Gray500
import com.upc.frostlink.ui.theme.Gray700

@Composable
fun FrostLinkBottomNavigation(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier,
        containerColor = Color.White
    ) {
        val navigationItems = listOf(
            NavigationItem(
                route = "home",
                label = "Home",
                icon = R.drawable.ic_home,
                selectedIcon = R.drawable.ic_home
            ),
            NavigationItem(
                route = "machines",
                label = "Machines",
                icon = R.drawable.ic_machines,
                selectedIcon = R.drawable.ic_machines
            ),
            NavigationItem(
                route = "rent",
                label = "Rent",
                icon = R.drawable.ic_rent,
                selectedIcon = R.drawable.ic_rent
            ),
            NavigationItem(
                route = "contact",
                label = "Contact",
                icon = R.drawable.ic_contact,
                selectedIcon = R.drawable.ic_contact
            ),
            NavigationItem(
                route = "account",
                label = "Account",
                icon = R.drawable.ic_account,
                selectedIcon = R.drawable.ic_account
            )
        )
        
        navigationItems.forEach { item ->
            NavigationBarItem(
                icon = {
                    Icon(
                        painter = painterResource(
                            id = if (currentRoute == item.route) item.selectedIcon else item.icon
                        ),
                        contentDescription = item.label,
                        modifier = Modifier.size(24.dp)
                    )
                },
                label = {
                    Text(
                        text = item.label,
                        fontSize = 12.sp
                    )
                },
                selected = currentRoute == item.route,
                onClick = { onNavigate(item.route) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = FrostLinkPrimary,
                    selectedTextColor = FrostLinkPrimary,
                    indicatorColor = FrostLinkPrimary.copy(alpha = 0.1f),
                    unselectedIconColor = Gray500,
                    unselectedTextColor = Gray500
                )
            )
        }
    }
}

data class NavigationItem(
    val route: String,
    val label: String,
    val icon: Int,
    val selectedIcon: Int
)
