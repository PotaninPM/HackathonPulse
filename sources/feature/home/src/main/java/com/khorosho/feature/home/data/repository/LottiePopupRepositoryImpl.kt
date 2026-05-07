package com.khorosho.feature.home.data.repository

import com.khorosho.feature.home.data.mappers.mapToLottieModel
import com.khorosho.feature.home.data.source.remote.lottie.LottieApi
import com.khorosho.feature.home.domain.repository.LottiePopupRepository
import com.khorosho.feature.home.utils.LottiePopupModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

internal class LottiePopupRepositoryImpl @Inject constructor(
    private val lottieApi: LottieApi,
) : LottiePopupRepository {
    override suspend fun getLottiePopup(): Result<LottiePopupModel> = runCatching {
        withContext(Dispatchers.IO) {
            lottieApi.getLottie().mapToLottieModel()
        }
    }
}