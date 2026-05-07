package com.khorosho.common.feed.presentation.views.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.khorosho.common.feed.R
import com.khorosho.common.feed.utils.feedcard.ReactionType
import com.khorosho.core.uikit.presentation.text.WowUiText

@Composable
fun FeedItemReactionsView(
    likesCount: Int,
    currentReaction: ReactionType?,
    onReaction: (ReactionType) -> Unit,
    modifier: Modifier = Modifier,
    showDislikes: Boolean = true,
) {
    Row(
        modifier.padding(horizontal = 24.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(R.drawable.like),
            contentDescription = null,
            modifier = Modifier
                .size(20.dp)
                .clickable { onReaction(ReactionType.LIKE) },
            tint = MaterialTheme.colorScheme.onSurface.copy(
                when (currentReaction) {
                    ReactionType.LIKE -> 1f
                    else -> 0.5f
                }
            ),
        )

        Spacer(Modifier.width(8.dp))

        WowUiText(
            text = likesCount.toString(),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface.copy(
                when (currentReaction) {
                    ReactionType.LIKE -> 1f
                    else -> 0.5f
                }
            ),
            modifier = Modifier.clickable { onReaction(ReactionType.LIKE) }
        )

        if (showDislikes) {
            Spacer(Modifier.width(16.dp))

            Icon(
                painter = painterResource(R.drawable.dislike),
                contentDescription = null,
                modifier = Modifier
                    .size(20.dp)
                    .clickable { onReaction(ReactionType.DISLIKE) },
                tint = MaterialTheme.colorScheme.onSurface.copy(
                    when (currentReaction) {
                        ReactionType.DISLIKE -> 1f
                        else -> 0.5f
                    }
                ),
            )
        }
    }
}