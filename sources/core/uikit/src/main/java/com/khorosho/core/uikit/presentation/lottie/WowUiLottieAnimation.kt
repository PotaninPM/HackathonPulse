package com.khorosho.core.uikit.presentation.lottie

import androidx.annotation.RawRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.graphics.BlendModeColorFilterCompat
import androidx.core.graphics.BlendModeCompat
import com.airbnb.lottie.LottieProperty
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCancellationBehavior
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.airbnb.lottie.compose.rememberLottieDynamicProperties
import com.airbnb.lottie.compose.rememberLottieDynamicProperty

/**
 * # WowUiLottieAnimation
 *
 * Компонент, который скрывает в себе логику работы с анимациями векторных изображений.
 *
 * [Подробнее про lottie](https://lottie.airbnb.tech/)
 *
 * @param rawRes ресурс, содержащий в себе json с анимацией в формате lottie
 * @param modifier модификатор Compose
 * @param isPlaying флаг, который указывает анимации когда проигрываться
 * @param onAnimationCompleted вызывается когда анимация завершается
 * @param tint позволяет задать цвет анимируемому компоненту.
 */
@Composable
fun WowUiLottieAnimation(
    @RawRes rawRes: Int,
    modifier: Modifier = Modifier,
    isPlaying: Boolean = true,
    onAnimationCompleted: () -> Unit = {},
    tint: Color? = null,
) {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(rawRes))

    val progress by animateLottieCompositionAsState(
        composition = composition,
        isPlaying = isPlaying,
        cancellationBehavior = LottieCancellationBehavior.OnIterationFinish,
    )

    // Устанавливаем цвет tint для изображения, если он указан
    val dynamicProperties = tint?.let {
        rememberLottieDynamicProperties(
            rememberLottieDynamicProperty(
                property = LottieProperty.COLOR_FILTER,
                value = BlendModeColorFilterCompat.createBlendModeColorFilterCompat(
                    it.toArgb(),
                    BlendModeCompat.SRC_ATOP,
                ),
                keyPath = arrayOf("**"),
            ),
        )
    }

    LaunchedEffect(progress) {
        if (progress == 1f) onAnimationCompleted()
    }

    LottieAnimation(
        composition = composition,
        progress = { if (isPlaying) progress else 1f },
        modifier = modifier,
        dynamicProperties = dynamicProperties,
    )
}
