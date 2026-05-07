package com.khorosho.proddraft.presentation.easteregg

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EasterEggViewModel @Inject constructor() : ViewModel() {

    private val _animationState = MutableStateFlow(EasterEggAnimationState.NONE)
    val animationState: StateFlow<EasterEggAnimationState> = _animationState

    fun onShake() = viewModelScope.launch {
        if (animationState.value != EasterEggAnimationState.NONE) return@launch
        _animationState.value = EasterEggAnimationState.LOTTIE_APPEARS
        delay(1000)
        _animationState.value = EasterEggAnimationState.LOTTIE_SWIMS
        delay(3300)
        _animationState.value = EasterEggAnimationState.LOTTIE_DISAPPEARS
        delay(800)
        _animationState.value = EasterEggAnimationState.NONE
    }
}