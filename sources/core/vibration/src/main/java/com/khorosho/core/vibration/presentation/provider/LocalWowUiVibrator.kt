package com.khorosho.core.vibration.presentation.provider

import androidx.compose.runtime.staticCompositionLocalOf
import com.khorosho.core.vibration.presentation.WowUiVibrator

/**
 * # LocalWowUiVibrator
 *
 * Позволяет работать с вибрацией из Composable-функций.
 * Прокси для [com.khorosho.core.vibration.presentation.WowUiVibrator].
 *
 * > ⚠️ Место использования должно быть обернуто в [WowUiVibratorProvider] (см. MainActivity).
 */
val LocalWowUiVibrator = staticCompositionLocalOf<WowUiVibrator> {
    error("No WowUiVibrator provided")
}