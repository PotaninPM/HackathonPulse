package com.khorosho.core.uikit.presentation.theme.configs

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal val WowUiLightColors = lightColorScheme(
    background = Color(0xFFE7E7E7),
    surface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFEFEFEF),
    onBackground = Color(0xFF484848),
    onSurface = Color(0xFF272727),
    onSurfaceVariant = Color(0xFF6A6D72),
    primary = Color(0xFF438BFA),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFFA373FF),
    onSecondary = Color(0xFF272727),
    error = Color(0xFFFF5757),
)

internal val WowUiDarkColors = darkColorScheme(
    background = Color(0xFF121212),
    surface = Color(0xFF1C1C1E),
    surfaceVariant = Color(0xFF29292A),
    onBackground = Color(0xFFEFEFF1),
    onSurface = Color(0xFFEFEFF1),
    onSurfaceVariant = Color(0xFF7E858D),
    primary = Color(0xFF438BFA),
    onPrimary = Color(0xFFEFEFF1),
    secondary = Color(0xFFBB94FB),
    onSecondary = Color(0xFFFFFFFF),
    error = Color(0xFFFF5757),
)

/**
 * ⚠️ Стиль является простой визуальной копией Taiga.
 * Компонент не использует код Т-Технологий.
 */
internal val TuiLightColors = lightColorScheme(
    background = Color(0xFFECECEC),
    surface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFE0E0E0),
    onBackground = Color(0xFF1A1A1A),
    onSurface = Color(0xFF1A1A1A),
    onSurfaceVariant = Color(0xFF7A7A7A),
    primary = Color(0xFFFEDD2C),
    onPrimary = Color(0xFF000000),
    secondary = Color(0xFF458CF6),
    onSecondary = Color(0xFFFEFEFE),
    error = Color(0xFFFF5757),
    onSecondaryFixed = Color(0, 64, 47)
)

/**
 * ⚠️ Стиль является простой визуальной копией Taiga.
 * Компонент не использует код Т-Технологий.
 */
internal val TuiDarkColors = darkColorScheme(
    background = Color(0xFF121212),
    surface = Color(0xFF212121),
    surfaceVariant = Color(0xFF2A2A2A),
    onBackground = Color(0xFFFEFEFE),
    onSurface = Color(0xFFFFFFFF),
    onSurfaceVariant = Color(0xFFB0B0B0),
    primary = Color(0xFFFEDD2C),
    onPrimary = Color(0xFF000000),
    secondary = Color(0xFF458CF6),
    onSecondary = Color(0xFFFEFEFE),
    error = Color(0xFFFF5757),
    onSecondaryFixed = Color(0, 64, 47)
)
