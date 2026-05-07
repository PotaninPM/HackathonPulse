package com.khorosho.core.vibration.presentation.provider

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.khorosho.core.vibration.presentation.WowUiVibrator

/**
 * # WowUiVibratorProvider
 *
 * Предоставляет доступ к [WowUiVibrator] всем дочерним Composable-элементам через LocalWowUiVibrator.
 */
@Composable
fun WowUiVibratorProvider(vibrator: WowUiVibrator, content: @Composable () -> Unit) {
    CompositionLocalProvider(
        value = LocalWowUiVibrator provides vibrator,
        content = content,
    )
}