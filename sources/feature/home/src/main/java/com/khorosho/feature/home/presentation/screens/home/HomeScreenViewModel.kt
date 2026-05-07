package com.khorosho.feature.home.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khorosho.common.feed.domain.repository.FeedRepository
import com.khorosho.common.feed.utils.feedcard.FeedCardModel
import com.khorosho.common.feed.utils.game.GameTask
import com.khorosho.common.feed.utils.pagination.FeedPage
import com.khorosho.common.feed.utils.pagination.GamesPage
import com.khorosho.common.gamification.domain.repositories.GamificationRepository
import com.khorosho.common.gamification.utils.daysstreak.DayStreakCellModel
import com.khorosho.common.gamification.utils.gamification.NextPrizeInfoModel
import com.khorosho.common.user.domain.repositories.UserRepository
import com.khorosho.common.user.utils.user.UserInfo
import com.khorosho.feature.home.domain.repository.LottiePopupRepository
import com.khorosho.feature.home.utils.LottiePopupModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class HomeScreenViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val gamificationRepository: GamificationRepository,
    private val feedRepository: FeedRepository,
    private val lottiePopupRepository: LottiePopupRepository,
) : ViewModel() {

    companion object {
        private const val PAGE_SIZE = 7
        private const val GAMES_PAGE_SIZE = 3
    }

    private val _userInfo = MutableStateFlow<UserInfo?>(null)
    val userInfo: StateFlow<UserInfo?> = _userInfo

    private val _nextPrizeInfo = MutableStateFlow<NextPrizeInfoModel?>(null)
    val nextPrizeInfo: StateFlow<NextPrizeInfoModel?> = _nextPrizeInfo

    private val _daysStreak = MutableStateFlow<List<DayStreakCellModel>?>(null)
    val daysStreak: StateFlow<List<DayStreakCellModel>?> = _daysStreak

    private val _feedUiState = MutableStateFlow(FeedUiState())
    val feedUiState: StateFlow<FeedUiState> = _feedUiState

    private val _lottiePopup = MutableStateFlow<LottiePopupModel?>(null)
    val lottiePopup: StateFlow<LottiePopupModel?> = _lottiePopup

    private val _lottiePopupLoading = MutableStateFlow(false)
    val lottiePopupLoading: StateFlow<Boolean> = _lottiePopupLoading

    private val _showLottiePopup = MutableStateFlow(false)
    val showLottiePopup: StateFlow<Boolean> = _showLottiePopup

    private var gamesCardsById: Map<String, FeedCardModel.Games> = emptyMap()

    init {
        loadInitialData()
        load()
    }

    fun load() = viewModelScope.launch {
        async {
            _userInfo.value = userRepository.getUserInfo().getOrNull()
        }
        async {
            _daysStreak.value = gamificationRepository.getDaysStreakInfo().getOrNull()
            _nextPrizeInfo.value = gamificationRepository.getNextPrizeInfo().getOrNull()
        }
        async {
            _lottiePopup.update { lottiePopupRepository.getLottiePopup().getOrNull() }
        }
        loadFeed(isRefresh = true)
    }

    fun gamificationUpdate() = viewModelScope.launch {
        async {
            _daysStreak.value = gamificationRepository.getDaysStreakInfo().getOrNull()
                ?: daysStreak.value
            _nextPrizeInfo.value = gamificationRepository.getNextPrizeInfo().getOrNull()
                ?: nextPrizeInfo.value
        }
    }

    fun loadNextPage() {
        val state = _feedUiState.value
        if (state.isLoading || state.isLoadingMore || !state.hasNext) return
        loadFeed(isRefresh = false)
    }

    fun loadNextGamesPage(feedCardId: String) {
        val gameCard = findGamesCard(feedCardId) ?: return
        if (gameCard.gamesIsLoading || gameCard.gamesIsLoadingMore || !gameCard.gamesHasNext) {
            return
        }
        loadGames(
            feedCardId = feedCardId,
            size = gameCard.requestedGamesSize + GAMES_PAGE_SIZE,
            isLoadMore = true,
        )
    }

    fun showLottie() = viewModelScope.launch {
        _showLottiePopup.update { true }
    }

    fun hideLottie() = viewModelScope.launch {
        _showLottiePopup.update { false }
        _lottiePopupLoading.update { true }
        _lottiePopup.update { lottiePopupRepository.getLottiePopup().getOrNull() }
        _lottiePopupLoading.update { false }
    }

    fun retryFeed() {
        loadUserInfo()
        loadGamificationInfo()
        loadFeed(isRefresh = true)
    }

    fun onGameAnswered(
        gameId: String,
        feedCardId: String,
        answerId: Int,
    ) {
        updateGamesCard(feedCardId) { gameCard ->
            if (gameCard.answeredGames.containsKey(gameId)) {
                return@updateGamesCard gameCard
            }
            gameCard.copy(
                answeredGames = gameCard.answeredGames + (gameId to answerId),
                answeringGames = gameCard.answeringGames + gameId,
            )
        }

        viewModelScope.launch {
            feedRepository.sendGameResult(
                gameId = gameId,
                selectedOptionId = answerId,
                feedCardId = feedCardId,
            ).fold(
                onSuccess = { result ->
                    updateGamesCard(feedCardId) { gameCard ->
                        gameCard.copy(
                            games = gameCard.games.map { game ->
                                if (game.id == gameId) game.copy(answerResult = result) else game
                            },
                            answeringGames = gameCard.answeringGames - gameId,
                        )
                    }
                    updateNextPrizeInfo(result.xpEarned)
                },
                onFailure = {
                    updateGamesCard(feedCardId) { gameCard ->
                        gameCard.copy(answeringGames = gameCard.answeringGames - gameId)
                    }
                },
            )
        }
    }

    private suspend fun updateNextPrizeInfo(xpEarned: Int) {
        if (xpEarned <= 0) return

        _nextPrizeInfo.update { currentInfo ->
            currentInfo?.copy(myXp = currentInfo.myXp + xpEarned)
        }

        gamificationRepository.getNextPrizeInfo().fold(
            onSuccess = {
                _nextPrizeInfo.value = it
            },
            onFailure = {},
        )
    }

    private fun loadInitialData() {
        loadUserInfo()
        loadGamificationInfo()
        loadLottiePopup()
    }

    private fun loadUserInfo() {
        viewModelScope.launch {
            userRepository.getUserInfo().fold(
                onSuccess = { _userInfo.value = it },
                onFailure = {},
            )
        }
    }

    private fun loadGamificationInfo() {
        viewModelScope.launch {
            val daysStreakResult = async { gamificationRepository.getDaysStreakInfo() }
            val nextPrizeInfoResult = async { gamificationRepository.getNextPrizeInfo() }
            val daysStreakData = daysStreakResult.await()
            val nextPrizeInfoData = nextPrizeInfoResult.await()

            daysStreakData.onSuccess { _daysStreak.value = it }
            nextPrizeInfoData.onSuccess { _nextPrizeInfo.value = it }
        }
    }

    private fun loadLottiePopup() {
        viewModelScope.launch {
            _lottiePopup.value = lottiePopupRepository.getLottiePopup().getOrNull()
        }
    }

    private fun loadFeed(isRefresh: Boolean) {
        val requestedSize = getRequestedFeedSize(isRefresh)
        updateFeedLoading(isRefresh)

        viewModelScope.launch {
            feedRepository.getFeed(size = requestedSize).fold(
                onSuccess = {
                    onFeedLoaded(
                        feedPage = it,
                        requestedSize = requestedSize,
                        isRefresh = isRefresh,
                    )
                },
                onFailure = { clearFeedLoading() },
            )
        }
    }

    private fun getRequestedFeedSize(isRefresh: Boolean): Int {
        return if (isRefresh) PAGE_SIZE else _feedUiState.value.requestedFeedSize + PAGE_SIZE
    }

    private fun updateFeedLoading(isRefresh: Boolean) {
        _feedUiState.update {
            if (isRefresh) {
                it.copy(
                    isLoading = true,
                    isError = false,
                    isLoadMoreError = false,
                )
            } else {
                it.copy(
                    isLoadingMore = true,
                    isLoadMoreError = false,
                )
            }
        }
    }

    private fun clearFeedLoading() {
        _feedUiState.update { currentState ->
            currentState.copy(
                isLoading = false,
                isLoadingMore = false,
                isError = currentState.cards.isEmpty(),
                isLoadMoreError = currentState.cards.isNotEmpty(),
            )
        }
    }

    private fun onFeedLoaded(
        feedPage: FeedPage,
        requestedSize: Int,
        isRefresh: Boolean,
    ) {
        val cards = if (isRefresh) {
            replaceFeedCards(feedPage.content)
        } else {
            mergeFeedCards(feedPage.content)
        }
        _feedUiState.update {
            it.copy(
                cards = cards,
                isLoading = false,
                isLoadingMore = false,
                isError = false,
                isLoadMoreError = false,
                hasNext = resolveFeedHasNext(feedPage, requestedSize),
                requestedFeedSize = requestedSize,
            )
        }
        loadMissingGamesCards(cards)
    }

    private fun resolveFeedHasNext(
        feedPage: FeedPage,
        requestedSize: Int,
    ): Boolean {
        if (feedPage.content.isEmpty()) return false
        return feedPage.hasNext ||
                requestedSize < feedPage.totalElements ||
                feedPage.content.size >= requestedSize
    }

    private fun replaceFeedCards(newCards: List<FeedCardModel>): List<FeedCardModel> {
        val cardsWithGamesState = applyGamesState(newCards)
        syncGamesCardsMap(cardsWithGamesState)
        return cardsWithGamesState
    }

    private fun mergeFeedCards(newCards: List<FeedCardModel>): List<FeedCardModel> {
        val currentCards = _feedUiState.value.cards
        val cardsWithGamesState = applyGamesState(newCards)
        val newCardsByKey = cardsWithGamesState.associateBy { it.feedCardKey() }
        val currentCardsKeys = currentCards.map { it.feedCardKey() }.toSet()
        val updatedCurrentCards = currentCards.map { currentCard ->
            newCardsByKey[currentCard.feedCardKey()] ?: currentCard
        }
        val appendedCards = cardsWithGamesState.filterNot { it.feedCardKey() in currentCardsKeys }
        val mergedCards = updatedCurrentCards + appendedCards
        syncGamesCardsMap(mergedCards)
        return mergedCards
    }

    private fun applyGamesState(cards: List<FeedCardModel>): List<FeedCardModel> {
        return cards.map { card ->
            if (card is FeedCardModel.Games) {
                gamesCardsById[card.feedCardId] ?: card
            } else {
                card
            }
        }
    }

    private fun syncGamesCardsMap(cards: List<FeedCardModel>) {
        gamesCardsById = cards
            .filterIsInstance<FeedCardModel.Games>()
            .associateBy { it.feedCardId }
    }

    private fun loadMissingGamesCards(cards: List<FeedCardModel>) {
        cards.filterIsInstance<FeedCardModel.Games>()
            .filter(::shouldLoadInitialGames)
            .forEach { gameCard ->
                loadGames(
                    feedCardId = gameCard.feedCardId,
                    size = GAMES_PAGE_SIZE,
                    isLoadMore = false,
                )
            }
    }

    private fun shouldLoadInitialGames(gameCard: FeedCardModel.Games): Boolean {
        return gameCard.games.isEmpty() &&
                !gameCard.gamesIsLoading &&
                gameCard.requestedGamesSize == 0
    }

    private fun loadGames(
        feedCardId: String,
        size: Int,
        isLoadMore: Boolean,
    ) {
        val gameCard = findGamesCard(feedCardId) ?: return
        if (size <= gameCard.requestedGamesSize && !gameCard.games.isEmpty()) return

        updateGamesCard(feedCardId) { gameCard ->
            gameCard.copy(
                gamesIsLoading = !isLoadMore,
                gamesIsLoadingMore = isLoadMore,
                error = null,
            )
        }

        viewModelScope.launch {
            feedRepository.getGames(size = size).fold(
                onSuccess = {
                    onGamesLoaded(
                        feedCardId = feedCardId,
                        gamesPage = it,
                        requestedSize = size
                    )
                },
                onFailure = { onGamesLoadFailed(feedCardId = feedCardId, error = it) },
            )
        }
    }

    private fun onGamesLoaded(
        feedCardId: String,
        gamesPage: GamesPage,
        requestedSize: Int,
    ) {
        updateGamesCard(feedCardId) { gameCard ->
            gameCard.copy(
                games = mergeGames(currentGames = gameCard.games, newGames = gamesPage.content),
                gamesHasNext = gamesPage.content.size == requestedSize,
                gamesIsLoading = false,
                gamesIsLoadingMore = false,
                requestedGamesSize = requestedSize,
                error = null,
            )
        }
    }

    private fun onGamesLoadFailed(
        feedCardId: String,
        error: Throwable,
    ) {
        updateGamesCard(feedCardId) { gameCard ->
            gameCard.copy(
                gamesIsLoading = false,
                gamesIsLoadingMore = false,
                error = error.message,
            )
        }
    }

    private fun mergeGames(
        currentGames: List<GameTask>,
        newGames: List<GameTask>,
    ): List<GameTask> {
        val uniqueNewGames = newGames.distinctBy { it.id }
        val currentGamesById = currentGames.associateBy { it.id }
        val newGamesById = uniqueNewGames.associateBy { it.id }
        val updatedCurrentGames = currentGames.map { currentGame ->
            newGamesById[currentGame.id]?.let { newGame ->
                newGame.copy(
                    answerResult = currentGame.answerResult ?: newGame.answerResult,
                )
            } ?: currentGame
        }
        val appendedGames = uniqueNewGames.filterNot { game ->
            currentGamesById.containsKey(game.id)
        }
        return updatedCurrentGames + appendedGames
    }

    private fun findGamesCard(feedCardId: String): FeedCardModel.Games? {
        return gamesCardsById[feedCardId]
            ?: _feedUiState.value.cards
                .filterIsInstance<FeedCardModel.Games>()
                .firstOrNull { it.feedCardId == feedCardId }
    }

    private fun updateGamesCard(
        feedCardId: String,
        transform: (FeedCardModel.Games) -> FeedCardModel.Games,
    ) {
        val currentCard = findGamesCard(feedCardId) ?: return
        val updatedCard = transform(currentCard)
        gamesCardsById = gamesCardsById + (feedCardId to updatedCard)

        _feedUiState.update { currentState ->
            currentState.copy(
                cards = currentState.cards.map { card ->
                    if (card is FeedCardModel.Games && card.feedCardId == feedCardId) {
                        updatedCard
                    } else {
                        card
                    }
                }
            )
        }
    }

    private fun FeedCardModel.feedCardKey(): String {
        return when (this) {
            is FeedCardModel.Article -> "article_$id"
            is FeedCardModel.Games -> "game_$feedCardId"
            is FeedCardModel.Post -> "post_$id"
            is FeedCardModel.Recommendation -> {
                val tickersKey = stocks.joinToString(separator = "_") { it.ticker }
                "recommendation_$tickersKey"
            }
        }
    }
}

internal data class FeedUiState(
    val cards: List<FeedCardModel> = emptyList(),
    val isLoading: Boolean = true,
    val isLoadingMore: Boolean = false,
    val isError: Boolean = false,
    val isLoadMoreError: Boolean = false,
    val hasNext: Boolean = true,
    val requestedFeedSize: Int = 0,
)
