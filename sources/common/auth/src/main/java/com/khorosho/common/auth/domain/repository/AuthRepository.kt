package com.khorosho.common.auth.domain.repository

interface AuthRepository {
    suspend fun signUp(email: String, name: String, password: String, segment: String): Result<Unit>
    suspend fun login(email: String, password: String): Result<Unit>
    suspend fun logout()
    suspend fun isAuthorized(): Boolean
    fun getAccessToken(): String?
}
