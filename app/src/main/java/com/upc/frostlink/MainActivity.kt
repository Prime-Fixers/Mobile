package com.upc.frostlink

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.upc.frostlink.features.auth.ui.LoginScreen
import com.upc.frostlink.features.auth.ui.RegisterScreen
import com.upc.frostlink.features.home.ui.HomeScreen
import com.upc.frostlink.features.machines.ui.MachinesScreen
import com.upc.frostlink.features.machines.ui.ManageEquipmentsScreen
import com.upc.frostlink.features.machines.ui.AddEquipmentScreen
import com.upc.frostlink.features.rent.ui.RentScreen
import com.upc.frostlink.features.contact.ui.ContactScreen
import com.upc.frostlink.features.account.ui.AccountScreen
import com.upc.frostlink.ui.theme.FrostLinkTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FrostLinkTheme {
                FrostLinkApp()
            }
        }
    }
}

@Composable
fun FrostLinkApp() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate("register")
                },
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onForgotPassword = {
                    // TODO: Handle forgot password
                }
            )
        }
        
        composable("register") {
            RegisterScreen(
                onNavigateToLogin = {
                    navController.popBackStack()
                },
                onRegistrationSuccess = {
                    navController.navigate("home") {
                        popUpTo("register") { inclusive = true }
                    }
                }
            )
        }
        
        composable("home") {
            HomeScreen(
                currentRoute = "home",
                onNavigate = { route ->
                    navController.navigate(route)
                }
            )
        }
        
        composable("machines") {
            MachinesScreen(
                currentRoute = "machines",
                onNavigate = { route ->
                    navController.navigate(route)
                },
                onNavigateToManage = {
                    navController.navigate("manage_equipments")
                },
                onNavigateToAdd = {
                    navController.navigate("add_equipment")
                }
            )
        }
        
        composable("manage_equipments") {
            ManageEquipmentsScreen(
                currentRoute = "machines",
                onNavigate = { route ->
                    navController.navigate(route)
                },
                onNavigateToAdd = {
                    navController.navigate("add_equipment")
                }
            )
        }
        
        composable("add_equipment") {
            AddEquipmentScreen(
                currentRoute = "machines",
                onNavigate = { route ->
                    navController.navigate(route)
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable("rent") {
            RentScreen(
                currentRoute = "rent",
                onNavigate = { route ->
                    navController.navigate(route)
                }
            )
        }
        
        composable("contact") {
            ContactScreen(
                currentRoute = "contact",
                onNavigate = { route ->
                    navController.navigate(route)
                }
            )
        }
        
        composable("account") {
            AccountScreen(
                currentRoute = "account",
                onNavigate = { route ->
                    navController.navigate(route)
                }
            )
        }
    }
}