package com.khorosho.common.feed.presentation.views

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khorosho.common.feed.presentation.views.common.FeedItemAuthorView
import com.khorosho.common.feed.presentation.views.common.FeedItemImagesPagerView
import com.khorosho.common.feed.presentation.views.common.FeedItemReactionsView
import com.khorosho.common.feed.presentation.views.common.FeedItemStockView
import com.khorosho.common.feed.presentation.views.common.FeedItemSummaryView
import com.khorosho.common.feed.presentation.views.common.FeedItemViewModel
import com.khorosho.common.feed.utils.feedcard.FeedCardModel
import com.khorosho.core.uikit.presentation.text.WowUiText

@Composable
fun FeedPostView(
    post: FeedCardModel.Post,
    showDislikes: Boolean = true,
    showSubscription: Boolean = true,
    onAuthorClick: () -> Unit = {},
    viewModel: FeedItemViewModel = hiltViewModel(
        key = post.id,
        creationCallback = { factory: FeedItemViewModel.Factory ->
            factory.create(
                post.id,
                post.author.id,
                post.likesCount,
                post.isSubscribed,
                post.reactionStatus,
            )
        }
    ),
) {
    val subscriptionState by viewModel.subscriptionState.collectAsStateWithLifecycle()
    val likesCount by viewModel.likesCount.collectAsStateWithLifecycle()
    val reactionType by viewModel.reactionType.collectAsStateWithLifecycle()

    var expanded by remember { mutableStateOf(false) }
    var showMoreVisible by remember { mutableStateOf(false) }

    Column(
        Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            ) { expanded = !expanded }
            .background(MaterialTheme.colorScheme.surface),
    ) {
        Spacer(Modifier.height(16.dp))

        FeedItemAuthorView(
            post.author,
            false,
            subscriptionState,
            showSubscription,
            onAuthorClick,
            viewModel::changeSubscriptionState,
        )

        Spacer(Modifier.height(16.dp))

        post.text?.let {
            WowUiText(
                text = post.text,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .animateContentSize()
                    .fillMaxWidth()
                    .heightIn(max = if (!expanded) 100.dp else Dp.Unspecified),
                onOverflow = { showMoreVisible = true },
            )
        }

        if (showMoreVisible && !expanded) {
            Spacer(Modifier.height(4.dp))

            WowUiText(
                text = stringResource(com.khorosho.common.feed.R.string.feed_article_show_more),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }

        Spacer(Modifier.height(16.dp))

        FeedItemSummaryView(viewModel)

        post.images?.let {
            if (post.images.isNotEmpty()) {
                Spacer(Modifier.height(16.dp))

                FeedItemImagesPagerView(post.images)
            }
        }

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            FeedItemReactionsView(
                likesCount = likesCount,
                currentReaction = reactionType,
                onReaction = viewModel::changeReaction,
                showDislikes = showDislikes,
            )

            Spacer(Modifier.width(16.dp))

            post.stock?.let {
                FeedItemStockView(it)
            }
        }

        Spacer(Modifier.height(16.dp))
    }
}