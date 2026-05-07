package com.khorosho.common.user.data.source.remote.user

import com.khorosho.common.user.data.source.remote.user.dto.UserPostsResponseDto
import com.khorosho.common.user.data.source.remote.user.dto.UsersMeProfileResponseDto
import com.khorosho.common.user.data.source.remote.user.dto.UsersMeResponseDto
import retrofit2.http.GET
import retrofit2.http.Path

internal interface UserApi {

    @GET("users/me")
    suspend fun getUser(): UsersMeResponseDto

    @GET("users/me/profile")
    suspend fun getUserProfile(): UsersMeProfileResponseDto

    @GET("users/{userId}/posts")
    suspend fun getUserPosts(
        @Path("userId") userId: String
    ): UserPostsResponseDto
}
