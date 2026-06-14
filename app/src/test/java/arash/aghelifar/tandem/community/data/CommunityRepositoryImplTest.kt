package arash.aghelifar.tandem.community.data

import arash.aghelifar.tandem.community.data.local.InMemoryCommunityLocalDataSource
import arash.aghelifar.tandem.community.data.remote.dto.CommunityMemberDto
import arash.aghelifar.tandem.community.domain.model.MemberId
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class CommunityRepositoryImplTest {

    private lateinit var localDataSource: InMemoryCommunityLocalDataSource

    @Before
    fun setup() {
        localDataSource = InMemoryCommunityLocalDataSource()
    }

    @Test
    fun getMembersPageShouldRequestGivenPageFromRemoteDataSource() = runTest {
        val remoteDataSource = FakeCommunityRemoteDataSource(
            members = listOf(
                CommunityMemberDto(
                    id = 1,
                    firstName = "Arash",
                    referenceCnt = 0
                )
            )
        )
        val repository = createRepository(remoteDataSource = remoteDataSource)

        repository.getMembersPage(page = 2)

        assertEquals(2, remoteDataSource.requestedPage)
    }

    @Test
    fun getMembersPageShouldMapRemoteDtoToDomainMembers() = runTest {
        val repository = createRepository(
            members = listOf(
                CommunityMemberDto(
                    id = 1,
                    firstName = "Arash",
                    topic = "English practice",
                    pictureUrl = "https://example.com/avatar.jpg",
                    natives = listOf("fa"),
                    learns = listOf("en"),
                    referenceCnt = 0
                )
            )
        )

        val result = repository.getMembersPage(page = 1)

        assertEquals(1, result.page)
        assertEquals(1, result.items.size)

        val member = result.items.first()

        assertEquals(MemberId(1), member.id)
        assertEquals("Arash", member.firstName)
        assertEquals("English practice", member.topic)
        assertEquals("https://example.com/avatar.jpg", member.pictureUrl)
        assertEquals(listOf("fa"), member.nativeLanguages)
        assertEquals(listOf("en"), member.learningLanguages)
        assertEquals(0, member.referenceCount)
        assertTrue(member.isNew)
        assertFalse(member.isLiked)
    }

    @Test
    fun getMembersPageShouldIncludeLikedStateFromLocalDataSource() = runTest {
        localDataSource.toggleLike(MemberId(2))

        val repository = createRepository(
            members = listOf(
                CommunityMemberDto(id = 1, firstName = "Arash"),
                CommunityMemberDto(id = 2, firstName = "Sara")
            )
        )

        val result = repository.getMembersPage(page = 1)

        assertFalse(result.items[0].isLiked)
        assertTrue(result.items[1].isLiked)
    }

    @Test
    fun toggleLikeShouldReturnTrueWhenMemberBecomesLiked() = runTest {
        val repository = createRepository()

        val result = repository.toggleLike(MemberId(1))

        assertTrue(result)
    }

    @Test
    fun toggleLikeShouldReturnFalseWhenMemberBecomesUnliked() = runTest {
        val repository = createRepository()

        repository.toggleLike(MemberId(1))
        val result = repository.toggleLike(MemberId(1))

        assertFalse(result)
    }

    private fun createRepository(
        members: List<CommunityMemberDto> = emptyList(),
        remoteDataSource: FakeCommunityRemoteDataSource = FakeCommunityRemoteDataSource(members)
    ): CommunityRepositoryImpl {
        return CommunityRepositoryImpl(
            remoteDataSource = remoteDataSource,
            localDataSource = localDataSource
        )
    }
}
