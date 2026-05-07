package com.khorosho.common.gamification.domain.repositories

import com.khorosho.common.gamification.utils.daysstreak.DayStreakCellModel
import com.khorosho.common.gamification.utils.gamification.NextPrizeInfoModel
import com.khorosho.common.gamification.utils.gamification.NextXpPrizeInfo
import com.khorosho.common.gamification.utils.gamification.XpPrizesInfo
import com.khorosho.common.gamification.utils.gamification.XpTask

interface GamificationRepository {
    suspend fun getNextPrizeInfo(): Result<NextPrizeInfoModel>
    suspend fun getDaysStreakInfo(): Result<List<DayStreakCellModel>>
    suspend fun getXpTasks(): Result<List<XpTask>>
    suspend fun getXpPrizes(): Result<XpPrizesInfo>
    suspend fun getNextXpPrize(): Result<NextXpPrizeInfo>
    suspend fun completeXpTask(taskId: String): Result<Int>
    suspend fun claimXpPrize(prizeId: String): Result<Boolean>
}
