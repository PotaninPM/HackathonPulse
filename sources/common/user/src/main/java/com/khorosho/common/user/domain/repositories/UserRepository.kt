package com.khorosho.common.user.domain.repositories

import com.khorosho.common.user.utils.profile.UserProfileModel
import com.khorosho.common.user.utils.user.UserInfo
import com.khorosho.common.user.utils.user.UserInfoWithPostsModel

interface UserRepository {
    suspend fun getUserInfo(): Result<UserInfo>
    suspend fun getUserProfile(): Result<UserProfileModel>
    suspend fun getUserInfoWithPosts(userId: String): Result<UserInfoWithPostsModel>
}
