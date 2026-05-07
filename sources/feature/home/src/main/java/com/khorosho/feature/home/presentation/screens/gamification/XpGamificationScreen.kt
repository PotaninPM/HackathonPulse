package com.khorosho.feature.home.presentation.screens.gamification

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khorosho.feature.home.R
import com.khorosho.feature.home.presentation.screens.gamification.components.bottom.XpGamificationBottomView
import com.khorosho.feature.home.presentation.screens.gamification.components.header.XpGamificationHeaderView
import com.khorosho.feature.home.presentation.screens.gamification.components.modal.WowUiImageModal
import com.khorosho.feature.home.presentation.screens.gamification.components.shimmer.XpGamificationShimmerScreen
import com.khorosho.feature.home.presentation.screens.gamification.state.XpGamificationUiState
import com.khorosho.feature.home.presentation.screens.gamification.viewModel.XpGamificationViewModel

@Composable
internal fun XpGamificationScreen(
    onBackClick: () -> Unit,
    viewModel: XpGamificationViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val prizeDialog by viewModel.prizeDialog.collectAsStateWithLifecycle()
    val completingTasks by viewModel.completingTasks.collectAsStateWithLifecycle()
    val claimingPrizes by viewModel.claimingPrizes.collectAsStateWithLifecycle()

    val colorList = if (isSystemInDarkTheme()) {
        listOf(Color(0xFF193767), Color(0xFF17396C))
    } else {
        listOf(Color(0xFF9BC1FF), Color(0xFFBED7FF))
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(colorList)
            )
    ) {
        when (val state = uiState) {
            is XpGamificationUiState.Loading -> {
                XpGamificationShimmerScreen(
                    onBack = onBackClick,
                    isError = false,
                    colorList = colorList
                )
            }

            is XpGamificationUiState.Content -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    XpGamificationHeaderView(
                        myXp = state.myXp,
                        prizes = state.prizes,
                        onClaimPrize = { viewModel.showPrizeDialog(it) },
                        onBack = {
                            onBackClick()
                        }
                    )

                    XpGamificationBottomView(
                        tasks = state.tasks,
                        completingTasks = completingTasks,
                        onCompleteClick = viewModel::completeTask,
                        modifier = Modifier.weight(1f)
                    )
                }

                prizeDialog?.let { prize ->
                    WowUiImageModal(
                        title = prize.name,
                        text = prize.description,
                        imageUrl = prize.prizeUrl,
                        isClaiming = claimingPrizes.contains(prize.id),
                        isEnabled = state.myXp >= prize.xpNeeded,
                        isPulseEnabled = state.myXp >= prize.xpNeeded,
                        confirmButtonText = if (state.myXp >= prize.xpNeeded) stringResource(R.string.get_prize) else stringResource(
                            R.string.need_some_xp, prize.xpNeeded
                        ),
                        denyButtonText = stringResource(R.string.close),
                        isCollected = prize.isCollected,
                        onConfirm = {
                            if (state.myXp >= prize.xpNeeded) {
                                viewModel.claimPrize(prize)
                            }
                        },
                        onDeny = { viewModel.hidePrizeDialog() }
                    )
                }
        }

            is XpGamificationUiState.Error -> {
                XpGamificationShimmerScreen(
                    onBack = onBackClick,
                    isError = true,
                    onRetry = { viewModel.loadGamificationData() },
                    colorList = colorList
                )
            }
        }
    }
}
