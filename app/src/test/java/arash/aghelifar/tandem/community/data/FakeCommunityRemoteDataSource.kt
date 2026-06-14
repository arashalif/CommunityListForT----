package arash.aghelifar.tandem.community.data

import arash.aghelifar.tandem.community.data.remote.CommunityMemberDto
import arash.aghelifar.tandem.community.data.remote.CommunityRemoteDataSource

class FakeCommunityRemoteDataSource(
    private val members: List<CommunityMemberDto> = emptyList()
) : CommunityRemoteDataSource {

    var requestedPage: Int? = null

    override suspend fun getMembersPage(page: Int): List<CommunityMemberDto> {
        requestedPage = page
        return members
    }
}