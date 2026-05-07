package com.khorosho.feature.auth.presentation.screens.login

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khorosho.core.uikit.presentation.modals.WowUiAccountOption
import com.khorosho.core.uikit.presentation.modals.WowUiWarningModal
import com.khorosho.core.uikit.presentation.text.WowUiText
import com.khorosho.feature.auth.R

@Composable
internal fun LoginScreenView(
    onLoginSuccess: () -> Unit,
    viewModel: LoginScreenViewModel = hiltViewModel(),
) {
    val loading by viewModel.loading.collectAsStateWithLifecycle()
    val showLoginError by viewModel.showLoginError.collectAsStateWithLifecycle()

    if (showLoginError) {
        WowUiWarningModal(
            title = stringResource(R.string.invalid_data),
            text = stringResource(R.string.smth_went_wrong),
            buttonText = stringResource(R.string.close),
            onClose = viewModel::hideLoginError,
        )
    }

    BackHandler { }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .systemBarsPadding()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        WowUiText(
            text = stringResource(R.string.sign_in_title),
            style = MaterialTheme.typography.displayMedium,
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            viewModel.testAccounts.forEach { option ->
                AccountItem(
                    option = option,
                    onClick = {
                        viewModel.loginWithTestAccount(
                            email = option.title,
                            onSuccess = onLoginSuccess,
                        )
                    },
                    enabled = !loading,
                )
            }
        }

        WowUiText(
            text = stringResource(R.string.choose_test_account_hint),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}


@Composable
fun AccountItem(
    option: WowUiAccountOption,
    onClick: () -> Unit,
    enabled: Boolean,
) {
    val alpha by animateFloatAsState(if (enabled) 1f else 0.3f)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .alpha(alpha)
            .background(MaterialTheme.colorScheme.surface)
            .clickable(onClick = onClick, enabled = enabled)
            .padding(24.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        WowUiText(
            text = option.title,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f),
        )

        option.badgeText?.let {
            AccountBadge(it)
        }
    }
}


@Composable
private fun AccountBadge(text: String) {
    WowUiText(
        text = text,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onPrimary,
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(MaterialTheme.colorScheme.primary)
            .padding(horizontal = 10.dp, vertical = 6.dp),
    )
}