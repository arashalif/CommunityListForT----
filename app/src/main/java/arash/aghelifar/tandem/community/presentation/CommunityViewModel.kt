package arash.aghelifar.tandem.community.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import arash.aghelifar.tandem.community.domain.model.MemberId
import arash.aghelifar.tandem.community.domain.usecase.GetCommunityMembersPageUseCase
import arash.aghelifar.tandem.community.domain.usecase.ToggleMemberLikeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class CommunityViewModel @Inject constructor(
    private val getCommunityMembersPageUseCase: GetCommunityMembersPageUseCase,
    private val toggleMemberLikeUseCase: ToggleMemberLikeUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CommunityState())
    val state: StateFlow<CommunityState> = _state.asStateFlow()

    private var currentPage = FIRST_PAGE

    init {
        onIntent(CommunityIntent.LoadInitial)
    }

    fun onIntent(intent: CommunityIntent) {
        when (intent) {
            CommunityIntent.LoadInitial,
            CommunityIntent.RetryInitialLoad -> loadInitial()

            CommunityIntent.LoadNextPage,
            CommunityIntent.RetryNextPage -> loadNextPage()

            is CommunityIntent.ToggleLike -> toggleLike(intent.memberId)
        }
    }

    private fun loadInitial() {
        if (_state.value.isInitialLoading || _state.value.isNextPageLoading) return

        currentPage = FIRST_PAGE
        _state.update {
            CommunityState(isInitialLoading = true)
        }

        viewModelScope.launch {
            runCatching {
                getCommunityMembersPageUseCase(page = currentPage)
            }.onSuccess { page ->
                currentPage += 1
                _state.update {
                    it.copy(
                        members = page.items.map { member -> member.toUiModel() },
                        isInitialLoading = false,
                        isEndReached = page.isLastPage,
                        errorMessage = null
                    )
                }
            }.onFailure { throwable ->
                _state.update {
                    it.copy(
                        isInitialLoading = false,
                        errorMessage = throwable.userMessage()
                    )
                }
            }
        }
    }

    private fun loadNextPage() {
        val currentState = _state.value
        if (
            currentState.isInitialLoading ||
            currentState.isNextPageLoading ||
            currentState.isEndReached ||
            currentState.members.isEmpty()
        ) {
            return
        }

        _state.update {
            it.copy(
                isNextPageLoading = true,
                nextPageErrorMessage = null
            )
        }

        viewModelScope.launch {
            runCatching {
                getCommunityMembersPageUseCase(page = currentPage)
            }.onSuccess { page ->
                currentPage += 1
                _state.update {
                    it.copy(
                        members = it.members + page.items.map { member -> member.toUiModel() },
                        isNextPageLoading = false,
                        isEndReached = page.isLastPage,
                        nextPageErrorMessage = null
                    )
                }
            }.onFailure { throwable ->
                _state.update {
                    it.copy(
                        isNextPageLoading = false,
                        nextPageErrorMessage = throwable.userMessage()
                    )
                }
            }
        }
    }

    private fun toggleLike(memberId: MemberId) {
        viewModelScope.launch {
            runCatching {
                toggleMemberLikeUseCase(memberId)
            }.onSuccess { isLiked ->
                _state.update {
                    it.copy(
                        members = it.members.map { member ->
                            if (member.id == memberId) {
                                member.copy(isLiked = isLiked)
                            } else {
                                member
                            }
                        }
                    )
                }
            }.onFailure { throwable ->
                _state.update {
                    it.copy(errorMessage = throwable.userMessage())
                }
            }
        }
    }

    private fun Throwable.userMessage(): String {
        return message ?: "Something went wrong."
    }

    private companion object {
        const val FIRST_PAGE = 1
    }
}
