package com.khorosho.core.uikit.presentation.progress

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

private const val MIN_PROGRESS = 0f
private const val MAX_PROGRESS = 1f

/**
 * # WowUiLinearProgressBar
 *
 * Линейный прогресс-бар в стиле WowUi без визуального разрыва между заполненной и пустой частью.
 *
 * @param progress значение прогресса в диапазоне `0f..1f`
 * @param modifier модификатор Compose
 * @param filledColor цвет заполненной части
 * @param trackColor цвет незаполненной части
 * @param height высота трека
 */
@Composable
fun WowUiLinearProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    filledColor: Color = MaterialTheme.colorScheme.primary,
    trackColor: Color = MaterialTheme.colorScheme.surfaceVariant,
    height: Dp = 4.dp,
) {
    val normalizedProgress = progress.coerceIn(MIN_PROGRESS, MAX_PROGRESS)

    Box(
        modifier = modifier
            .height(height)
            .clip(CircleShape)
            .background(trackColor),
    ) {
        Box(
            Modifier
                .fillMaxWidth(normalizedProgress)
                .fillMaxHeight()
                .background(filledColor),
        )
    }
}
