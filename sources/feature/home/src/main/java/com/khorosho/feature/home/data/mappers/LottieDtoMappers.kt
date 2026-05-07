package com.khorosho.feature.home.data.mappers

import com.khorosho.feature.home.data.source.remote.lottie.dto.LottieDto
import com.khorosho.feature.home.utils.LottiePopupModel

internal fun LottieDto.mapToLottieModel() = LottiePopupModel(
    title = title,
    text = text,
    lottieUrl = lottieUrl,
    linkText = linkText,
    linkUrl = linkUrl,
)