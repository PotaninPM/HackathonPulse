package com.teils.author.details.presentation.screens.authordetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khorosho.core.uikit.presentation.layouts.WowUiShrinkingHeaderScreenLayout
import com.khorosho.core.uikit.presentation.views.DefaultErrorView
import com.teils.author.details.presentation.screens.authordetails.views.content.AuthorDetailsContentView
import com.teils.author.details.presentation.screens.authordetails.views.header.AuthorDetailsHeaderView

@Composable
internal fun AuthorDetailsScreenView(
    authorId: String,
    navigateBack: () -> Unit,
    viewModel: AuthorDetailsScreenViewModel = hiltViewModel(
        key = authorId,
        creationCallback = { factory: AuthorDetailsScreenViewModel.Factory ->
            factory.create(authorId)
        }
    ),
) {
    val authorInfo by viewModel.authorInfo.collectAsStateWithLifecycle()
    val screenState by viewModel.screenState.collectAsStateWithLifecycle()

    WowUiShrinkingHeaderScreenLayout(
        header = { shrinked ->
            AuthorDetailsHeaderView(
                isSubscribed = authorInfo?.isSubscribed,
                userInfo = authorInfo?.user,
                shrinked = shrinked,
                navigateBack = navigateBack,
                toggleSubscription = viewModel::toggleSubscription
            )
        },
        content = { lazyListState, paddingTop, scrollEnabled ->
            if (screenState.isError && authorInfo == null) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    DefaultErrorView(
                        onRetry = viewModel::retry,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            } else {
                AuthorDetailsContentView(
                    posts = authorInfo?.posts,
                    lazyListState = lazyListState,
                    paddingTop = paddingTop,
                    scrollEnabled = scrollEnabled,
                )
            }
        },
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    )
}
