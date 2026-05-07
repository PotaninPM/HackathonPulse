package com.khorosho.common.feed.presentation.views.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khorosho.common.feed.domain.repository.FeedRepository
import com.khorosho.common.feed.utils.feedcard.ReactionType
import com.khorosho.common.feed.utils.summary.SummaryLoadingStatus
import com.khorosho.core.vibration.presentation.WowUiVibrator
import com.khorosho.core.vibration.presentation.WowUiVibratorMode
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = FeedItemViewModel.Factory::class)
class FeedItemViewModel @AssistedInject constructor(
    @Assisted("contentId") private val contentId: String,
    @Assisted("authorId") private val authorId: String,
    @Assisted private val initialSubscriptionState: Boolean,
    @Assisted private val initialLikesCount: Int,
    @Assisted private val initialReactionType: ReactionType?,
    private val feedRepository: FeedRepository,
    private val wowUiVibrator: WowUiVibrator,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(
            @Assisted("contentId") contentId: String,
            @Assisted("authorId") authorId: String,
            likesCount: Int,
            initialSubscriptionState: Boolean,
            reactionType: ReactionType?,
        ): FeedItemViewModel
    }

    private val _subscriptionState = MutableStateFlow(initialSubscriptionState)
    val subscriptionState: StateFlow<Boolean> = _subscriptionState

    private val _summary = MutableStateFlow<String?>(null)
    val summary: StateFlow<String?> = _summary

    private val _summaryLoadingStatus = MutableStateFlow(SummaryLoadingStatus.NONE)
    val summaryLoadingStatus: StateFlow<SummaryLoadingStatus> = _summaryLoadingStatus

    private val _likesCount = MutableStateFlow(initialLikesCount)
    val likesCount: StateFlow<Int> = _likesCount

    private val _reactionType = MutableStateFlow(initialReactionType)
    val reactionType: StateFlow<ReactionType?> = _reactionType

    fun changeReaction(newReactionType: ReactionType) = viewModelScope.launch {
        if (newReactionType == reactionType.value) {
            _reactionType.value = null
            feedRepository.deleteReaction(contentId)
            return@launch
        }

        if (reactionType.value == ReactionType.LIKE)
            _likesCount.value = likesCount.value - 1
        if (newReactionType == ReactionType.LIKE)
            _likesCount.value = likesCount.value + 1

        async { feedRepository.sendReaction(contentId, newReactionType) }

        _reactionType.value = newReactionType

        wowUiVibrator.vibrate(WowUiVibratorMode.LIGHT_CLICK)
    }

    fun changeSubscriptionState() = viewModelScope.launch {
        async {
            if (subscriptionState.value) feedRepository.subscribe(authorId)
            else feedRepository.unsubscribe(authorId)
        }
        _subscriptionState.update { !subscriptionState.value }

        wowUiVibrator.vibrate(WowUiVibratorMode.DOUBLE_CLICK)
    }

    fun createSummary() = viewModelScope.launch {
        _summaryLoadingStatus.value = SummaryLoadingStatus.LOADING

        feedRepository.getSummary(contentId)
            .onSuccess {
                _summaryLoadingStatus.value = SummaryLoadingStatus.READY
                _summary.value = it
            }.onFailure {
                _summaryLoadingStatus.value = SummaryLoadingStatus.ERROR
            }
    }
}