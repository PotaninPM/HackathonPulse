package com.khorosho.common.feed.data.mappers

import com.khorosho.common.feed.data.source.remote.games.dto.GameDto
import com.khorosho.common.feed.data.source.remote.games.dto.GameOptionDto
import com.khorosho.common.feed.data.source.remote.games.dto.GamesResponseDto
import com.khorosho.common.feed.utils.game.GameOption
import com.khorosho.common.feed.utils.game.GameTask
import com.khorosho.common.feed.utils.pagination.GamesPage

internal fun GamesResponseDto.toGamesPage() = GamesPage(
    content = content.map { it.toGameTask() },
)

internal fun GameDto.toGameTask() = GameTask(
    id = id,
    gameType = gameType,
    image = image,
    questionText = questionText,
    options = options.map { it.toGameOption() },
    correctAnswerId = correctAnswerId,
    explanation = explanation,
    explanationImages = explanationImages
)

internal fun GameOptionDto.toGameOption() = GameOption(
    id = id,
    text = text,
    buttonColor = buttonColor
)
