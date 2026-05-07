package com.khorosho.common.gamification.di

import com.khorosho.common.auth.domain.repository.AuthRepository
import com.khorosho.common.gamification.data.repositories.GamificationRepositoryImpl
import com.khorosho.common.gamification.data.source.remote.daysstreak.DaysStreakApi
import com.khorosho.common.gamification.data.source.remote.gamification.GamificationApi
import com.khorosho.common.gamification.domain.repositories.GamificationRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object GamificationModule {

    @Provides
    @Singleton
    internal fun provideGamificationApi(retrofit: Retrofit): GamificationApi =
        retrofit.create(GamificationApi::class.java)

    @Provides
    @Singleton
    internal fun provideDaysStreakApi(retrofit: Retrofit): DaysStreakApi =
        retrofit.create(DaysStreakApi::class.java)

    @Provides
    @Singleton
    internal fun provideGamificationRepository(
        authRepository: AuthRepository,
        gamificationRemoteSource: GamificationApi,
        daysStreakApi: DaysStreakApi,
    ): GamificationRepository =
        GamificationRepositoryImpl(authRepository, gamificationRemoteSource, daysStreakApi)
}
