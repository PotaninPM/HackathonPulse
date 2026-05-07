package com.khorosho.feature.auth.presentation.screens.signup

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khorosho.core.uikit.presentation.buttons.WowUiButton
import com.khorosho.core.uikit.presentation.inputs.textfield.WowUiTextField
import com.khorosho.core.uikit.presentation.inputs.textfield.WowUiTextFieldType
import com.khorosho.core.uikit.presentation.text.WowUiText
import com.khorosho.feature.auth.R
import com.khorosho.feature.auth.presentation.screens.signup.views.SignUpHasAccountView

@Composable
internal fun SignUpView(
    onSignUpSuccess: () -> Unit,
    navigateToLoginScreen: () -> Unit,
    viewModel: SignUpViewModel = hiltViewModel(),
) {
    val loading by viewModel.loading.collectAsStateWithLifecycle()
    val signUpAvailable by viewModel.signUpAvailable.collectAsStateWithLifecycle()
    val email by viewModel.email.collectAsStateWithLifecycle()
    val name by viewModel.name.collectAsStateWithLifecycle()
    val password by viewModel.password.collectAsStateWithLifecycle()

    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = { focusManager.clearFocus() },
            )
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        WowUiText(
            text = stringResource(R.string.sign_up_title),
            style = MaterialTheme.typography.displayMedium,
            modifier = Modifier.padding(top = 16.dp),
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            WowUiTextField(
                value = name,
                onValueChange = viewModel::updateName,
                placeholder = stringResource(R.string.name),
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(8.dp))

            WowUiTextField(
                value = email,
                onValueChange = viewModel::updateEmail,
                placeholder = stringResource(R.string.email),
                type = WowUiTextFieldType.Email,
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(8.dp))

            WowUiTextField(
                value = password,
                onValueChange = viewModel::updatePassword,
                placeholder = stringResource(R.string.password),
                isSecured = true,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            WowUiButton(
                text = stringResource(R.string.sign_up),
                onCLick = { viewModel.signUp(onSignUpSuccess) },
                isEnabled = signUpAvailable,
                isLoading = loading,
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(Modifier.height(16.dp))

            SignUpHasAccountView(navigateToLoginScreen)
        }
    }
}
