package com.khorosho.common.gamification.utils.gamification

data class NextPrizeInfoModel(
    val myXp: Long,
    val nextPrizeXp: Long,
    val previousPrizeXp: Long,
    val hasUncollectedPrizes: Boolean,
)