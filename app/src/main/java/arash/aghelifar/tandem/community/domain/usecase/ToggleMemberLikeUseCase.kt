package arash.aghelifar.tandem.community.domain.usecase

import arash.aghelifar.tandem.community.domain.model.MemberId
import arash.aghelifar.tandem.community.domain.repository.CommunityRepository

class ToggleMemberLikeUseCase(
    private val communityRepository: CommunityRepository
) {
    suspend operator fun invoke(memberId: MemberId): Boolean {
        return communityRepository.toggleLike(memberId)
    }
}