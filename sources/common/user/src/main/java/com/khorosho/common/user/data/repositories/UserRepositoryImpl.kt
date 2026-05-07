package com.khorosho.common.user.data.repositories

import com.khorosho.common.auth.domain.repository.AuthRepository
import com.khorosho.common.feed.data.mappers.toFeedPostCard
import com.khorosho.common.user.data.mappers.toUserInfo
import com.khorosho.common.user.data.mappers.toUserProfile
import com.khorosho.common.user.data.source.remote.user.UserApi
import com.khorosho.common.user.domain.repositories.UserRepository
import com.khorosho.common.user.utils.profile.UserProfileModel
import com.khorosho.common.user.utils.user.UserInfo
import com.khorosho.common.user.utils.user.UserInfoWithPostsModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

internal class UserRepositoryImpl(
    private val authRepository: AuthRepository,
    private val userApi: UserApi,
) : UserRepository {

    override suspend fun getUserInfo(): Result<UserInfo> = runCatching {
        withContext(Dispatchers.IO) {
            requireNotNull(authRepository.getAccessToken())
            userApi.getUser().toUserInfo()
        }
    }

    override suspend fun getUserProfile(): Result<UserProfileModel> = runCatching {
        withContext(Dispatchers.IO) {
            requireNotNull(authRepository.getAccessToken())
            userApi.getUserProfile().toUserProfile()
        }
    }

    override suspend fun getUserInfoWithPosts(userId: String): Result<UserInfoWithPostsModel> =
        runCatching {
            withContext(Dispatchers.IO) {
                userApi.getUserPosts(userId).let { userWithPosts ->
                    UserInfoWithPostsModel(
                        user = userWithPosts.user.toUserInfo(),
                        posts = userWithPosts.posts.map { it.toFeedPostCard() },
                        isSubscribed = userWithPosts.isSubscribed,
                    )
                }
            }
        }
}
