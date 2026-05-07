package com.teils.author.details.presentation.screens.authordetails.views.content

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.khorosho.common.feed.presentation.views.FeedArticleView
import com.khorosho.common.feed.presentation.views.FeedPostView
import com.khorosho.common.feed.utils.feedcard.FeedCardModel
import com.khorosho.core.uikit.presentation.modifier.shimmer

@Composable
internal fun AuthorDetailsContentView(
    posts: List<FeedCardModel>?,
    lazyListState: LazyListState,
    paddingTop: Int,
    scrollEnabled: Boolean,
) {
    LazyColumn(
        state = lazyListState,
        modifier = Modifier.fillMaxSize(),
        userScrollEnabled = scrollEnabled,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Spacer(Modifier.height(with(LocalDensity.current) { paddingTop.toDp() }))
        }

        posts?.let { posts ->
            items(posts) { item ->
                when (item) {
                    is FeedCardModel.Article -> FeedArticleView(
                        post = item,
                        showDislikes = false,
                        showSubscription = false,
                    )

                    is FeedCardModel.Post -> FeedPostView(
                        post = item,
                        showDislikes = false,
                        showSubscription = false,
                    )

                    else -> {}
                }
            }
        } ?: contentShimmer()

        item {
            Spacer(Modifier.navigationBarsPadding())
        }
    }
}

private fun LazyListScope.contentShimmer() {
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
