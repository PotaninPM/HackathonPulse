package com.khorosho.feature.home.di

import com.khorosho.feature.home.data.repository.LottiePopupRepositoryImpl
import com.khorosho.feature.home.data.source.remote.lottie.LottieApi
import com.khorosho.feature.home.domain.repository.LottiePopupRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object FeatureHomeModule {

    @Provides
    @Singleton
    fun provideLottieApi(retrofit: Retrofit): LottieApi = retrofit.create(LottieApi::class.java)

    @Provides
    @Singleton
    fun provideLottiePopupRepository(lottieApi: LottieApi): LottiePopupRepository =
        LottiePopupRepositoryImpl(lottieApi)
}