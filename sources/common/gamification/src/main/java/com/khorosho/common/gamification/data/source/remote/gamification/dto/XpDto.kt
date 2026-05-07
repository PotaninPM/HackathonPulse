package com.khorosho.common.gamification.data.source.remote.gamification.dto

import com.google.gson.annotations.SerializedName

internal data class XpTaskDto(
    @SerializedName("id") val id: String,
    @SerializedName("isDone") val isDone: Boolean,
    @SerializedName("description") val description: String,
    @SerializedName("rewardXp") val rewardXp: Int,
    @SerializedName("isCountable") val isCountable: Boolean,
    @SerializedName("currentStatus") val currentStatus: Int,
    @SerializedName("maxStatus") val maxStatus: Int
)

internal data class XpPrizeDto(
    @SerializedName("id") val id: String,
    @SerializedName("prizeUrl") val prizeUrl: String,
    @SerializedName("name") val name: String,
    @SerializedName("description") val description: String,
    @SerializedName("xpNeeded") val xpNeeded: Int,
    @SerializedName("isCollected") val isCollected: Boolean
)

internal data class XpPrizesResponseDto(
    @SerializedName("myXp") val myXp: Int,
    @SerializedName("prizes") val prizes: List<XpPrizeDto>
)

internal data class NextXpPrizeResponseDto(
    @SerializedName("myXp") val myXp: Int,
    @SerializedName("nextPrizeXp") val nextPrizeXp: Int?,
    @SerializedName("previousPrizeXp") val previousPrizeXp: Int?,
    @SerializedName("hasUncollectedPrizes") val hasUncollectedPrizes: Boolean
)

internal data class CompleteXpTaskResponseDto(
    @SerializedName("myXp") val myXp: Int
)

internal data class ClaimXpPrizeResponseDto(
    @SerializedName("success") val success: Boolean
)
