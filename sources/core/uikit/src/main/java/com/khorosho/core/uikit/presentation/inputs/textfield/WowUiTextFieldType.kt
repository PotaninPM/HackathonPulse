package com.khorosho.core.uikit.presentation.inputs.textfield

/**
 * # WowUiTextFieldType
 *
 * Тип поля ввода. Необходим для валидации и оформления.
 * За валидацию отвечают наследники класса Validator внутри uikit.
 *
 * ## Доступные типы:
 * - FullName - полное ФИО, без разделения
 * - SingleName - одно имя собственное
 * - PassportSeries - серия паспорта РФ (4 цифры)
 * - PassportNumber - номер паспорта РФ (6 цифр)
 * - PassportDivisionCode - код подразделения паспорта РФ (XXX-XXX)
 * - Date - дата в формате ДД.ММ.ГГГГ
 * - INN - ИНН физического лица (12 цифр)
 * - SNILS - СНИЛС (XXX-XXX-XXX YY)
 * - Email - электронная почта
 * - Phone - номер телефона в формате +7 (XXX) XXX-XX-XX
 * - Money - денежная сумма с указанием валюты
 * - Default - любой текст, без валидации
 */
sealed class WowUiTextFieldType {
    object FullName : WowUiTextFieldType()
    object SingleName : WowUiTextFieldType()
    object PassportSeries : WowUiTextFieldType()
    object PassportNumber : WowUiTextFieldType()
    object PassportDivisionCode : WowUiTextFieldType()
    object Date : WowUiTextFieldType()
    object INN : WowUiTextFieldType()
    object SNILS : WowUiTextFieldType()
    object Email : WowUiTextFieldType()
    object PostalCode : WowUiTextFieldType()
    object Phone : WowUiTextFieldType()
    object Money : WowUiTextFieldType()
    object Default : WowUiTextFieldType()
}