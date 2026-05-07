package com.khorosho.common.gamification.data.mappers

import com.khorosho.common.gamification.data.source.remote.gamification.dto.NextXpPrizeResponseDto
import com.khorosho.common.gamification.data.source.remote.gamification.dto.XpPrizeDto
import com.khorosho.common.gamification.data.source.remote.gamification.dto.XpPrizesResponseDto
import com.khorosho.common.gamification.data.source.remote.gamification.dto.XpTaskDto
import com.khorosho.common.gamification.utils.gamification.NextXpPrizeInfo
import com.khorosho.common.gamification.utils.gamification.XpPrize
import com.khorosho.common.gamification.utils.gamification.XpPrizesInfo
import com.khorosho.common.gamification.utils.gamification.XpTask

internal fun XpTaskDto.toDomain() = XpTask(
    id = id,
    isDone = isDone,
    description = description,
    rewardXp = rewardXp,
    isCountable = isCountable,
    currentStatus = currentStatus,
    maxStatus = maxStatus
)

internal fun XpPrizeDto.toDomain() = XpPrize(
    id = id,
    prizeUrl = prizeUrl,
    name = name,
    description = description,
    xpNeeded = xpNeeded,
    isCollected = isCollected
)

internal fun XpPrizesResponseDto.toDomain() = XpPrizesInfo(
    myXp = myXp,
    prizes = prizes.map { it.toDomain() }
)

internal fun NextXpPrizeResponseDto.toDomain() = NextXpPrizeInfo(
    myXp = myXp,
    nextPrizeXp = nextPrizeXp,
    previousPrizeXp = previousPrizeXp,
    hasUncollectedPrizes = hasUncollectedPrizes
)
