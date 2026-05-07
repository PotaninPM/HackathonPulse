package com.khorosho.core.uikit.presentation.text

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith

/**
 * # WowUiTextAnimation
 *
 * Sealed-класс, описывающий анимации изменения текста для [WowUiText].
 * Предоставляет разные стратегии анимации появления и исчезновения текстового содержимого.
 */
sealed class WowUiTextAnimation(
    val animation: AnimatedContentTransitionScope<String>.() -> ContentTransform
) {
    /**
     * Вертикальная анимация для изменения текста.
     * Новый текст появляется снизу с одновременным затуханием, а старый уходит вверх с одновременным исчезновением.
     */
    class Vertical : WowUiTextAnimation(
        {
            (slideInVertically { it } + fadeIn())
                .togetherWith(slideOutVertically { -it } + fadeOut())
        }
    )

    /**
     * Горизонтальная анимация для изменения текста.
     * Новый текст появляется справа с одновременным затуханием, а старый уходит влево с одновременным исчезновением.
     */
    private class Horizontal : WowUiTextAnimation(
        {
            (slideInHorizontally { it } + fadeIn())
                .togetherWith(slideOutHorizontally { -it } + fadeOut())
        }
    )
}
