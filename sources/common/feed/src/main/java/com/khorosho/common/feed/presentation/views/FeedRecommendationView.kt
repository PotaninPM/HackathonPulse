package com.khorosho.common.feed.presentation.views

import androidx.browser.customtabs.CustomTabsIntent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import coil3.compose.AsyncImage
import com.khorosho.common.feed.R
import com.khorosho.common.feed.utils.feedcard.FeedCardModel
import com.khorosho.common.feed.utils.feedcard.StockModel
import com.khorosho.core.uikit.presentation.text.WowUiText

@Composable
fun FeedRecommendationView(post: FeedCardModel.Recommendation) {
    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surface),
    ) {
        Spacer(Modifier.height(16.dp))

        WowUiText(
            text = stringResource(R.string.feed_recommendations_title),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 16.dp),
        )

        Spacer(Modifier.height(16.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(post.stocks) {
                RecommendationListItemView(it)
            }
        }

        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun RecommendationListItemView(recommendation: StockModel) {
    val context = LocalContext.current

    Column(
        Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .clickable {
                val url = "https://www.tradingview.com/symbols/MOEX-${recommendation.ticker}/"
                val customTabsIntent = CustomTabsIntent.Builder()
                    .setShowTitle(true)
                    .build()
                customTabsIntent.launchUrl(context, url.toUri())
            }
            .widthIn(min = 140.dp)
            .padding(16.dp)
    ) {
        AsyncImage(
            model = recommendation.logoUrl,
            contentDescription = null,
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape),
            contentScale = ContentScale.FillBounds,
        )

        Spacer(Modifier.height(16.dp))

        WowUiText(
            text = recommendation.ticker,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
        )

        Spacer(Modifier.height(2.dp))

        WowUiText(
            text = recommendation.name,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
        )
    }
}