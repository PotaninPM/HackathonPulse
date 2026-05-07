package com.khorosho.common.user.utils.profile

import com.khorosho.common.feed.utils.feedcard.FeedCardModel

data class UserProfileModel(
    val subscriptions: List<SubscriptionModel>,
    val likedContent: List<FeedCardModel>,
)

