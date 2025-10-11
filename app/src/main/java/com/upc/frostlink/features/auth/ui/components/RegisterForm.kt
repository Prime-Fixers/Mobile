package com.upc.frostlink.features.auth.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.upc.frostlink.shared.ui.components.CustomTextField
import com.upc.frostlink.shared.ui.components.PrimaryButton
import com.upc.frostlink.ui.theme.FrostLinkPrimary

@Composable
fun RegisterForm(
    fullName: String,
    onFullNameChange: (String) -> Unit,
    username: String,
    onUsernameChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    confirmPassword: String,
    onConfirmPasswordChange: (String) -> Unit,
    onRegisterClick: () -> Unit,
    onBackToLoginClick: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    errorMessage: String? = null
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Title
        Text(
            text = "Register",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = FrostLinkPrimary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Full Name Field
        CustomTextField(
            value = fullName,
            onValueChange = onFullNameChange,
            placeholder = "Full Name",
            keyboardType = KeyboardType.Text
        )
        
        // Username Field
        CustomTextField(
            value = username,
            onValueChange = onUsernameChange,
            placeholder = "User",
            keyboardType = KeyboardType.Text
        )
        
        // Email Field
        CustomTextField(
            value = email,
            onValueChange = onEmailChange,
            placeholder = "Email",
            keyboardType = KeyboardType.Email
        )
        
        // Password Field
        CustomTextField(
            value = password,
            onValueChange = onPasswordChange,
            placeholder = "Password",
            isPassword = true
        )
        
        // Confirm Password Field
        CustomTextField(
            value = confirmPassword,
            onValueChange = onConfirmPasswordChange,
            placeholder = "Confirm Password",
            isPassword = true
        )
        
        // Error Message
        if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = Color.Red,
                fontSize = 14.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Create Account Button
        PrimaryButton(
            text = "Create account",
            onClick = onRegisterClick,
            enabled = !isLoading
        )
        
        // Back to Login Button
        PrimaryButton(
            text = "Back to Login",
            onClick = onBackToLoginClick,
            enabled = !isLoading
        )
    }
}
