package com.khorosho.feature.home.presentation.screens.home

import androidx.compose.runtime.Composable

@Composable
fun HomeScreen(
    navigateToProfileScreen: () -> Unit,
    navigateToXpGameScreen: () -> Unit,
    navigateToAuthorDetails: (authorId: String) -> Unit,
) {
    HomeScreenView(
        navigateToProfileScreen,
        navigateToXpGameScreen,
        navigateToAuthorDetails,
    )
}
