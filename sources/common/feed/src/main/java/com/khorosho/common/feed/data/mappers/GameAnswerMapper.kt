package com.khorosho.common.feed.data.mappers

import com.khorosho.common.feed.data.source.remote.games.dto.GameAnswerResponseDto
import com.khorosho.common.feed.utils.game.GameAnswerResult

internal fun GameAnswerResponseDto.toDomain() = GameAnswerResult(
    xpEarned = xpEarned,
    prizeGet = prizeGet,
    correct = correct
)
