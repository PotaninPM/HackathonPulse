package com.khorosho.core.vibration.di

import com.khorosho.core.vibration.presentation.WowUiVibrator
import com.khorosho.core.vibration.presentation.WowUiVibratorImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class CoreVibrationModule {

    @Suppress("unused")
    @Binds
    @Singleton
    abstract fun bindWowUiVibrator(impl: WowUiVibratorImpl): WowUiVibrator
}