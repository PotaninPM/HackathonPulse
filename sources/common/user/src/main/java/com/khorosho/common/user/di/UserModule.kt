package com.khorosho.common.user.di

import com.khorosho.common.auth.domain.repository.AuthRepository
import com.khorosho.common.user.data.repositories.UserRepositoryImpl
import com.khorosho.common.user.data.source.remote.user.UserApi
import com.khorosho.common.user.domain.repositories.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object UserModule {

    @Provides
    @Singleton
    internal fun provideUserApi(retrofit: Retrofit): UserApi =
        retrofit.create(UserApi::class.java)

    @Provides
    @Singleton
    internal fun provideUserRepository(
        authRepository: AuthRepository,
        userApi: UserApi,
    ): UserRepository = UserRepositoryImpl(authRepository, userApi)
}
