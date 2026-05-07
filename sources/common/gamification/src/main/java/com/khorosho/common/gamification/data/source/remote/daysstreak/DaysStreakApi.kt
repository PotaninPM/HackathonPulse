package com.khorosho.common.gamification.data.source.remote.daysstreak

import com.khorosho.common.gamification.data.source.remote.daysstreak.dto.DaysStreakResponseDto
import retrofit2.http.POST

internal interface DaysStreakApi {

    @POST("streak/check-in")
    suspend fun checkIn(): DaysStreakResponseDto
}
