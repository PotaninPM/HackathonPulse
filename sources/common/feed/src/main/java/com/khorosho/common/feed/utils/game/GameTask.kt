package com.khorosho.common.feed.utils.game

data class GameOption(
    val id: Int,
    val text: String,
    val buttonColor: String
)

data class GameTask(
    val id: String,
    val gameType: String,
    val image: String,
    val questionText: String,
    val options: List<GameOption>,
    val correctAnswerId: Int,
    val explanation: String?,
    val explanationImages: List<String>? = null,
    val answerResult: GameAnswerResult? = null
)
