package com.teils.core.uikit.presentation.inputs.textfield.validators

import androidx.compose.ui.text.input.KeyboardType

/**
 * # SingleNameValidator
 *
 * Реализация [Validator] для поля ввода одного имени собственного.
 *
 * ## Форматирование
 * 1. При вводе слово приводятся к формату, где:
 *      1. Первая буква заглавная
 *      2. Все символы либо буква, либо дефис
 *
 * 2. Валидация проверяет что строка содержит только одно слово
 */
internal object SingleNameValidator : Validator {

    override val keyboardType = KeyboardType.Text

    override fun filterInput(input: String): String =
        input
            .replace(Regex("[^\\p{L}\\-]+"), "")
            .split("-")
            .joinToString("-") { part ->
                part.lowercase().replaceFirstChar(Char::uppercaseChar)
            }

    override fun validate(value: String): Boolean {
        if (value.isEmpty()) return true

        val regex = Regex(
            "^\\p{Lu}\\p{Ll}*(-\\p{Lu}\\p{Ll}*)?$"
        )

        return regex.matches(value)
    }
}