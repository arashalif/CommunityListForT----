package arash.aghelifar.tandem.community.presentation

data class CommunityState(
    val members: List<CommunityMemberUiModel> = emptyList(),
    val isInitialLoading: Boolean = false,
    val isNextPageLoading: Boolean = false,
    val isEndReached: Boolean = false,
    val errorMessage: String? = null,
    val nextPageErrorMessage: String? = null
)
