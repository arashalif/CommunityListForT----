package arash.aghelifar.tandem.community.presentation

import arash.aghelifar.tandem.community.domain.model.MemberId

sealed interface CommunityIntent {
    data object LoadInitial : CommunityIntent
    data object LoadNextPage : CommunityIntent
    data object RetryInitialLoad : CommunityIntent
    data object RetryNextPage : CommunityIntent
    data class ToggleLike(val memberId: MemberId) : CommunityIntent
}
