package com.khorosho.core.uikit.presentation.inputs

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.khorosho.core.uikit.R
import com.khorosho.core.uikit.presentation.text.WowUiText

/**
 * # WowUiStepper
 *
 * Компонент счетчика, который позволяет пользователю увеличивать или уменьшать числовое значение
 * в пределах заданного диапазона с помощью кнопок плюс и минус.
 *
 * @param currentStep Текущее числовое значение, отображаемое в stepper.
 * @param onStepChange Функция обратного вызова, вызываемая при изменении значения (увеличении или уменьшении).
 * @param minStep Минимально допустимое значение счетчика (по умолчанию 0).
 * @param maxStep Максимально допустимое значение счетчика (по умолчанию 10).
 */
@Composable
fun WowUiStepper(
    currentStep: Int,
    onStepChange: (Int) -> Unit,
    minStep: Int = 0,
    maxStep: Int = 10
) {
    Row(
        Modifier
            .border(
                1.dp,
                MaterialTheme.colorScheme.tertiary,
                RoundedCornerShape(50)
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = { onStepChange(currentStep - 1) },
            enabled = currentStep > minStep
        ) {
            Icon(
                painter = painterResource(id = R.drawable.minus_icon),
                contentDescription = null,
                tint = if (currentStep > minStep) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.tertiary
                },
                modifier = Modifier.size(24.dp)
            )
        }

        WowUiText(
            text = currentStep.toString(),
            style = MaterialTheme.typography.titleMedium,
        )

        IconButton(
            onClick = { onStepChange(currentStep + 1) },
            enabled = currentStep < maxStep
        ) {
            Icon(
                painter = painterResource(id = R.drawable.plus_icon),
                contentDescription = null,
                tint = if (currentStep < maxStep) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                modifier = Modifier.size(24.dp),
            )
        }
    }
}
