package com.khorosho.common.user.utils.user

import com.khorosho.common.feed.utils.feedcard.FeedCardModel

data class UserInfoWithPostsModel(
    val user: UserInfo,
    val posts: List<FeedCardModel>,
    val isSubscribed: Boolean,
)