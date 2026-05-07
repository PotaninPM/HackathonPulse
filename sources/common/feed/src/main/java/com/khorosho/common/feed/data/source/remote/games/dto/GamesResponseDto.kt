package com.khorosho.common.feed.data.source.remote.games.dto

import kotlinx.serialization.Serializable

@Serializable
data class GameOptionDto(
    val id: Int,
    val text: String,
    val buttonColor: String
)

@Serializable
data class GameDto(
    val id: String,
    val gameType: String,
    val image: String,
    val questionText: String,
    val options: List<GameOptionDto>,
    val correctAnswerId: Int,
    val explanation: String?,
    val explanationImages: List<String>? = null
)

@Serializable
data class GamesResponseDto(
    val content: List<GameDto>,
)
