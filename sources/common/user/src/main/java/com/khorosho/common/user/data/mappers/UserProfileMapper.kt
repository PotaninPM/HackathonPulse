package com.khorosho.common.user.data.mappers

import com.khorosho.common.feed.data.mappers.toFeedPostCard
import com.khorosho.common.user.data.source.remote.user.dto.UsersMeProfileResponseDto
import com.khorosho.common.user.utils.profile.SubscriptionModel
import com.khorosho.common.user.utils.profile.UserProfileModel

internal fun UsersMeProfileResponseDto.toUserProfile() = UserProfileModel(
    subscriptions = subscriptions.orEmpty().map {
        SubscriptionModel(
            id = it.id,
            nickname = it.nickname,
            avatarUrl = it.avatarUrl,
            active = true,
        )
    },
    likedContent = likedContent.orEmpty().map { it.toFeedPostCard() },
)
