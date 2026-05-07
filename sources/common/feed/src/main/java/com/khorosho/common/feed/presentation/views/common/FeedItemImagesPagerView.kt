package com.khorosho.common.feed.presentation.views.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.khorosho.common.feed.R
import com.khorosho.core.uikit.presentation.modifier.shimmer
import com.khorosho.core.uikit.presentation.text.WowUiText

@Composable
internal fun FeedItemImagesPagerView(images: List<String>) {
    val imagesPagerState = rememberPagerState(pageCount = { images.size })

    Box {
        HorizontalPager(
            state = imagesPagerState,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
                .height(280.dp)
                .clip(RoundedCornerShape(16.dp))
                .shimmer(),
        ) {
            AsyncImage(
                model = images[it],
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
        }

        if (imagesPagerState.pageCount > 1) {
            StepIndicator(imagesPagerState.currentPage + 1, imagesPagerState.pageCount)
        }
    }
}

@Composable
private fun BoxScope.StepIndicator(currentStep: Int, totalSteps: Int) {
    WowUiText(
        text = stringResource(
            R.string.feed_item_images_list_steps_counter,
            currentStep,
            totalSteps,
        ),
        style = MaterialTheme.typography.bodySmall,
        modifier = Modifier
            .align(Alignment.BottomEnd)
            .padding(vertical = 16.dp, horizontal = 32.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surface.copy(0.8f))
            .padding(horizontal = 12.dp, vertical = 4.dp),
    )
}