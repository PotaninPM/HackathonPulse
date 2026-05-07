package com.khorosho.feature.auth.presentation.screens.signup

import androidx.compose.runtime.Composable

@Composable
fun SignUpScreen(
    onSignUpSuccess: () -> Unit,
    navigateToLoginScreen: () -> Unit = {},
) {
    SignUpView(
        onSignUpSuccess = onSignUpSuccess,
        navigateToLoginScreen = navigateToLoginScreen,
    )
}
