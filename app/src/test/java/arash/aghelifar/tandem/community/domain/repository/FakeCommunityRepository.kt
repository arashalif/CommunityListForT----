package arash.aghelifar.tandem.community.domain.repository

import arash.aghelifar.tandem.community.domain.model.CommunityMember
import arash.aghelifar.tandem.community.domain.model.CommunityPage
import arash.aghelifar.tandem.community.domain.model.MemberId

class FakeCommunityRepository : CommunityRepository {

    var requestedPage: Int? = null

    var membersPage: CommunityPage<CommunityMember> = CommunityPage(
        page = 1,
        items = emptyList()
    )

    var toggledMemberId: MemberId? = null
    private val likedIds = mutableSetOf<MemberId>()

    override suspend fun getMembersPage(page: Int): CommunityPage<CommunityMember> {
        requestedPage = page
        return membersPage
    }

    override suspend fun toggleLike(memberId: MemberId): Boolean {
        toggledMemberId = memberId
        return if (likedIds.contains(memberId)) {
            likedIds.remove(memberId)
            false
        } else {
            likedIds.add(memberId)
            true
        }
    }
}