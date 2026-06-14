package arash.aghelifar.tandem.community.data

import arash.aghelifar.tandem.community.data.remote.CommunityRemoteDataSource
import arash.aghelifar.tandem.community.data.remote.dto.CommunityMemberDto

class FakeCommunityRemoteDataSource(
    private val members: List<CommunityMemberDto> = emptyList()
) : CommunityRemoteDataSource {

    var requestedPage: Int? = null

    override suspend fun getMembersPage(page: Int): List<CommunityMemberDto> {
        requestedPage = page
        return members
    }
}
