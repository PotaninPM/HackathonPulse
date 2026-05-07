package com.khorosho.common.gamification.data.source.remote.gamification.dto

internal data class XpNextPrizeResponseDto(
    val myXp: Long,
    val nextPrizeXp: Long,
    val previousPrizeXp: Long,
    val hasUncollectedPrizes: Boolean,
)