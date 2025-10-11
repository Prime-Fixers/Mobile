package com.upc.frostlink.features.auth.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.upc.frostlink.R
import com.upc.frostlink.features.auth.ui.components.RegisterForm
import com.upc.frostlink.ui.theme.FrostLinkLightest
import com.upc.frostlink.ui.theme.White

@Composable
fun RegisterScreen(
    onNavigateToLogin: () -> Unit,
    onRegistrationSuccess: () -> Unit,
    viewModel: RegisterViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    LaunchedEffect(uiState.isRegistrationSuccessful) {
        if (uiState.isRegistrationSuccessful) {
            onRegistrationSuccess()
        }
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            
            // FrostLink Logo
            Image(
                painter = painterResource(id = R.drawable.frostlink_logo),
                contentDescription = "FrostLink Logo",
                modifier = Modifier.size(100.dp),
                contentScale = ContentScale.Fit
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Brand Name
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                androidx.compose.material3.Text(
                    text = "Frostlink",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = com.upc.frostlink.ui.theme.FrostLinkPrimary,
                    textAlign = TextAlign.Center
                )
                androidx.compose.material3.Text(
                    text = "Customer",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = com.upc.frostlink.ui.theme.FrostLinkPrimary,
                    textAlign = TextAlign.Center
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Register Form Container
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(FrostLinkLightest)
                    .padding(24.dp)
            ) {
                RegisterForm(
                    fullName = uiState.fullName,
                    onFullNameChange = viewModel::onFullNameChange,
                    username = uiState.username,
                    onUsernameChange = viewModel::onUsernameChange,
                    email = uiState.email,
                    onEmailChange = viewModel::onEmailChange,
                    password = uiState.password,
                    onPasswordChange = viewModel::onPasswordChange,
                    confirmPassword = uiState.confirmPassword,
                    onConfirmPasswordChange = viewModel::onConfirmPasswordChange,
                    userType = uiState.userType,
                    onUserTypeChange = viewModel::onUserTypeChange,
                    onRegisterClick = viewModel::register,
                    onBackToLoginClick = onNavigateToLogin,
                    isLoading = uiState.isLoading,
                    errorMessage = uiState.errorMessage
                )
            }
            
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}
