package arash.aghelifar.tandem.community.domain.usecase

import arash.aghelifar.tandem.community.domain.model.MemberId
import arash.aghelifar.tandem.community.domain.repository.FakeCommunityRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test

class ToggleMemberLikeUseCaseTest {

    @Test
    fun toggleShouldCallRepositoryWithGivenMemberId() = runTest {
        val repository = FakeCommunityRepository()
        val useCase = ToggleMemberLikeUseCase(repository)

        val memberId = MemberId(1)

        useCase(memberId)

        assertEquals(memberId.value, repository.toggledMemberId?.value)
    }

    @Test
    fun toggleShouldReturnTrueWhenMemberBecomesLiked() = runTest {
        val repository = FakeCommunityRepository()
        val useCase = ToggleMemberLikeUseCase(repository)

        val result = useCase(MemberId(1))

        assertTrue(result)
    }

    @Test
    fun toggleShouldReturnFalseWhenMemberBecomesUnliked() = runTest {
        val repository = FakeCommunityRepository()
        val useCase = ToggleMemberLikeUseCase(repository)

        useCase(MemberId(1))
        val result = useCase(MemberId(1))

        assertFalse(result)
    }
}