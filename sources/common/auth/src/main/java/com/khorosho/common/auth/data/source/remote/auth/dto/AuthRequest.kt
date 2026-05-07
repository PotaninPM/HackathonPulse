package com.khorosho.common.auth.data.source.remote.auth.dto

import kotlinx.serialization.Serializable


@Serializable
internal data class LoginRequestDto(val email: String, val password: String)

internal data class RegisterRequestDto(
    val email: String,
    val nickname: String,
    val password: String,
    val segment: String,
)
