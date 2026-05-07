package com.khorosho.feature.home.presentation.screens.gamification.components.bottom

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.khorosho.common.gamification.utils.gamification.XpTask

@Composable
internal fun XpGamificationBottomView(
    tasks: List<XpTask>,
    completingTasks: Set<String>,
    onCompleteClick: (XpTask) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(tasks, key = { it.id }) { task ->
            XpTaskCardView(
                task = task,
                isLoading = completingTasks.contains(task.id),
                onCompleteClick = onCompleteClick
            )
        }

        item {
            Spacer(modifier = modifier.height(16.dp))
        }
    }
}
