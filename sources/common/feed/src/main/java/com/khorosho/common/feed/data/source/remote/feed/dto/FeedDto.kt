package com.khorosho.common.feed.data.source.remote.feed.dto

import com.google.gson.annotations.SerializedName

data class FeedResponseDto(
    val content: List<FeedCardDto>,
    val page: Int,
    val size: Int,
    val totalPages: Int,
    val totalElements: Int,
    val hasNext: Boolean,
)

data class FeedCardDto(
    val type: String,
    val id: String?,
    val author: AuthorDto?,
    val isSubscribed: Boolean?,
    val text: String?,
    val images: List<String>?,
    val stock: StockDto?,
    val likesCount: Int?,
    val reactionStatus: String?,
    val gameType: String?,
    val imageUrl: String?,
    val questionText: String?,
    val correctAnswer: String?,
    val explanation: String?,
    val stocks: List<StockDto>?,
)

data class AuthorDto(
    val id: String,
    val nickname: String,
    @SerializedName("avatarUrl")
    val avatarUrl: String?,
)

data class StockDto(
    val ticker: String,
    val name: String,
    val logoUrl: String,
    val amount: Double,
)
