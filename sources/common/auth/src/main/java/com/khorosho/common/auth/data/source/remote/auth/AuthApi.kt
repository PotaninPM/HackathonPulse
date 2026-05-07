package com.khorosho.common.auth.data.source.remote.auth

import com.khorosho.common.auth.data.source.remote.auth.dto.AuthResponseDto
import com.khorosho.common.auth.data.source.remote.auth.dto.LoginRequestDto
import com.khorosho.common.auth.data.source.remote.auth.dto.RegisterRequestDto
import retrofit2.http.Body
import retrofit2.http.POST

internal interface AuthApi {

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequestDto)

    @POST("auth/sign-in")
    suspend fun login(@Body request: LoginRequestDto): AuthResponseDto
}