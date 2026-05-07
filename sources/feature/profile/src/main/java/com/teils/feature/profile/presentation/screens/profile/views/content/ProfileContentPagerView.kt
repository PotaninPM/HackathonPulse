package com.teils.feature.profile.presentation.screens.profile.views.content

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.khorosho.common.feed.presentation.views.FeedArticleView
import com.khorosho.common.feed.presentation.views.FeedPostView
import com.khorosho.common.feed.utils.feedcard.FeedCardModel
import com.khorosho.common.user.utils.profile.UserProfileModel
import com.khorosho.core.uikit.presentation.modifier.shimmer
import com.khorosho.core.uikit.presentation.text.WowUiText
import com.khorosho.feature.profile.R
import com.teils.feature.profile.presentation.screens.profile.ProfilePagerTab

@Composable
internal fun ProfileContentPagerView(
    profile: UserProfileModel?,
    toggleSubscription: (authorId: String) -> Unit,
    navigateToAuthorDetails: (authorId: String) -> Unit,
    lazyListState: LazyListState,
    paddingTop: Int,
    scrollEnabled: Boolean,
    pagerState: PagerState,
) {
    HorizontalPager(
        state = pagerState,
    ) {
        LazyColumn(
            state = lazyListState,
            modifier = Modifier.fillMaxSize(),
            userScrollEnabled = scrollEnabled,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            item {
                Spacer(Modifier.height(with(LocalDensity.current) { paddingTop.toDp() }))
            }

            if (ProfilePagerTab.entries[it] == ProfilePagerTab.LIKES) {
                profile?.likedContent?.let { likedContent ->
                    items(likedContent) { item ->
                        when (item) {
                            is FeedCardModel.Article -> FeedArticleView(
                                post = item,
                                showDislikes = false,
                                showSubscription = false,
                                onAuthorClick = { navigateToAuthorDetails(item.id) },
                            )

                            is FeedCardModel.Post -> FeedPostView(
                                post = item,
                                showDislikes = false,
                                showSubscription = false,
                                onAuthorClick = { navigateToAuthorDetails(item.id) },
                            )

                            else -> {}
                        }
                    }

                    if (likedContent.isEmpty()) {
                        item {
                            WowUiText(
                                text = stringResource(R.string.profile_empty_list),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 32.dp, vertical = 64.dp),
                            )
                        }
                    }
                } ?: likedContentShimmer()
            } else {
                profile?.subscriptions?.let { subscriptions ->
                    items(subscriptions) { item ->
                        ProfileSubscriptionView(
                            nickname = item.nickname,
                            avatarUrl = item.avatarUrl,
                            subscribed = item.active,
                            onClick = { navigateToAuthorDetails(item.id) },
                            onSubscribeClick = { toggleSubscription(item.id) }
                        )
                    }

                    if (subscriptions.isEmpty()) {
                        item {
                            WowUiText(
                                text = stringResource(R.string.profile_empty_list),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 32.dp, vertical = 64.dp),
                            )
                        }
                    }
                } ?: subscriptionsShimmer()
            }

            item {
                Spacer(Modifier.navigationBarsPadding())
            }
        }
    }
}

private fun LazyListScope.likedContentShimmer() {
    items(5) {
        Spacer(
            Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
                .height(300.dp)
                .clip(RoundedCornerShape(24.dp))
                .shimmer()
        )
    }
}

private fun LazyListScope.subscriptionsShimmer() {
    items(10) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Spacer(
                Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .shimmer()
            )

            Spacer(Modifier.width(16.dp))

            Spacer(
                Modifier
                    .size(width = 100.dp, height = 20.dp)
                    .clip(CircleShape)
                    .shimmer()
            )

            Spacer(
                Modifier
                    .weight(1f)
                    .widthIn(16.dp)
            )

            Spacer(
                Modifier
                    .size(width = 60.dp, height = 32.dp)
                    .clip(CircleShape)
                    .shimmer()
            )
        }
    }
}