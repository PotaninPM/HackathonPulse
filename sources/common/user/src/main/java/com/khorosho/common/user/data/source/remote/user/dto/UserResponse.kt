package com.khorosho.common.user.data.source.remote.user.dto

import com.khorosho.common.feed.data.source.remote.feed.dto.FeedCardDto


internal data class UserPostsResponseDto(
    val isSubscribed: Boolean,
    val user: UsersMeResponseDto,
    val posts: List<FeedCardDto>,
)

internal data class UsersMeResponseDto(
    val id: String,
    val nickname: String,
    val avatarUrl: String?,
)

internal data class UsersMeProfileResponseDto(
    val subscriptions: List<SubscriptionDto>?,
    val likedContent: List<FeedCardDto>?,
)

internal data class SubscriptionDto(
    val id: String,
    val nickname: String,
    val avatarUrl: String?,
)