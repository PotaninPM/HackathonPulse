package com.khorosho.common.feed.di

import com.khorosho.common.feed.data.repository.FeedRepositoryImpl
import com.khorosho.common.feed.data.source.remote.content.ContentApi
import com.khorosho.common.feed.data.source.remote.feed.FeedApi
import com.khorosho.common.feed.data.source.remote.games.GamesApi
import com.khorosho.common.feed.data.source.remote.social.SocialApi
import com.khorosho.common.feed.domain.repository.FeedRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object FeedModule {

    @Provides
    @Singleton
    internal fun provideFeedApi(retrofit: Retrofit): FeedApi =
        retrofit.create(FeedApi::class.java)

    @Provides
    @Singleton
    internal fun provideContentApi(retrofit: Retrofit): ContentApi =
        retrofit.create(ContentApi::class.java)

    @Provides
    @Singleton
    internal fun provideSocialApi(retrofit: Retrofit): SocialApi =
        retrofit.create(SocialApi::class.java)

    @Provides
    @Singleton
    internal fun provideGamesApi(retrofit: Retrofit): GamesApi =
        retrofit.create(GamesApi::class.java)

    @Provides
    @Singleton
    internal fun provideFeedRepository(
        feedApi: FeedApi,
        contentApi: ContentApi,
        socialApi: SocialApi,
        gamesApi: GamesApi,
    ): FeedRepository = FeedRepositoryImpl(feedApi, contentApi, socialApi, gamesApi)
}
