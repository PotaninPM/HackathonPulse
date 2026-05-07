package com.khorosho.common.feed.presentation.views.common

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.khorosho.common.feed.R
import com.khorosho.common.feed.utils.feedcard.AuthorModel
import com.khorosho.core.uikit.presentation.buttons.WowUiTinyButton
import com.khorosho.core.uikit.presentation.text.WowUiText

@Composable
fun FeedItemAuthorView(
    author: AuthorModel,
    corporate: Boolean,
    subscribed: Boolean,
    showSubscription: Boolean,
    onClick: () -> Unit,
    onSubscribeClick: () -> Unit,
) {
    val subscribeButtonBackgroundColor = animateColorAsState(
        if (subscribed) MaterialTheme.colorScheme.surfaceVariant
        else MaterialTheme.colorScheme.primary,
    )

    val subscribeButtonContentColor = animateColorAsState(
        if (subscribed) MaterialTheme.colorScheme.onSurface
        else MaterialTheme.colorScheme.onPrimary,
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onClick,
                ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AsyncImage(
                model = author.avatarUrl,
                contentDescription = null,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
            )

            Spacer(Modifier.width(16.dp))

            WowUiText(
                text = author.nickname,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
            )

            if (corporate) {
                Spacer(Modifier.width(8.dp))

                Icon(
                    painter = painterResource(R.drawable.verified),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp),
                )
            }
        }

        if (showSubscription) {
            Spacer(Modifier.width(16.dp))

            WowUiTinyButton(
                text = stringResource(
                    if (subscribed) R.string.feed_subscribed else R.string.feed_subscribe
                ),
                onCLick = onSubscribeClick,
                containerColor = subscribeButtonBackgroundColor.value,
                contentColor = subscribeButtonContentColor.value,
                modifier = Modifier.animateContentSize()
            )
        }
    }
}