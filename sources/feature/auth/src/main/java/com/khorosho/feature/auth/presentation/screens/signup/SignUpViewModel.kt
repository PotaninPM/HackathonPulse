package com.khorosho.feature.auth.presentation.screens.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khorosho.common.auth.domain.repository.AuthRepository
import com.khorosho.core.uikit.presentation.inputs.textfield.WowUiTextFieldValue
import com.khorosho.core.vibration.presentation.WowUiVibrator
import com.khorosho.core.vibration.presentation.WowUiVibratorMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class SignUpViewModel @Inject constructor(
    private val vibrator: WowUiVibrator,
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _signUpAvailable = MutableStateFlow(false)
    val signUpAvailable: StateFlow<Boolean> = _signUpAvailable

    private val _email = MutableStateFlow(WowUiTextFieldValue())
    val email: StateFlow<WowUiTextFieldValue> = _email

    private val _name = MutableStateFlow(WowUiTextFieldValue())
    val name: StateFlow<WowUiTextFieldValue> = _name

    private val _password = MutableStateFlow(WowUiTextFieldValue())
    val password: StateFlow<WowUiTextFieldValue> = _password

    private val _segment= MutableStateFlow(WowUiTextFieldValue())
    val segment: StateFlow<WowUiTextFieldValue> = _segment

    fun updateEmail(value: WowUiTextFieldValue) {
        _email.update { value }
        checkIfLoginAvailable()
    }

    fun updateName(value: WowUiTextFieldValue) {
        _name.update { value }
        checkIfLoginAvailable()
    }

    fun updatePassword(value: WowUiTextFieldValue) {
        _password.update { value }
        checkIfLoginAvailable()
    }

    fun signUp(onSuccess: () -> Unit) = viewModelScope.launch {
        _loading.value = true
        authRepository.signUp(email.value.text, name.value.text, password.value.text, segment = segment.value.text).fold(
            onSuccess = {
                vibrator.vibrate(WowUiVibratorMode.DOUBLE_CLICK)
                onSuccess()
            },
            onFailure = { vibrator.vibrate(WowUiVibratorMode.SHORT_VIBRATION) },
        )
        _loading.value = false
    }

    private fun checkIfLoginAvailable() = _signUpAvailable.update {
        email.value.text.isNotBlank()
                && name.value.text.isNotBlank()
                && password.value.text.isNotBlank()
    }
}
