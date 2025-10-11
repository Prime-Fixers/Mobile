package com.upc.frostlink.features.auth.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.upc.frostlink.features.auth.domain.model.UserType
import com.upc.frostlink.shared.ui.components.CustomTextField
import com.upc.frostlink.shared.ui.components.PrimaryButton
import com.upc.frostlink.ui.theme.FrostLinkPrimary
import com.upc.frostlink.ui.theme.Gray700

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
    userType: UserType,
    onUserTypeChange: (UserType) -> Unit,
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
        
        // User Type Selection
        Text(
            text = "Account Type",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Gray700,
            modifier = Modifier.padding(top = 8.dp)
        )
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .selectableGroup(),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Row(
                modifier = Modifier
                    .selectable(
                        selected = (userType == UserType.CLIENT),
                        onClick = { onUserTypeChange(UserType.CLIENT) },
                        role = Role.RadioButton
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (userType == UserType.CLIENT),
                    onClick = { onUserTypeChange(UserType.CLIENT) },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = FrostLinkPrimary
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Client",
                    fontSize = 16.sp,
                    color = Gray700
                )
            }
            
            Row(
                modifier = Modifier
                    .selectable(
                        selected = (userType == UserType.COMPANY),
                        onClick = { onUserTypeChange(UserType.COMPANY) },
                        role = Role.RadioButton
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (userType == UserType.COMPANY),
                    onClick = { onUserTypeChange(UserType.COMPANY) },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = FrostLinkPrimary
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Company",
                    fontSize = 16.sp,
                    color = Gray700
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
