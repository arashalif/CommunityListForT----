package arash.aghelifar.tandem.community.domain.usecase

import arash.aghelifar.tandem.community.domain.model.CommunityMember
import arash.aghelifar.tandem.community.domain.model.CommunityPage
import arash.aghelifar.tandem.community.domain.model.MemberId
import arash.aghelifar.tandem.community.domain.repository.FakeCommunityRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test

class GetCommunityMembersPageUseCaseTest {
    @Test
    fun useCaseShouldRequestGivenPageFromRepository() = runTest {
        val repository = FakeCommunityRepository()
        val useCase = GetCommunityMembersPageUseCase(repository)

        useCase(page = 2)

        assertEquals(2, repository.requestedPage)
    }

    @Test
    fun useCaseShouldReturnRepositoryResult() = runTest {
        val repository = FakeCommunityRepository()
        val expectedPage = CommunityPage(
            page = 1,
            items = listOf(createMember())
        )
        repository.membersPage = expectedPage

        val useCase = GetCommunityMembersPageUseCase(repository)

        val result = useCase(page = 1)

        assertEquals(expectedPage, result)
    }

    @Test
    fun useCaseShouldRejectInvalidPage() {
        val repository = FakeCommunityRepository()
        val useCase = GetCommunityMembersPageUseCase(repository)

        assertThrows(IllegalArgumentException::class.java) {
            runTest {
                useCase(page = 0)
            }
        }
    }

    private fun createMember(): CommunityMember {
        return CommunityMember(
            id = MemberId(1),
            firstName = "Arash",
            topic = "English practice",
            pictureUrl = null,
            nativeLanguages = listOf("fa"),
            learningLanguages = listOf("en"),
            referenceCount = 0,
            isLiked = false
        )
    }
}