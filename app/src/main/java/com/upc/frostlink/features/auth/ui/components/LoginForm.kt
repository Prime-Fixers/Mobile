package com.upc.frostlink.features.auth.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.upc.frostlink.shared.ui.components.CustomTextField
import com.upc.frostlink.shared.ui.components.PrimaryButton
import com.upc.frostlink.ui.theme.FrostLinkPrimary
import com.upc.frostlink.ui.theme.Gray500
import com.upc.frostlink.ui.theme.Gray700

@Composable
fun LoginForm(
    username: String,
    onUsernameChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    rememberMe: Boolean,
    onRememberMeChange: (Boolean) -> Unit,
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit,
    onForgotPasswordClick: () -> Unit,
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
            text = "Login",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = FrostLinkPrimary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Username Field
        CustomTextField(
            value = username,
            onValueChange = onUsernameChange,
            placeholder = "User",
            keyboardType = KeyboardType.Text
        )
        
        // Password Field
        CustomTextField(
            value = password,
            onValueChange = onPasswordChange,
            placeholder = "Password",
            isPassword = true
        )
        
        // Remember Me and Forgot Password Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = rememberMe,
                    onCheckedChange = onRememberMeChange,
                    colors = CheckboxDefaults.colors(
                        checkedColor = FrostLinkPrimary,
                        uncheckedColor = Gray500
                    )
                )
                Text(
                    text = "Remember me",
                    fontSize = 14.sp,
                    color = Gray700
                )
            }
            
            TextButton(
                onClick = onForgotPasswordClick
            ) {
                Text(
                    text = "Forgot your password?",
                    fontSize = 14.sp,
                    color = FrostLinkPrimary,
                    fontWeight = FontWeight.Medium
                )
            }
        }
        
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
        
        // Login Button
        PrimaryButton(
            text = "Login",
            onClick = onLoginClick,
            enabled = !isLoading
        )
        
        // Register Button
        PrimaryButton(
            text = "Register",
            onClick = onRegisterClick,
            enabled = !isLoading
        )
    }
}

