package com.khorosho.feature.auth.presentation.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khorosho.common.auth.domain.repository.AuthRepository
import com.khorosho.core.uikit.presentation.modals.WowUiAccountOption
import com.khorosho.core.vibration.presentation.WowUiVibrator
import com.khorosho.core.vibration.presentation.WowUiVibratorMode
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

private data class TestAccount(
    val email: String,
    val password: String,
    val segment: String
)

@HiltViewModel
internal class LoginScreenViewModel @Inject constructor(
    private val vibrator: WowUiVibrator,
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _showAccountChooser = MutableStateFlow(false)
    val showAccountChooser: StateFlow<Boolean> = _showAccountChooser

    private val _showLoginError = MutableStateFlow(false)
    val showLoginError: StateFlow<Boolean> = _showLoginError

    val testAccounts: List<WowUiAccountOption>
        get() = TEST_ACCOUNTS.map(::mapToAccountOption)

    fun showAccountChooser() {
        _showAccountChooser.value = true
    }

    fun hideAccountChooser() {
        _showAccountChooser.value = false
    }

    fun hideLoginError() {
        _showLoginError.value = false
    }

    fun loginWithTestAccount(
        email: String,
        onSuccess: () -> Unit,
    ) = viewModelScope.launch {
        val account = TEST_ACCOUNTS.firstOrNull { it.email == email } ?: run {
            vibrator.vibrate(WowUiVibratorMode.LONG_VIBRATION)
            _showLoginError.value = true
            return@launch
        }

        _loading.value = true
        authRepository.login(account.email, account.password).fold(
            onSuccess = {
                _showAccountChooser.value = false
                vibrator.vibrate(WowUiVibratorMode.DOUBLE_CLICK)
                onSuccess()
            },
            onFailure = {
                _showAccountChooser.value = false
                _showLoginError.value = true
                vibrator.vibrate(WowUiVibratorMode.LONG_VIBRATION)
            },
        )
        _loading.value = false
    }

    private companion object {
        val TEST_ACCOUNTS = listOf(
            TestAccount(
                email = "user2@gmail.com",
                password = "Lalala212104!",
                segment = "JUNIOR"
            ),
            TestAccount(
                email = "user4@gmail.com",
                password = "Lalala212104!",
                segment = "NOVICE"
            ),
            TestAccount(
                email = "user6@gmail.com",
                password = "Lalala212104!",
                segment = "EXPERIENCED"
            ),
            TestAccount(
                email = "user8@gmail.com",
                password = "Lalala212104!",
                segment = "EXPERT"
            ),
        )
    }
}

private fun mapToAccountOption(account: TestAccount): WowUiAccountOption = WowUiAccountOption(
    id = account.email,
    title = account.email,
    badgeText = account.segment,
)
