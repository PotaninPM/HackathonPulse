package com.khorosho.feature.auth.presentation.screens.signup.views

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.khorosho.core.uikit.presentation.text.WowUiText
import com.khorosho.core.uikit.presentation.utils.debounced
import com.khorosho.feature.auth.R

@Composable
internal fun SignUpHasAccountView(navigateToSignUpScreen: () -> Unit) {
    Row(
        modifier = Modifier
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = navigateToSignUpScreen.debounced(),
            )
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        WowUiText(
            text = stringResource(R.string.dont_have_account),
            style = MaterialTheme.typography.bodySmall,
        )

        Spacer(Modifier.width(4.dp))

        WowUiText(
            text = stringResource(R.string.register_button),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.primary,
        )
    }
}