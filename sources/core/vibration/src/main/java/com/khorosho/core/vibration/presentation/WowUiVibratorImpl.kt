package com.khorosho.core.vibration.presentation

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

internal class WowUiVibratorImpl @Inject constructor(
    @ApplicationContext context: Context
) : WowUiVibrator {

    private val vibrator = context.getSystemService(Vibrator::class.java)

    override fun vibrate(mode: WowUiVibratorMode) {
        mode.vibrationEffect?.let { vibrator?.vibrate(it) }
    }

    private val WowUiVibratorMode.vibrationEffect
        get() = when (this) {
            WowUiVibratorMode.LIGHT_CLICK -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                VibrationEffect.createPredefined(
                    VibrationEffect.EFFECT_TICK
                )
            } else null

            WowUiVibratorMode.MEDIUM_CLICK -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                VibrationEffect.createPredefined(
                    VibrationEffect.EFFECT_CLICK
                )
            } else null

            WowUiVibratorMode.HEAVY_CLICK -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                VibrationEffect.createPredefined(
                    VibrationEffect.EFFECT_HEAVY_CLICK
                )
            } else null

            WowUiVibratorMode.DOUBLE_CLICK -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                VibrationEffect.createPredefined(
                    VibrationEffect.EFFECT_DOUBLE_CLICK
                )
            } else null

            WowUiVibratorMode.SHORT_VIBRATION -> VibrationEffect.createOneShot(
                300,
                VibrationEffect.DEFAULT_AMPLITUDE
            )

            WowUiVibratorMode.MEDIUM_VIBRATION -> VibrationEffect.createOneShot(
                600,
                VibrationEffect.DEFAULT_AMPLITUDE
            )

            WowUiVibratorMode.LONG_VIBRATION -> VibrationEffect.createOneShot(
                1000,
                VibrationEffect.DEFAULT_AMPLITUDE
            )
        }
}