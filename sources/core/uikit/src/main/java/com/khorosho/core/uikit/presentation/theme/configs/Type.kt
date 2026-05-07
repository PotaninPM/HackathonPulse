@file:OptIn(ExperimentalTextApi::class)

package com.khorosho.core.uikit.presentation.theme.configs

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.khorosho.core.uikit.R

private val WowUiFontFamily = FontFamily(
    Font(
        resId = R.font.noto_sans,
        weight = FontWeight.Normal,
        variationSettings = FontVariation.Settings(
            weight = FontWeight.Normal,
            style = FontStyle.Normal,
        ),
    ),
    Font(
        resId = R.font.noto_sans,
        weight = FontWeight.SemiBold,
        variationSettings = FontVariation.Settings(
            weight = FontWeight.SemiBold,
            style = FontStyle.Normal,
        ),
    ),
)

private val TinkoffSansBoldFontFamily = FontFamily(Font(R.font.tinkoff_sans_bold))

private val NeueHaasUnicaFontFamily = FontFamily(Font(R.font.neue_haas_unica_w1g))

internal val WowUiTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = WowUiFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 40.sp
    ),
    displayMedium = TextStyle(
        fontFamily = WowUiFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 36.sp
    ),
    displaySmall = TextStyle(
        fontFamily = WowUiFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp
    ),
    titleLarge = TextStyle(
        fontFamily = WowUiFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp
    ),
    titleMedium = TextStyle(
        fontFamily = WowUiFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp
    ),
    titleSmall = TextStyle(
        fontFamily = WowUiFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = WowUiFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 24.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = WowUiFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp
    ),
    bodySmall = TextStyle(
        fontFamily = WowUiFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    ),
)

/**
 * ⚠️ Стиль является простой визуальной копией Taiga.
 * Компонент не использует код Т-Технологий.
 */
internal val TuiTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = TinkoffSansBoldFontFamily,
        fontSize = 38.sp
    ),
    displayMedium = TextStyle(
        fontFamily = TinkoffSansBoldFontFamily,
        fontSize = 34.sp
    ),
    displaySmall = TextStyle(
        fontFamily = TinkoffSansBoldFontFamily,
        fontSize = 26.sp
    ),
    titleLarge = TextStyle(
        fontFamily = NeueHaasUnicaFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp
    ),
    titleMedium = TextStyle(
        fontFamily = NeueHaasUnicaFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp
    ),
    titleSmall = TextStyle(
        fontFamily = NeueHaasUnicaFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = NeueHaasUnicaFontFamily,
        fontSize = 22.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = NeueHaasUnicaFontFamily,
        fontSize = 18.sp
    ),
    bodySmall = TextStyle(
        fontFamily = NeueHaasUnicaFontFamily,
        fontSize = 14.sp
    ),
)
