package arash.aghelifar.tandem.community.data

import arash.aghelifar.tandem.community.data.local.CommunityLocalDataSource
import arash.aghelifar.tandem.community.data.mapper.toDomain
import arash.aghelifar.tandem.community.data.remote.CommunityRemoteDataSource
import arash.aghelifar.tandem.community.domain.model.CommunityMember
import arash.aghelifar.tandem.community.domain.model.CommunityPage
import arash.aghelifar.tandem.community.domain.model.MemberId
import arash.aghelifar.tandem.community.domain.repository.CommunityRepository
import javax.inject.Inject

class CommunityRepositoryImpl @Inject constructor(
    private val remoteDataSource: CommunityRemoteDataSource,
    private val localDataSource: CommunityLocalDataSource
) : CommunityRepository {

    override suspend fun getMembersPage(page: Int): CommunityPage<CommunityMember> {
        val likedMemberIds = localDataSource.getLikedMemberIds()

        val members = remoteDataSource.getMembersPage(page).map { dto ->
            dto.toDomain(
                isLiked = MemberId(dto.id) in likedMemberIds
            )
        }

        return CommunityPage(
            page = page,
            items = members
        )
    }

    override suspend fun toggleLike(memberId: MemberId): Boolean {
        return localDataSource.toggleLike(memberId)
    }
}
