package com.teils.core.network

import android.content.SharedPreferences
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

internal class AuthHeaderInterceptor @Inject constructor(
    private val sharedPreferences: SharedPreferences,
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val jwtToken = sharedPreferences.getString(KEY_JWT_TOKEN, null)
        val request = chain.request().newBuilder().apply {
            jwtToken?.takeIf(String::isNotBlank)?.let { header(HEADER_AUTHORIZATION, "$BEARER_PREFIX$it") }
        }.build()

        return chain.proceed(request)
    }

    private companion object {
        private const val KEY_JWT_TOKEN = "jwt_token"
        private const val HEADER_AUTHORIZATION = "Authorization"
        private const val BEARER_PREFIX = "Bearer "
    }
}
