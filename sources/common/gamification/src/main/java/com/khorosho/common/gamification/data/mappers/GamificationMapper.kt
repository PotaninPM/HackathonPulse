package com.khorosho.common.gamification.data.mappers

import com.khorosho.common.gamification.data.source.remote.gamification.dto.XpNextPrizeResponseDto
import com.khorosho.common.gamification.utils.gamification.NextPrizeInfoModel

internal fun XpNextPrizeResponseDto.toNextPrizeInfoModel(): NextPrizeInfoModel =
    NextPrizeInfoModel(
        myXp = myXp,
        nextPrizeXp = nextPrizeXp,
        previousPrizeXp = previousPrizeXp,
        hasUncollectedPrizes = hasUncollectedPrizes
    )