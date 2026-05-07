package com.teils.core.uikit.presentation.inputs.textfield.validators

import androidx.compose.ui.text.input.KeyboardType

/**
 * # FullNameValidator
 *
 * Реализация [Validator] для поля ввода ФИО без разделений.
 *
 * ## Форматирование
 * 1. При вводе все слова в тексте приводятся к формату, где:
 *      1. Первая буква заглавная
 *      2. Все символы либо буква, либо дефис
 *
 *    всего максимум 3 слова (фамилия, имя и отчество)
 *
 * 2. Валидация проверяет что строка содержит минимум 2 части
 */
internal object FullNameValidator : Validator {

    override val keyboardType = KeyboardType.Text

    override fun filterInput(input: String): String =
        input.replace(Regex("[^\\p{L}\\- ]+"), "")
            .split(" ")
            .take(3)
            .joinToString(" ") {
                it.split("-").joinToString("-") { part ->
                    part.lowercase().replaceFirstChar(Char::uppercaseChar)
                }
            }

    override fun validate(value: String): Boolean {
        if (value.isEmpty()) return true

        val regex = Regex(
            "^\\p{Lu}\\p{Ll}*(-\\p{Lu}\\p{Ll}*)?( \\p{Lu}\\p{Ll}*(-\\p{Lu}\\p{Ll}*)?){1,2}$"
        )
        return regex.matches(value)
    }
}