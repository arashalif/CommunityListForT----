package arash.aghelifar.tandem.community.data.local

import arash.aghelifar.tandem.community.domain.model.MemberId

interface CommunityLocalDataSource {
    suspend fun getLikedMemberIds(): Set<MemberId>
    suspend fun toggleLike(memberId: MemberId): Boolean
}