package com.khorosho.feature.home.presentation.screens.home.views.header

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khorosho.core.uikit.presentation.animations.WowUiMotions
import com.khorosho.feature.home.R
import com.khorosho.feature.home.presentation.screens.home.HomeScreenViewModel

@Composable
internal fun HomeHeaderView(
    shrinked: Boolean,
    lottieAvailable: Boolean,
    navigateToProfileScreen: () -> Unit,
    navigateToXpGameScreen: () -> Unit,
    viewModel: HomeScreenViewModel,
) {
    val userInfo by viewModel.userInfo.collectAsStateWithLifecycle()
    val lottiePopupLoading by viewModel.lottiePopupLoading.collectAsStateWithLifecycle()
    val nextPrizeInfo by viewModel.nextPrizeInfo.collectAsStateWithLifecycle()
    val daysStreak by viewModel.daysStreak.collectAsStateWithLifecycle()
    val currentNextPrizeInfo = nextPrizeInfo
    val currentDaysStreak = daysStreak

    val userInfoScale by animateFloatAsState(
        if (shrinked) 0.8f else 1f,
        WowUiMotions.TweenSlowFloat
    )

    val nextPrizeScale by animateFloatAsState(
        if (shrinked) 0f else 1f,
        WowUiMotions.TweenSlowFloat
    )

    Box {
        Image(
            painter = painterResource(R.drawable.feed_header),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp * nextPrizeScale),
            contentScale = ContentScale.FillWidth,
            alignment = Alignment.BottomCenter,
            alpha = nextPrizeScale,
            colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onBackground.copy(0.3f))
        )

        Column(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
                .background(
                    MaterialTheme.colorScheme.surface.copy(alpha = 1f - nextPrizeScale)
                )
                .statusBarsPadding()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(16.dp))

            if (userInfo != null) {
                UserInfoView(
                    userInfo!!,
                    lottieAvailable,
                    lottiePopupLoading,
                    userInfoScale,
                    navigateToProfileScreen,
                    viewModel::showLottie
                )
            } else {
                UserInfoShimmerView(userInfoScale)
            }

            Spacer(Modifier.height(16.dp))

            if (currentNextPrizeInfo != null && currentDaysStreak != null) {
                GamificationView(
                    nextPrizeInfoModel = currentNextPrizeInfo,
                    daysStreak = currentDaysStreak,
                    scale = nextPrizeScale,
                    navigateToXpGameScreen = navigateToXpGameScreen,
                )
            } else {
                GamificationShimmerView(nextPrizeScale)
            }

            Spacer(Modifier.height(16.dp * nextPrizeScale))
        }
    }
}