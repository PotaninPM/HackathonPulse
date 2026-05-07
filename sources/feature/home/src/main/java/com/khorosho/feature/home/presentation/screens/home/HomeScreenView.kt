package com.khorosho.feature.home.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khorosho.core.uikit.presentation.layouts.WowUiShrinkingHeaderScreenLayout
import com.khorosho.feature.home.presentation.screens.home.views.content.HomeFeedContent
import com.khorosho.feature.home.presentation.screens.home.views.header.HomeHeaderView
import com.khorosho.feature.home.presentation.views.lottiepopup.LottiePopup

@Composable
internal fun HomeScreenView(
    navigateToProfileScreen: () -> Unit,
    navigateToXpGameScreen: () -> Unit,
    navigateToAuthorDetails: (authorId: String) -> Unit,
    viewModel: HomeScreenViewModel = hiltViewModel(),
) {
    val feedUiState by viewModel.feedUiState.collectAsStateWithLifecycle()
    val lottiePopup by viewModel.lottiePopup.collectAsStateWithLifecycle()
    val showLottiePopup by viewModel.showLottiePopup.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.gamificationUpdate()
    }

    Box {
        WowUiShrinkingHeaderScreenLayout(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            header = { shrinked ->
                HomeHeaderView(
                    shrinked,
                    lottiePopup != null,
                    navigateToProfileScreen,
                    navigateToXpGameScreen,
                    viewModel
                )
            },
            content = { lazyListState, paddingTop, scrollEnabled ->
                HomeFeedContent(
                    feedUiState = feedUiState,
                    onLoadNextPage = { viewModel.loadNextPage() },
                    onRetryFeed = viewModel::retryFeed,
                    onLoadNextGamesPage = { feedCardId ->
                        viewModel.loadNextGamesPage(feedCardId)
                    },
                    onGameAnswered = { gameId, feedCardId, answerId ->
                        viewModel.onGameAnswered(gameId, feedCardId, answerId)
                    },
                    navigateToAuthorDetails = navigateToAuthorDetails,
                    lazyListState = lazyListState,
                    scrollEnabled = scrollEnabled,
                    topPaddingPx = paddingTop,
                )
            },
        )

        LottiePopup(lottiePopup, showLottiePopup, viewModel::hideLottie)
    }
}
