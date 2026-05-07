package com.khorosho.common.gamification.data.source.remote.gamification

import com.khorosho.common.gamification.data.source.remote.gamification.dto.ClaimXpPrizeResponseDto
import com.khorosho.common.gamification.data.source.remote.gamification.dto.CompleteXpTaskResponseDto
import com.khorosho.common.gamification.data.source.remote.gamification.dto.NextXpPrizeResponseDto
import com.khorosho.common.gamification.data.source.remote.gamification.dto.XpNextPrizeResponseDto
import com.khorosho.common.gamification.data.source.remote.gamification.dto.XpPrizesResponseDto
import com.khorosho.common.gamification.data.source.remote.gamification.dto.XpTaskDto
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

internal interface GamificationApi {

    @GET("xp/prizes/next")
    suspend fun getNextPrizeInfo(): XpNextPrizeResponseDto

    @GET("xp/tasks")
    suspend fun getXpTasks(): List<XpTaskDto>

    @GET("xp/prizes")
    suspend fun getXpPrizes(): XpPrizesResponseDto

    @GET("xp/prizes/next")
    suspend fun getNextXpPrize(): NextXpPrizeResponseDto

    @POST("xp/tasks/complete")
    suspend fun completeXpTask(
        @Query("taskId") taskId: String,
    ): CompleteXpTaskResponseDto

    @POST("xp/prizes/claim")
    suspend fun claimXpPrize(
        @Query("prizeId") prizeId: String,
    ): ClaimXpPrizeResponseDto
}
