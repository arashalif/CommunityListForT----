package arash.aghelifar.tandem.community.data.local

import arash.aghelifar.tandem.community.domain.model.MemberId
import javax.inject.Inject

class InMemoryCommunityLocalDataSource @Inject constructor() : CommunityLocalDataSource {

    private val likedMemberIds = mutableSetOf<MemberId>()

    override suspend fun getLikedMemberIds(): Set<MemberId> {
        return likedMemberIds.toSet()
    }

    override suspend fun toggleLike(memberId: MemberId): Boolean {
        return if (memberId in likedMemberIds) {
            likedMemberIds.remove(memberId)
            false
        } else {
            likedMemberIds.add(memberId)
            true
        }
    }
}
