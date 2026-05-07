package com.teils.feature.debug.menu.presentation.screens.debugmenu

import androidx.compose.runtime.Composable

@Composable
fun DebugMenuScreen(
    navigateToLogcatScreen: () -> Unit,
    navigateBack: () -> Unit,
) {
    DebugMenuScreenView(navigateToLogcatScreen, navigateBack)
}