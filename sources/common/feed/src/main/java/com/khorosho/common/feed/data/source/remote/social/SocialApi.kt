package com.khorosho.common.feed.data.source.remote.social

import com.khorosho.common.feed.data.source.remote.social.dto.SendReactionRequestDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.POST
import retrofit2.http.Path

internal interface SocialApi {

    @POST("users/{userId}/subscribe")
    suspend fun subscribe(
        @Path("userId") userId: String
    )

    @DELETE("users/{userId}/subscribe")
    suspend fun unsubscribe(
        @Path("userId") userId: String
    )

    @POST("content/{contentId}/reaction")
    suspend fun sendReaction(
        @Path("contentId") contentId: String,
        @Body body: SendReactionRequestDto,
    )

    @DELETE("content/{contentId}/reaction")
    suspend fun deleteReaction(
        @Path("contentId") contentId: String,
    )
}