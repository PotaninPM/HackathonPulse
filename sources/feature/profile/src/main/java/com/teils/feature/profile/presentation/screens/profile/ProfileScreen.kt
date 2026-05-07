package com.teils.feature.profile.presentation.screens.profile

import androidx.compose.runtime.Composable

@Composable
fun ProfileScreen(
    navigateToDebugMenu: () -> Unit,
    navigateToXpGameScreen: () -> Unit,
    navigateToAuthorDetails: (authorId: String) -> Unit,
    navigateBack: () -> Unit,
    logOut: () -> Unit,
) {
    ProfileScreenView(
        navigateToDebugMenu,
        navigateToXpGameScreen,
        navigateToAuthorDetails,
        navigateBack,
        logOut,
    )
}