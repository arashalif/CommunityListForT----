package arash.aghelifar.tandem.community.domain.usecase

import arash.aghelifar.tandem.community.domain.model.CommunityMember
import arash.aghelifar.tandem.community.domain.model.CommunityPage
import arash.aghelifar.tandem.community.domain.repository.CommunityRepository

class GetCommunityMembersPageUseCase(
    private val communityRepository: CommunityRepository,
) {
    suspend operator fun invoke(page: Int): CommunityPage<CommunityMember> {
        require(page > 0) {
            "Page must be greater than zero"
        }

        return communityRepository.getMembersPage(page)
    }
}