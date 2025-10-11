package com.upc.frostlink.features.machines.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.upc.frostlink.features.machines.domain.model.EquipmentRequest
import com.upc.frostlink.shared.ui.components.CustomTextField
import com.upc.frostlink.shared.ui.components.PrimaryButton
import com.upc.frostlink.shared.ui.navigation.FrostLinkBottomNavigation
import com.upc.frostlink.ui.theme.FrostLinkLightest
import com.upc.frostlink.ui.theme.FrostLinkPrimary
import com.upc.frostlink.ui.theme.Gray700

@Composable
fun AddEquipmentScreen(
    currentRoute: String = "machines",
    onNavigate: (String) -> Unit,
    onNavigateBack: () -> Unit,
    viewModel: AddEquipmentViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    Scaffold(
        bottomBar = {
            FrostLinkBottomNavigation(
                currentRoute = currentRoute,
                onNavigate = onNavigate
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(FrostLinkLightest)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(innerPadding)
                    .padding(horizontal = 24.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Add Equipments",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = FrostLinkPrimary
                    )
                    
                    IconButton(
                        onClick = { /* Handle notifications */ }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = FrostLinkPrimary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Form Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Name Field
                        Column {
                            Text(
                                text = "Name:",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Gray700,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            CustomTextField(
                                value = uiState.equipmentRequest.name,
                                onValueChange = viewModel::onNameChange,
                                placeholder = "Enter equipment name"
                            )
                        }
                        
                        // Type Field
                        Column {
                            Text(
                                text = "Type:",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Gray700,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            CustomTextField(
                                value = uiState.equipmentRequest.type,
                                onValueChange = viewModel::onTypeChange,
                                placeholder = "Enter equipment type"
                            )
                        }
                        
                        // Model Field
                        Column {
                            Text(
                                text = "Model:",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Gray700,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            CustomTextField(
                                value = uiState.equipmentRequest.model,
                                onValueChange = viewModel::onModelChange,
                                placeholder = "Enter model"
                            )
                        }
                        
                        // Manufacturer Field
                        Column {
                            Text(
                                text = "Manufacturer:",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Gray700,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            CustomTextField(
                                value = uiState.equipmentRequest.manufacturer,
                                onValueChange = viewModel::onManufacturerChange,
                                placeholder = "Enter manufacturer"
                            )
                        }
                        
                        // Serial Number Field
                        Column {
                            Text(
                                text = "Serial number:",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Gray700,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            CustomTextField(
                                value = uiState.equipmentRequest.serialNumber,
                                onValueChange = viewModel::onSerialNumberChange,
                                placeholder = "Enter serial number"
                            )
                        }
                        
                        // Code Field
                        Column {
                            Text(
                                text = "Code:",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Gray700,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            CustomTextField(
                                value = uiState.equipmentRequest.code,
                                onValueChange = viewModel::onCodeChange,
                                placeholder = "Enter code"
                            )
                        }
                        
                        // Installation Date Field
                        Column {
                            Text(
                                text = "Installation Date:",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Gray700,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            CustomTextField(
                                value = uiState.equipmentRequest.installationDate,
                                onValueChange = viewModel::onInstallationDateChange,
                                placeholder = "YYYY-MM-DD"
                            )
                        }
                        
                        // Energy Consumption Field
                        Column {
                            Text(
                                text = "Energy Consumption:",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Gray700,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            CustomTextField(
                                value = if (uiState.equipmentRequest.energyConsumption == 0.0) "" else uiState.equipmentRequest.energyConsumption.toString(),
                                onValueChange = viewModel::onEnergyConsumptionChange,
                                placeholder = "Enter energy consumption (kW)",
                                keyboardType = KeyboardType.Decimal
                            )
                        }
                        
                        // Location Field
                        Column {
                            Text(
                                text = "Location:",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Gray700,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            CustomTextField(
                                value = uiState.equipmentRequest.location,
                                onValueChange = viewModel::onLocationChange,
                                placeholder = "Enter location"
                            )
                        }
                        
                        // Address Field
                        Column {
                            Text(
                                text = "Address:",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Gray700,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            CustomTextField(
                                value = uiState.equipmentRequest.address,
                                onValueChange = viewModel::onAddressChange,
                                placeholder = "Enter address"
                            )
                        }
                        
                        // Temperature Field
                        Column {
                            Text(
                                text = "Temperature:",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Gray700,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            CustomTextField(
                                value = if (uiState.equipmentRequest.temperature == 0.0) "" else uiState.equipmentRequest.temperature.toString(),
                                onValueChange = viewModel::onTemperatureChange,
                                placeholder = "Enter temperature (°C)",
                                keyboardType = KeyboardType.Decimal
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        // Submit Button
                        PrimaryButton(
                            text = if (uiState.isLoading) "Adding..." else "Add Equipment",
                            onClick = viewModel::addEquipment,
                            enabled = !uiState.isLoading
                        )
                        
                        // Error Message
                        uiState.errorMessage?.let { errorMessage ->
                            Text(
                                text = errorMessage,
                                color = Color.Red,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                        
                        // Success Message
                        if (uiState.isSuccess) {
                            Text(
                                text = "Equipment added successfully!",
                                color = Color.Green,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}
