package com.teils.feature.debug.menu.presentation.screens.debugmenu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khorosho.core.network.data.source.prefs.MocksPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DebugMenuScreenViewModel @Inject constructor(
    private val mocksPreferences: MocksPreferences,
) : ViewModel() {

    private val _mockingEnabled = MutableStateFlow<Boolean>(false)
    val mockingEnabled: StateFlow<Boolean> = _mockingEnabled

    init {
        viewModelScope.launch(Dispatchers.IO) {
            _mockingEnabled.value = mocksPreferences.mockingEnabled ?: false
        }
    }

    fun toggleMocking(onCompletion: () -> Unit) = viewModelScope.launch(Dispatchers.IO) {
        mockingEnabled.value.let {
            _mockingEnabled.value = !it
            mocksPreferences.mockingEnabled = !it
            delay(200)
            onCompletion()
        }
    }
}