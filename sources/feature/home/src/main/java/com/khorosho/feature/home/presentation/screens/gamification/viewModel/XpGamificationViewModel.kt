package com.khorosho.feature.home.presentation.screens.gamification.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khorosho.common.gamification.domain.repositories.GamificationRepository
import com.khorosho.common.gamification.utils.gamification.XpPrize
import com.khorosho.common.gamification.utils.gamification.XpTask
import com.khorosho.core.vibration.presentation.WowUiVibrator
import com.khorosho.core.vibration.presentation.WowUiVibratorMode
import com.khorosho.feature.home.presentation.screens.gamification.state.XpGamificationUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class XpGamificationViewModel @Inject constructor(
    private val gamificationRepository: GamificationRepository,
    private val wowUiVibrator: WowUiVibrator
) : ViewModel() {

    private val _uiState = MutableStateFlow<XpGamificationUiState>(XpGamificationUiState.Loading)
    val uiState: StateFlow<XpGamificationUiState> = _uiState

    private val _prizeDialog = MutableStateFlow<XpPrize?>(null)
    val prizeDialog: StateFlow<XpPrize?> = _prizeDialog

    private val _completingTasks = MutableStateFlow<Set<String>>(emptySet())
    val completingTasks: StateFlow<Set<String>> = _completingTasks

    private val _claimingPrizes = MutableStateFlow<Set<String>>(emptySet())
    val claimingPrizes: StateFlow<Set<String>> = _claimingPrizes

    init {
        loadGamificationData()
    }

    fun showPrizeDialog(prize: XpPrize) {
        _prizeDialog.value = prize
    }

    fun hidePrizeDialog() {
        _prizeDialog.value = null
    }

    fun loadGamificationData() {
        _uiState.value = XpGamificationUiState.Loading
        viewModelScope.launch {
            val tasksResult = gamificationRepository.getXpTasks()
            val prizesResult = gamificationRepository.getXpPrizes()

            val tasksData = tasksResult.getOrNull()
            val prizesInfo = prizesResult.getOrNull()

            if (tasksData != null && prizesInfo != null) {
                _uiState.value = XpGamificationUiState.Content(
                    myXp = prizesInfo.myXp,
                    tasks = tasksData,
                    prizes = prizesInfo.prizes
                )
            } else {
                _uiState.value = XpGamificationUiState.Error(Throwable("Faileda"))
            }
        }
    }

    fun completeTask(task: XpTask) {
        _completingTasks.update { it + task.id }
        viewModelScope.launch {
            gamificationRepository.completeXpTask(task.id).fold(
                onSuccess = {
                    var reachedNewPresent = false
                    _uiState.update { state ->
                        if (state is XpGamificationUiState.Content) {
                            val newXp = state.myXp + task.rewardXp

                            reachedNewPresent = state.prizes.any { prize ->
                                state.myXp < prize.xpNeeded && newXp >= prize.xpNeeded
                            }

                            val updatedTasks = state.tasks.map { t ->
                                if (t.id == task.id) t.copy(isDone = true) else t
                            }

                            state.copy(
                                myXp = newXp,
                                tasks = updatedTasks
                            )
                        } else state
                    }

                    if (reachedNewPresent) {
                        delay(500)
                        wowUiVibrator.vibrate(WowUiVibratorMode.HEAVY_CLICK)
                    }
                },
                onFailure = {}
            )
            _completingTasks.update { it - task.id }
        }
    }

    fun claimPrize(prize: XpPrize) {
        _claimingPrizes.update { it + prize.id }
        viewModelScope.launch {
            gamificationRepository.claimXpPrize(prize.id).onSuccess {
                hidePrizeDialog()
                _uiState.update { state ->
                    if (state is XpGamificationUiState.Content) {
                        val updatedPrizes = state.prizes.map { p ->
                            if (p.id == prize.id) p.copy(isCollected = true) else p
                        }
                        wowUiVibrator.vibrate(WowUiVibratorMode.MEDIUM_CLICK)
                        state.copy(prizes = updatedPrizes)
                    } else state
                }
            }
            _claimingPrizes.update { it - prize.id }
        }
    }
}
