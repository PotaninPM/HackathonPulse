package com.khorosho.common.feed.data.source.remote.feed

import com.khorosho.common.feed.data.source.remote.feed.dto.FeedResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

internal interface FeedApi {

    @GET("feed")
    suspend fun getFeed(
        @Query("size") size: Int,
    ): FeedResponseDto
}