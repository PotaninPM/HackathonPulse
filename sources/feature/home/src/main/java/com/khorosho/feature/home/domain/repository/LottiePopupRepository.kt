package com.khorosho.feature.home.domain.repository

import com.khorosho.feature.home.utils.LottiePopupModel

interface LottiePopupRepository {
    suspend fun getLottiePopup(): Result<LottiePopupModel>
}