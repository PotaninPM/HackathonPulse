package com.khorosho.feature.home.presentation.screens.gamification.components.header

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.khorosho.common.gamification.utils.gamification.XpPrize

@Composable
internal fun XpGamificationHeaderView(
    myXp: Int,
    prizes: List<XpPrize>,
    onClaimPrize: (XpPrize) -> Unit,
    onBack: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            PrizeSliderView(
                myXp = myXp,
                prizes = prizes,
                onClaimPrize = onClaimPrize,
                onBack = {
                    onBack()
                }
            )
        }
    }
}