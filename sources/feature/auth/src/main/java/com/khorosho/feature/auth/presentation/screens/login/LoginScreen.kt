package com.khorosho.feature.auth.presentation.screens.login

import androidx.compose.runtime.Composable

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
) {
    LoginScreenView(
        onLoginSuccess = onLoginSuccess,
    )
}
