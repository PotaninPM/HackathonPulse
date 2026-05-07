package com.khorosho.common.gamification.data.mappers

import com.khorosho.common.gamification.data.source.remote.daysstreak.dto.CellDto
import com.khorosho.common.gamification.utils.daysstreak.DayStreakCellModel

internal fun CellDto.mapToDaysStreakModel() = DayStreakCellModel(
    dayNumber = dayNumber,
    filled = filled,
    hasReward = hasReward,
    rewardXp = rewardXp,
)