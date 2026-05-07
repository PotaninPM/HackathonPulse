package com.khorosho.feature.home.presentation.screens.gamification.state

import com.khorosho.common.gamification.utils.gamification.XpPrize
import com.khorosho.common.gamification.utils.gamification.XpTask

internal sealed interface XpGamificationUiState {
    data object Loading : XpGamificationUiState
    data class Error(val error: Throwable) : XpGamificationUiState
    data class Content(
        val myXp: Int,
        val tasks: List<XpTask>,
        val prizes: List<XpPrize>
    ) : XpGamificationUiState
}
