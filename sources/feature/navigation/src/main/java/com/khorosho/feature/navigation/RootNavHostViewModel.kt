package com.khorosho.feature.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khorosho.common.auth.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class RootNavHostViewModel @Inject constructor(
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _startDestination = MutableStateFlow<RootNavDestinations?>(null)
    val startDestination: StateFlow<RootNavDestinations?> = _startDestination

    init {
        viewModelScope.launch {
            _startDestination.value = if (authRepository.isAuthorized()) {
                RootNavDestinations.HomeScreen
            } else {
                RootNavDestinations.LoginScreen
            }
        }
    }
}
