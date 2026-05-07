package com.khorosho.core.uikit.presentation.inputs

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * # WowUiSlider
 *
 * Компонент слайдера в стиле WowUi.
 *
 * @param value текущее значение слайдера (число из последовательности 0f..1f)
 * @param onValueChange обработчик изменения значения (передает число из последовательности 0f..1f)
 * @param modifier модификатор Compose
 * @param filledTrackColor цвет заполненной части трека + "ручки"
 * @param unfilledTrackColor цвет незаполненной части трека
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WowUiSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    filledTrackColor: Color = MaterialTheme.colorScheme.primary,
    unfilledTrackColor: Color = MaterialTheme.colorScheme.surfaceVariant,
) {
    val animatedValue by animateFloatAsState(
        targetValue = value,
        animationSpec = spring(),
    )

    Slider(
        value = animatedValue,
        onValueChange = onValueChange,
        colors = SliderDefaults.colors(
            thumbColor = filledTrackColor,
            activeTrackColor = filledTrackColor,
            inactiveTrackColor = unfilledTrackColor,
        ),
        thumb = {
            Spacer(
                Modifier
                    .clip(CircleShape)
                    .size(24.dp)
                    .background(filledTrackColor)
            )
        },
        track = { sliderState ->
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(8.dp)
            ) {
                Spacer(
                    Modifier
                        .fillMaxSize()
                        .background(unfilledTrackColor, CircleShape)
                )

                Spacer(
                    Modifier
                        .fillMaxWidth(sliderState.value)
                        .fillMaxHeight()
                        .background(filledTrackColor.copy(0.8f), CircleShape)
                )
            }
        },
        modifier = modifier.height(24.dp),
    )
}