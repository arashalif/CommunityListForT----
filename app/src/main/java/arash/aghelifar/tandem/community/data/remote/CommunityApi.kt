package arash.aghelifar.tandem.community.data.remote

import arash.aghelifar.tandem.community.data.remote.dto.CommunityMembersResponseDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CommunityApi {
    @GET("api/community_{page}.json")
    suspend fun getCommunityMembers(@Path("page") page: Int): CommunityMembersResponseDto
}
