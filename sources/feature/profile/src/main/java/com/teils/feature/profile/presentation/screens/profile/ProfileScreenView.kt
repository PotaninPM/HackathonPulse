package com.teils.feature.profile.presentation.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khorosho.core.uikit.presentation.layouts.WowUiShrinkingHeaderScreenLayout
import com.khorosho.core.uikit.presentation.views.DefaultErrorView
import com.teils.feature.profile.presentation.screens.profile.views.content.ProfileContentPagerView
import com.teils.feature.profile.presentation.screens.profile.views.header.ProfileHeaderView

@Composable
internal fun ProfileScreenView(
    navigateToDebugMenu: () -> Unit,
    navigateToXpGameScreen: () -> Unit,
    navigateToAuthorDetails: (authorId: String) -> Unit,
    navigateBack: () -> Unit,
    logOut: () -> Unit,
    viewModel: ProfileScreenViewModel = hiltViewModel()
) {
    val user by viewModel.user.collectAsStateWithLifecycle()
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()
    val screenState by viewModel.screenState.collectAsStateWithLifecycle()

    val pagerState = rememberPagerState(pageCount = { ProfilePagerTab.entries.size })

    LaunchedEffect(pagerState.currentPage) {
        viewModel.changeTab(ProfilePagerTab.entries[pagerState.currentPage])
    }

    LaunchedEffect(Unit) {
        viewModel.loadProfileData()
    }

    WowUiShrinkingHeaderScreenLayout(
        header = { shrinked ->
            ProfileHeaderView(
                user = user,
                selectedTab = selectedTab,
                changeTab = viewModel::changeTab,
                pagerState = pagerState,
                shrinked = shrinked,
                navigateToDebugMenu = navigateToDebugMenu,
                navigateBack = navigateBack,
                navigateToXpGameScreen = navigateToXpGameScreen,
                logOut = {
                    viewModel.logOut()
                    logOut()
                }
            )
        },
        content = { lazyListState, paddingTop, scrollEnabled ->
            if (screenState.isError && userProfile == null) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    DefaultErrorView(
                        onRetry = viewModel::retry,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            } else {
                ProfileContentPagerView(
                    profile = userProfile,
                    toggleSubscription = viewModel::toggleSubscription,
                    navigateToAuthorDetails = navigateToAuthorDetails,
                    lazyListState = lazyListState,
                    paddingTop = paddingTop,
                    scrollEnabled = scrollEnabled,
                    pagerState = pagerState,
                )
            }
        },
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    )
}

