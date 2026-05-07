package com.khorosho.core.vibration.presentation

import android.os.Vibrator

/**
 * # WowUiVibrator
 *
 * Скрывает в себе работу с системным [Vibrator].
 * Через класс можно вызвать один из типов вибрации [WowUiVibratorMode].
 */
interface WowUiVibrator {
    fun vibrate(mode: WowUiVibratorMode)
}