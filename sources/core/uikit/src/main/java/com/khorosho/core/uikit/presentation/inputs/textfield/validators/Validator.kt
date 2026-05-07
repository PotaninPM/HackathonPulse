package com.teils.core.uikit.presentation.inputs.textfield.validators

import androidx.compose.ui.text.input.KeyboardType

/**
 * # Validator
 *
 * Родительский интерфейс для валидаторов всех типов.
 *
 * **Функционал:**
 * - filterInput отвечает за фильтрацию вводимых данных
 * - validate отвечает за проверку введенного значения на валидность/завершенность
 */
internal sealed interface Validator {

    val keyboardType: KeyboardType

    fun filterInput(input: String): String
    fun validate(value: String): Boolean
}