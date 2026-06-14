package arash.aghelifar.tandem.community.data

import arash.aghelifar.tandem.community.data.local.CommunityLocalDataSource
import arash.aghelifar.tandem.community.domain.model.MemberId

class InMemoryCommunityLocalDataSource : CommunityLocalDataSource {

    private val likedMemberIds = mutableSetOf<MemberId>()

    override suspend fun getLikedMemberIds(): Set<MemberId> {
        return likedMemberIds.toSet()
    }

    override suspend fun toggleLike(memberId: MemberId): Boolean {
        return if (likedMemberIds.contains(memberId)) {
            likedMemberIds.remove(memberId)
            false
        } else {
            likedMemberIds.add(memberId)
            true
        }
    }
}