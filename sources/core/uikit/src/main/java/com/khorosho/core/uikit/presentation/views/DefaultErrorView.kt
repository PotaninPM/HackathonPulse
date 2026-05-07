package com.khorosho.core.uikit.presentation.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.khorosho.core.uikit.R
import com.khorosho.core.uikit.presentation.buttons.WowUiTinyButton
import com.khorosho.core.uikit.presentation.text.WowUiText

@Composable
fun DefaultErrorView(
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
    title: String = stringResource(R.string.default_error_title),
    description: String = stringResource(R.string.default_error_description),
    buttonText: String = stringResource(R.string.default_error_button_text),
    showButton: Boolean = true,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        WowUiText(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onBackground,
        )

        Spacer(Modifier.height(8.dp))

        WowUiText(
            text = description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        if (showButton) {
            Spacer(Modifier.height(24.dp))

            WowUiTinyButton(
                text = buttonText,
                onCLick = onRetry,
            )
        }
    }
}
