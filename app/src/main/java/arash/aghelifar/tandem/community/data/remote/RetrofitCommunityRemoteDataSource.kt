package arash.aghelifar.tandem.community.data.remote

import arash.aghelifar.tandem.community.data.remote.dto.CommunityMemberDto
import javax.inject.Inject

class RetrofitCommunityRemoteDataSource @Inject constructor(
    private val api: CommunityApi
) : CommunityRemoteDataSource {

    override suspend fun getMembersPage(page: Int): List<CommunityMemberDto> {
        require(page > 0) { "Page must be greater than 0." }
        return api.getCommunityMembers(page).response
    }
}
