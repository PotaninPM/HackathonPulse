package com.khorosho.common.user.data.mappers

import com.khorosho.common.user.data.source.remote.user.dto.UsersMeResponseDto
import com.khorosho.common.user.utils.user.UserInfo

internal fun UsersMeResponseDto.toUserInfo(): UserInfo = UserInfo(
    id = id,
    nickname = nickname,
    avatarUrl = avatarUrl,
)
