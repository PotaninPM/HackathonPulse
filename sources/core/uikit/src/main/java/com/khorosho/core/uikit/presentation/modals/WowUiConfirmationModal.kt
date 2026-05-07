package com.khorosho.core.uikit.presentation.modals

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.khorosho.core.uikit.presentation.buttons.WowUiButton
import com.khorosho.core.uikit.presentation.text.WowUiText

/**
 * # WowUiConfirmationModal
 *
 * Диалог подтверждения с двумя действиями: основной кнопкой подтверждения и дополнительным вариантом отмены.
 * Обычно используется для действий, которые требуют явного подтверждения пользователя (например, удаления элемента).
 *
 * @param title Текст заголовка, отображаемый в верхней части модального окна.
 * @param text Основной текст сообщения, содержащий детали или контекст подтверждения.
 * @param confirmButtonText Текст основной кнопки действия (например, "Подтвердить", "Удалить").
 * @param denyButtonText Текст дополнительного действия отмены (например, "Отмена").
 * @param onConfirm Функция обратного вызова, вызываемая при нажатии на кнопку подтверждения.
 * @param onDeny Функция обратного вызова, вызываемая при закрытии модального окна или выборе действия отмены.
 */
@Composable
fun WowUiConfirmationModal(
    title: String,
    text: String,
    confirmButtonText: String,
    denyButtonText: String,
    onConfirm: () -> Unit,
    onDeny: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDeny,
        properties = DialogProperties(dismissOnClickOutside = true)
    ) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(32.dp))
                .background(MaterialTheme.colorScheme.surface)
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            WowUiText(
                text = title,
                style = MaterialTheme.typography.displaySmall,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            WowUiText(
                text = text,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            WowUiButton(
                text = confirmButtonText,
                modifier = Modifier.fillMaxWidth(),
                onCLick = onConfirm
            )

            Spacer(modifier = Modifier.height(24.dp))

            WowUiText(
                text = denyButtonText,
                modifier = Modifier.clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onDeny
                ),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
