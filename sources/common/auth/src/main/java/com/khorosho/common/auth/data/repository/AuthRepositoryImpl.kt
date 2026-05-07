package com.khorosho.common.auth.data.repository

import com.khorosho.common.auth.data.source.local.prefs.AuthPreferences
import com.khorosho.common.auth.data.source.remote.auth.AuthApi
import com.khorosho.common.auth.data.source.remote.auth.dto.LoginRequestDto
import com.khorosho.common.auth.data.source.remote.auth.dto.RegisterRequestDto
import com.khorosho.common.auth.domain.repository.AuthRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

internal class AuthRepositoryImpl(
    private val authApi: AuthApi,
    private val authPreferences: AuthPreferences,
) : AuthRepository {

    override suspend fun signUp(email: String, name: String, password: String, segment: String): Result<Unit> =
        runCatching {
            authPreferences.jwtToken = withContext(Dispatchers.IO) {
                authApi.register(
                    RegisterRequestDto(email, name, password, segment)
                )

                authApi.login(LoginRequestDto(email, password))
            }.token
        }

    override suspend fun login(email: String, password: String): Result<Unit> = runCatching {
        withContext(Dispatchers.IO) {
            authPreferences.jwtToken = authApi.login(LoginRequestDto(email, password)).token
        }
    }

    override suspend fun logout() = withContext(Dispatchers.IO) {
        authPreferences.clear()
    }

    override suspend fun isAuthorized(): Boolean = authPreferences.isAuthorized()

    override fun getAccessToken(): String? = authPreferences.jwtToken?.let(::formatAccessToken)

    private fun formatAccessToken(jwtToken: String): String {
        if (jwtToken.startsWith(BEARER_PREFIX)) {
            return jwtToken
        }

        return "$BEARER_PREFIX$jwtToken"
    }

    private companion object {
        private const val BEARER_PREFIX = "Bearer "
    }
}
