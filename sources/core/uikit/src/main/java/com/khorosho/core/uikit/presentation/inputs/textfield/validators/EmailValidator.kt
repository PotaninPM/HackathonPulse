package com.teils.core.uikit.presentation.inputs.textfield.validators

import androidx.compose.ui.text.input.KeyboardType

/**
 * # EmailValidator
 *
 * Реализация [Validator] для поля ввода электронной почты.
 *
 * ## Форматирование
 * 1. При вводе остаются только допустимые символы email: буквы, цифры, точка, дефис, подчеркивание и символ @
 *
 * 2. Валидация проверяет стандартный формат email (something@domain.com)
 */
internal object EmailValidator : Validator {

    override val keyboardType = KeyboardType.Email

    override fun filterInput(input: String): String =
        input.replace(Regex("[^\\p{L}\\p{N}@._-]+"), "")

    override fun validate(value: String): Boolean {
        if (value.isEmpty()) return true
        return Regex("^[\\p{L}\\p{N}._%+-]+@[\\p{L}\\p{N}.-]+\\.\\p{L}{2,}$").matches(value.trim())
    }
}
