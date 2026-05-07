package com.khorosho.common.gamification.utils.daysstreak

data class DayStreakCellModel(
    val dayNumber: Int,
    val filled: Boolean,
    val hasReward: Boolean,
    val rewardXp: Long,
)