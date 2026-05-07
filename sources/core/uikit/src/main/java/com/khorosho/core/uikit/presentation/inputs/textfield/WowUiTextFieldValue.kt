package com.khorosho.core.uikit.presentation.inputs.textfield

/**
 * # WowUiTextFieldValue
 *
 * @param text строка, отображающаяся в поле вводе
 * @param error содержит ли строка ошибку
 */
data class WowUiTextFieldValue(
    val text: String = "",
    val error: Boolean = false,
)