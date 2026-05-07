package com.khorosho.common.gamification.utils.gamification

data class XpTask(
    val id: String,
    val isDone: Boolean,
    val description: String,
    val rewardXp: Int,
    val isCountable: Boolean,
    val currentStatus: Int,
    val maxStatus: Int
)

data class XpPrize(
    val id: String,
    val prizeUrl: String,
    val description: String,
    val name: String,
    val xpNeeded: Int,
    val isCollected: Boolean
)

data class XpPrizesInfo(
    val myXp: Int,
    val prizes: List<XpPrize>
)

data class NextXpPrizeInfo(
    val myXp: Int,
    val nextPrizeXp: Int?,
    val previousPrizeXp: Int?,
    val hasUncollectedPrizes: Boolean
)
