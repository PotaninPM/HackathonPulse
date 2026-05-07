package com.khorosho.common.auth.di

import com.khorosho.common.auth.data.repository.AuthRepositoryImpl
import com.khorosho.common.auth.data.source.local.prefs.AuthPreferences
import com.khorosho.common.auth.data.source.remote.auth.AuthApi
import com.khorosho.common.auth.domain.repository.AuthRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object AuthModule {
    @Provides
    @Singleton
    internal fun provideAuthApi(retrofit: Retrofit): AuthApi =
        retrofit.create(AuthApi::class.java)

    @Provides
    @Singleton
    internal fun provideAuthRepository(
        api: AuthApi,
        authPreferences: AuthPreferences,
    ): AuthRepository = AuthRepositoryImpl(api, authPreferences)
}
