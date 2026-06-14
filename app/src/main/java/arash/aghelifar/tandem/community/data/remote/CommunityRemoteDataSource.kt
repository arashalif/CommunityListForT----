package arash.aghelifar.tandem.community.data.remote

interface CommunityRemoteDataSource {
    suspend fun getMembersPage(page: Int): List<CommunityMemberDto>
}