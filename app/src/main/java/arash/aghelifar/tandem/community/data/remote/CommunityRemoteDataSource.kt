package arash.aghelifar.tandem.community.data.remote

import arash.aghelifar.tandem.community.data.remote.dto.CommunityMemberDto

interface CommunityRemoteDataSource {
    suspend fun getMembersPage(page: Int): List<CommunityMemberDto>
}
