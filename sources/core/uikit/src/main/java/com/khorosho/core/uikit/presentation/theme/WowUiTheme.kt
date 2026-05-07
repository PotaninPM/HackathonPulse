package com.khorosho.core.uikit.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.khorosho.core.uikit.WowUiConfig.TAIGA_VISUAL
import com.khorosho.core.uikit.presentation.theme.configs.TuiDarkColors
import com.khorosho.core.uikit.presentation.theme.configs.TuiLightColors
import com.khorosho.core.uikit.presentation.theme.configs.TuiTypography
import com.khorosho.core.uikit.presentation.theme.configs.WowUiDarkColors
import com.khorosho.core.uikit.presentation.theme.configs.WowUiLightColors
import com.khorosho.core.uikit.presentation.theme.configs.WowUiTypography

@Composable
fun WowUiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (TAIGA_VISUAL) {
        if (darkTheme) TuiDarkColors else TuiLightColors
    } else {
        if (darkTheme) WowUiDarkColors else WowUiLightColors
    }

    MaterialTheme(
        typography = if (TAIGA_VISUAL) TuiTypography else WowUiTypography,
        colorScheme = colorScheme,
        content = content,
    )
}