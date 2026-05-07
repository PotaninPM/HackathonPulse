package com.khorosho.core.uikit.presentation.text

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow

/**
 * # WowUiText
 *
 * Оборачивает [Text] и анимирует изменения содержимого с помощью [AnimatedContent],
 * если указан [textAnimation]. В противном случае отображает обычный текст.
 *
 * @param text Текст для отображения.
 * @param color Цвет текста (по умолчанию из [MaterialTheme.colorScheme.onBackground]).
 * @param style Стиль текста (по умолчанию из [MaterialTheme.typography]).
 * @param modifier Modifier для разметки или стилизации.
 * @param textAlign Выравнивание текста внутри его контейнера.
 * @param textAnimation Необязательная анимация для изменения текста. Если `null`, анимация не применяется.
 */
@OptIn(ExperimentalAnimationApi::class)
@Composable
fun WowUiText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onBackground,
    style: TextStyle = MaterialTheme.typography.bodyMedium,
    textAlign: TextAlign = TextAlign.Start,
    textAnimation: WowUiTextAnimation? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Ellipsis,
    onOverflow: () -> Unit = {},
) {
    if (textAnimation != null) {
        AnimatedContent(
            targetState = text,
            transitionSpec = textAnimation.animation,
            modifier = modifier,
        ) { targetText ->
            Text(
                text = targetText,
                color = color,
                style = style,
                modifier = modifier,
                textAlign = textAlign,
                maxLines = maxLines,
                overflow = overflow,
            )
        }
    } else {
        Text(
            text = text,
            color = color,
            style = style,
            modifier = modifier,
            textAlign = textAlign,
            maxLines = maxLines,
            overflow = overflow,
            onTextLayout = {
                if (it.hasVisualOverflow) onOverflow()
            },
        )
    }
}
