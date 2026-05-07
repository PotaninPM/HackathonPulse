package com.khorosho.core.uikit.presentation.modals

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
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
 * # WowUiWarningModal
 *
 * Простой диалог предупреждения, отображающий заголовок, сообщение и одну кнопку действия.
 * Обычно используется, чтобы сообщить пользователю о предупреждении или важном сообщении, которое требует подтверждения.
 *
 * @param title Текст заголовка, отображаемый в верхней части предупреждения.
 * @param text Основной текст сообщения, показываемый под заголовком.
 * @param buttonText Текст единственной кнопки подтверждения или ознакомления.
 * @param onClose Функция обратного вызова, вызываемая при закрытии диалога или нажатии на кнопку.
 */
@Composable
fun WowUiWarningModal(
    title: String,
    text: String,
    buttonText: String,
    onClose: () -> Unit,
) {
    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(dismissOnClickOutside = true)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(32.dp))
                .background(MaterialTheme.colorScheme.surface)
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            WowUiText(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            WowUiText(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            WowUiButton(
                text = buttonText,
                modifier = Modifier.fillMaxWidth(),
                onCLick = onClose
            )
        }
    }
}
