package com.teils.feature.profile.presentation.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khorosho.common.auth.domain.repository.AuthRepository
import com.khorosho.common.feed.domain.repository.FeedRepository
import com.khorosho.common.user.domain.repositories.UserRepository
import com.khorosho.common.user.utils.profile.UserProfileModel
import com.khorosho.common.user.utils.user.UserInfo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class ProfileScreenViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val feedRepository: FeedRepository,
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _user = MutableStateFlow<UserInfo?>(null)
    val user: StateFlow<UserInfo?> = _user

    private val _userProfile = MutableStateFlow<UserProfileModel?>(null)
    val userProfile: StateFlow<UserProfileModel?> = _userProfile

    private val _selectedTab = MutableStateFlow(ProfilePagerTab.LIKES)
    val selectedTab: StateFlow<ProfilePagerTab> = _selectedTab

    private val _screenState = MutableStateFlow(ProfileScreenUiState())
    val screenState: StateFlow<ProfileScreenUiState> = _screenState

    fun changeTab(tab: ProfilePagerTab) {
        _selectedTab.value = tab
    }

    fun retry() {
        loadProfileData()
    }

    fun toggleSubscription(subscriptionId: String) = viewModelScope.launch {
        val profile = _userProfile.value ?: return@launch

        val updatedSubscriptions = profile.subscriptions.map { sub ->
            if (sub.id == subscriptionId) {
                val newActive = !sub.active

                async {
                    if (newActive) {
                        feedRepository.subscribe(subscriptionId)
                    } else {
                        feedRepository.unsubscribe(subscriptionId)
                    }
                }

                sub.copy(active = newActive)
            } else {
                sub
            }
        }

        _userProfile.value = profile.copy(
            subscriptions = updatedSubscriptions
        )
    }

    fun loadProfileData() {
        _screenState.update { it.copy(isLoading = true, isError = false) }
        viewModelScope.launch {
            val userResult = async { userRepository.getUserInfo() }
            val profileResult = async { userRepository.getUserProfile() }
            val userData = userResult.await()
            val profileData = profileResult.await()

            userData.onSuccess { _user.value = it }
            profileData.onSuccess { _userProfile.value = it }
            _screenState.update {
                it.copy(
                    isLoading = false,
                    isError = profileData.isFailure && _userProfile.value == null,
                )
            }
        }
    }

    fun logOut() = viewModelScope.launch {
        authRepository.logout()
    }
}

internal data class ProfileScreenUiState(
    val isLoading: Boolean = true,
    val isError: Boolean = false,
)
