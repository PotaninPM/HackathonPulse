package com.khorosho.common.gamification.data.source.remote.daysstreak.dto

internal data class DaysStreakResponseDto(
    val preview: CellsDto,
)

internal data class CellsDto(
    val cells: List<CellDto>
)

internal data class CellDto(
    val dayNumber: Int,
    val filled: Boolean,
    val hasReward: Boolean,
    val rewardXp: Long,
)