package com.khorosho.core.uikit.presentation.inputs

/**
 * Это для [WowUiTextField].
 */
sealed class WowUiTextFieldValidation {

    // Обычная не пустая валиадция
    internal data class Required(
        val errorMessage: String? = null
    ) : WowUiTextFieldValidation()

    // валидация email
    data class Email(
        val emptyError: String? = null,
        val invalidFormatError: String? = null
    ) : WowUiTextFieldValidation()

    // Валидация пароля
    data class Password(
        val minLength: Int = 8,
        val requireUppercase: Boolean = true,
        val requireLowercase: Boolean = true,
        val requireDigit: Boolean = true,
        val requireSpecialCharacter: Boolean = false,
        val emptyError: String? = null,
        val minLengthError: String? = null,
        val uppercaseError: String? = null,
        val lowercaseError: String? = null,
        val digitError: String? = null,
        val specialCharacterError: String? = null
    ) : WowUiTextFieldValidation()

    // валидация для денег
    internal data class Money(
        val maxLength: Long = 10,
        val emptyError: String? = null,
        val invalidFormatError: String? = null
    ) : WowUiTextFieldValidation()

    // кастом штука
    internal class Custom(
        val validator: (value: String) -> String?
    ) : WowUiTextFieldValidation()
}

data class WowUiTextFieldValidationState(
    val isValid: Boolean,
    val errorMessage: String?
)
