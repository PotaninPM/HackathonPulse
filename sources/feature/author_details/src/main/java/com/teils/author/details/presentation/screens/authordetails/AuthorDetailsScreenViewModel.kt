package com.teils.author.details.presentation.screens.authordetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khorosho.common.feed.domain.repository.FeedRepository
import com.khorosho.common.user.domain.repositories.UserRepository
import com.khorosho.common.user.utils.user.UserInfoWithPostsModel
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


@HiltViewModel(assistedFactory = AuthorDetailsScreenViewModel.Factory::class)
internal class AuthorDetailsScreenViewModel @AssistedInject constructor(
    @Assisted private val authorId: String,
    private val userRepository: UserRepository,
    private val feedRepository: FeedRepository,
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(authorId: String): AuthorDetailsScreenViewModel
    }

    private val _authorInfo = MutableStateFlow<UserInfoWithPostsModel?>(null)
    val authorInfo: StateFlow<UserInfoWithPostsModel?> = _authorInfo

    private val _screenState = MutableStateFlow(AuthorDetailsUiState())
    val screenState: StateFlow<AuthorDetailsUiState> = _screenState

    init {
        loadAuthorInfo()
    }

    fun retry() {
        loadAuthorInfo()
    }

    private fun loadAuthorInfo() {
        _screenState.update { it.copy(isLoading = true, isError = false) }
        viewModelScope.launch {
            userRepository.getUserInfoWithPosts(authorId).fold(
                onSuccess = {
                    _authorInfo.value = it
                    _screenState.update { currentState ->
                        currentState.copy(isLoading = false, isError = false)
                    }
                },
                onFailure = {
                    _screenState.update { currentState ->
                        currentState.copy(isLoading = false, isError = true)
                    }
                },
            )
        }
    }

    fun toggleSubscription() = viewModelScope.launch {
        if (authorInfo.value?.isSubscribed == true) {
            _authorInfo.update { authorInfo.value?.copy(isSubscribed = false) }
            feedRepository.unsubscribe(authorId)
        } else {
            _authorInfo.update { authorInfo.value?.copy(isSubscribed = true) }
            feedRepository.subscribe(authorId)
        }
    }
}

internal data class AuthorDetailsUiState(
    val isLoading: Boolean = true,
    val isError: Boolean = false,
)
