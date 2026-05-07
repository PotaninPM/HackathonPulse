package com.khorosho.core.uikit.presentation.animations

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.ui.unit.IntOffset

/**
 * WowUiMotions
 *
 * Библиотека стандартных кривых анимаций.
 */
object WowUiMotions {

    /** Быстрый старт и затем плавное торможение */
    val TweenFast = tween<IntOffset>(
        durationMillis = 200,
        easing = CubicBezierEasing(0.4f, 0f, 0f, 1f),
    )

    /** Быстрый старт и сразу замедление */
    val TweenNormal = tween<IntOffset>(
        durationMillis = 400,
        easing = CubicBezierEasing(0.5f, 0f, 0.2f, 1f)
    )

    /** Сбалансированная кривая с мягким стартом и завершением */
    val TweenSlow = tween<IntOffset>(
        durationMillis = 600,
        easing = CubicBezierEasing(0.6f, 0f, 0.1f, 1f),
    )
    val TweenSlowFloat = tween<Float>(
        durationMillis = 600,
        easing = CubicBezierEasing(0.6f, 0f, 0.1f, 1f),
    )

    /** Мягкая пружина с небольшим ходом */
    val SoftSpring = spring<IntOffset>(
        dampingRatio = 0.52f,
        stiffness = Spring.StiffnessMediumLow
    )
}