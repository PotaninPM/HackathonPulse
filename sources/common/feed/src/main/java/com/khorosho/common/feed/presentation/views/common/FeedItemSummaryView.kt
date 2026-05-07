package com.khorosho.common.feed.presentation.views.common

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khorosho.common.feed.R
import com.khorosho.common.feed.utils.summary.SummaryLoadingStatus
import com.khorosho.core.uikit.presentation.modifier.shimmer
import com.khorosho.core.uikit.presentation.text.WowUiText

@Composable
internal fun FeedItemSummaryView(viewModel: FeedItemViewModel) {
    val summary by viewModel.summary.collectAsStateWithLifecycle()
    val summaryLoadingStatus by viewModel.summaryLoadingStatus.collectAsStateWithLifecycle()

    Box(
        Modifier
            .fillMaxWidth()
            .animateContentSize()
    ) {
        when (summaryLoadingStatus) {
            SummaryLoadingStatus.NONE -> Preview(viewModel)
            SummaryLoadingStatus.LOADING -> Shimmer()
            SummaryLoadingStatus.READY -> Summary(summary)
            SummaryLoadingStatus.ERROR -> Error()
        }
    }
}

@Composable
private fun Preview(viewModel: FeedItemViewModel) {
    Row(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .clip(CircleShape)
            .clickable(onClick = viewModel::createSummary)
            .background(
                MaterialTheme.colorScheme.secondary.copy(0.3f)
            )
            .padding(vertical = 6.dp, horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(R.drawable.ai),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.size(20.dp)
        )

        Spacer(Modifier.width(8.dp))

        WowUiText(
            text = stringResource(R.string.feed_item_summary_title),
            color = MaterialTheme.colorScheme.onSecondary,
            style = MaterialTheme.typography.bodySmall,
        )
    }
}

@Composable
private fun Shimmer() {
    Column(
        Modifier
            .fillMaxWidth()
            .animateContentSize()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.secondary.copy(0.1f))
            .padding(16.dp)
    ) {
        AiBadge()

        Spacer(Modifier.height(12.dp))

        Spacer(
            Modifier
                .height(16.dp)
                .fillMaxWidth()
                .clip(CircleShape)
                .shimmer()
        )

        Spacer(Modifier.height(4.dp))

        Spacer(
            Modifier
                .height(16.dp)
                .fillMaxWidth()
                .clip(CircleShape)
                .shimmer()
        )

        Spacer(Modifier.height(4.dp))

        Spacer(
            Modifier
                .height(16.dp)
                .width(200.dp)
                .clip(CircleShape)
                .shimmer()
        )
    }
}

@Composable
private fun Summary(summary: String?) {
    Column(
        Modifier
            .fillMaxWidth()
            .animateContentSize()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.secondary.copy(0.1f))
            .padding(16.dp)
    ) {
        AiBadge()

        Spacer(Modifier.height(12.dp))

        summary?.let {
            WowUiText(
                text = it,
                color = MaterialTheme.colorScheme.onSecondary,
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}

@Composable
private fun AiBadge() {
    Row(
        modifier = Modifier
            .clip(CircleShape)
            .background(
                MaterialTheme.colorScheme.secondary.copy(0.3f)
            )
            .padding(vertical = 6.dp, horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(R.drawable.ai),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.size(20.dp)
        )

        Spacer(Modifier.width(8.dp))

        WowUiText(
            text = stringResource(R.string.feed_item_summary_ai_badge),
            color = MaterialTheme.colorScheme.onSecondary,
            style = MaterialTheme.typography.bodySmall,
        )
    }
}

@Composable
private fun Error() {
    WowUiText(
        text = stringResource(R.string.feed_item_summary_error),
        color = MaterialTheme.colorScheme.onSurface,
        style = MaterialTheme.typography.bodySmall.copy(
            textDecoration = TextDecoration.Underline,
        ),
        modifier = Modifier.padding(horizontal = 16.dp)
    )
}