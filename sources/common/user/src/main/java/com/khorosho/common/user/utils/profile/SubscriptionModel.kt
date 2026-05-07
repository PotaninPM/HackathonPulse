package com.khorosho.common.user.utils.profile

data class SubscriptionModel(
    val id: String,
    val nickname: String,
    val avatarUrl: String?,
    val active: Boolean,
)