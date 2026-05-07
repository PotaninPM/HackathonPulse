package com.khorosho.common.gamification.data.repositories

import com.khorosho.common.auth.domain.repository.AuthRepository
import com.khorosho.common.gamification.data.mappers.mapToDaysStreakModel
import com.khorosho.common.gamification.data.mappers.toDomain
import com.khorosho.common.gamification.data.mappers.toNextPrizeInfoModel
import com.khorosho.common.gamification.data.source.remote.daysstreak.DaysStreakApi
import com.khorosho.common.gamification.data.source.remote.gamification.GamificationApi
import com.khorosho.common.gamification.domain.repositories.GamificationRepository
import com.khorosho.common.gamification.utils.daysstreak.DayStreakCellModel
import com.khorosho.common.gamification.utils.gamification.NextPrizeInfoModel
import com.khorosho.common.gamification.utils.gamification.NextXpPrizeInfo
import com.khorosho.common.gamification.utils.gamification.XpPrizesInfo
import com.khorosho.common.gamification.utils.gamification.XpTask
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

internal class GamificationRepositoryImpl(
    private val authRepository: AuthRepository,
    private val gamificationApi: GamificationApi,
    private val daysStreakApi: DaysStreakApi,
) : GamificationRepository {

    override suspend fun getNextPrizeInfo(): Result<NextPrizeInfoModel> = runCatching {
        withContext(Dispatchers.IO) {
            requireNotNull(authRepository.getAccessToken())
            gamificationApi.getNextPrizeInfo().toNextPrizeInfoModel()
        }
    }

    override suspend fun getDaysStreakInfo(): Result<List<DayStreakCellModel>> = runCatching {
        withContext(Dispatchers.IO) {
            requireNotNull(authRepository.getAccessToken())
            daysStreakApi.checkIn().preview.cells.map { it.mapToDaysStreakModel() }
        }
    }

    override suspend fun getXpTasks(): Result<List<XpTask>> = runCatching {
        withContext(Dispatchers.IO) {
            requireNotNull(authRepository.getAccessToken())
            gamificationApi.getXpTasks().map { it.toDomain() }
        }
    }

    override suspend fun getXpPrizes(): Result<XpPrizesInfo> = runCatching {
        withContext(Dispatchers.IO) {
            requireNotNull(authRepository.getAccessToken())
            gamificationApi.getXpPrizes().toDomain()
        }
    }

    override suspend fun getNextXpPrize(): Result<NextXpPrizeInfo> = runCatching {
        withContext(Dispatchers.IO) {
            requireNotNull(authRepository.getAccessToken())
            gamificationApi.getNextXpPrize().toDomain()
        }
    }

    override suspend fun completeXpTask(taskId: String): Result<Int> = runCatching {
        withContext(Dispatchers.IO) {
            requireNotNull(authRepository.getAccessToken())
            gamificationApi.completeXpTask(taskId).myXp
        }
    }

    override suspend fun claimXpPrize(prizeId: String): Result<Boolean> = runCatching {
        withContext(Dispatchers.IO) {
            requireNotNull(authRepository.getAccessToken())
            gamificationApi.claimXpPrize(prizeId).success
        }
    }
}
