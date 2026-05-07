package com.khorosho.core.uikit.presentation.modifier

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import com.khorosho.core.uikit.presentation.animations.WowUiMotions

/**
 * # WowUi: Modifier.shimmer
 *
 * Расширение Jetpack Compose Modifier, реализующее анимацию шиммера в стиле WowUi на компоненте.
 * Анимация представляет собой плавное мерцание.
 */
fun Modifier.shimmer(): Modifier = composed {
    val infiniteTransition = rememberInfiniteTransition(label = "simple_shimmer")

    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.05f,
        targetValue = 0.1f,
        animationSpec = infiniteRepeatable(
            animation = WowUiMotions.TweenSlowFloat,
            repeatMode = RepeatMode.Reverse,
        ),
    )

    this.background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = alpha))
}
