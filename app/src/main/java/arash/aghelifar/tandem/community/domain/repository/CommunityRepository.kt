package arash.aghelifar.tandem.community.domain.repository

import arash.aghelifar.tandem.community.domain.model.CommunityMember
import arash.aghelifar.tandem.community.domain.model.CommunityPage
import arash.aghelifar.tandem.community.domain.model.MemberId

interface CommunityRepository {
    suspend fun getMembersPage(page: Int): CommunityPage<CommunityMember>
    suspend fun toggleLike(memberId: MemberId): Boolean
}