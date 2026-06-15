package arash.aghelifar.tandem.community.data.remote

import arash.aghelifar.tandem.community.data.remote.dto.CommunityMemberDto
import arash.aghelifar.tandem.community.data.remote.dto.CommunityMembersResponseDto
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class RetrofitCommunityRemoteDataSourceTest {

    @Test
    fun getMembersPageShouldRequestGivenPageFromApi() = runTest {
        val api = FakeCommunityApi()
        val dataSource = RetrofitCommunityRemoteDataSource(api)

        dataSource.getMembersPage(page = 2)

        assertEquals(2, api.requestedPage)
    }

    @Test
    fun getMembersPageShouldReturnApiResult() = runTest {
        val members = listOf(
            CommunityMemberDto(
                id = 1,
                firstName = "Arash",
                topic = "English practice",
                pictureUrl = "https://example.com/avatar.jpg",
                natives = listOf("fa"),
                learns = listOf("en"),
                referenceCnt = 3
            )
        )
        val dataSource = RetrofitCommunityRemoteDataSource(
            api = FakeCommunityApi(result = members)
        )

        val result = dataSource.getMembersPage(page = 1)

        assertEquals(members, result)
    }

    @Test
    fun getMembersPageShouldRejectInvalidPage() {
        val dataSource = RetrofitCommunityRemoteDataSource(
            api = FakeCommunityApi()
        )

        assertThrows(IllegalArgumentException::class.java) {
            runTest {
                dataSource.getMembersPage(page = 0)
            }
        }
    }

    private class FakeCommunityApi(
        private val result: List<CommunityMemberDto> = emptyList()
    ) : CommunityApi {

        var requestedPage: Int? = null

        override suspend fun getCommunityMembers(page: Int): CommunityMembersResponseDto {
            requestedPage = page
            return CommunityMembersResponseDto(response = result)
        }
    }
}
