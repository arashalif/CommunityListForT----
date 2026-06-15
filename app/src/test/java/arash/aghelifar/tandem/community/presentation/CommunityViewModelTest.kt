package arash.aghelifar.tandem.community.presentation

import arash.aghelifar.tandem.community.domain.model.CommunityMember
import arash.aghelifar.tandem.community.domain.model.CommunityPage
import arash.aghelifar.tandem.community.domain.model.MemberId
import arash.aghelifar.tandem.community.domain.repository.CommunityRepository
import arash.aghelifar.tandem.community.domain.usecase.GetCommunityMembersPageUseCase
import arash.aghelifar.tandem.community.domain.usecase.ToggleMemberLikeUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CommunityViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun loadInitialShouldShowMembers() = runTest {
        val repository = FakeCommunityRepository(
            pages = mapOf(
                1 to CommunityPage(
                    page = 1,
                    items = listOf(createMember(id = 1, firstName = "Arash"))
                )
            )
        )
        val viewModel = createViewModel(repository)

        viewModel.onIntent(CommunityIntent.LoadInitial)
        advanceUntilIdle()

        val state = viewModel.state.value
        assertFalse(state.isInitialLoading)
        assertEquals(1, state.members.size)
        assertEquals("Arash", state.members.first().firstName)
        assertEquals(listOf(1), repository.requestedPages)
    }

    @Test
    fun loadInitialShouldShowErrorWhenRepositoryFails() = runTest {
        val repository = FakeCommunityRepository(
            failure = IllegalStateException("Network failed")
        )
        val viewModel = createViewModel(repository)

        viewModel.onIntent(CommunityIntent.LoadInitial)
        advanceUntilIdle()

        val state = viewModel.state.value
        assertFalse(state.isInitialLoading)
        assertEquals("Network failed", state.errorMessage)
        assertTrue(state.members.isEmpty())
    }

    @Test
    fun toggleLikeShouldUpdateMemberLikedState() = runTest {
        val repository = FakeCommunityRepository(
            pages = mapOf(
                1 to CommunityPage(
                    page = 1,
                    items = listOf(createMember(id = 1, isLiked = false))
                )
            )
        )
        val viewModel = createViewModel(repository)

        viewModel.onIntent(CommunityIntent.LoadInitial)
        advanceUntilIdle()
        viewModel.onIntent(CommunityIntent.ToggleLike(MemberId(1)))
        advanceUntilIdle()

        assertTrue(viewModel.state.value.members.first().isLiked)
        assertEquals(MemberId(1), repository.toggledMemberId)
    }

    @Test
    fun loadNextPageShouldAppendMembers() = runTest {
        val repository = FakeCommunityRepository(
            pages = mapOf(
                1 to CommunityPage(
                    page = 1,
                    items = listOf(createMember(id = 1, firstName = "Arash")),
                    pageSize = 1
                ),
                2 to CommunityPage(
                    page = 2,
                    items = listOf(createMember(id = 2, firstName = "Sara"))
                )
            )
        )
        val viewModel = createViewModel(repository)

        viewModel.onIntent(CommunityIntent.LoadInitial)
        advanceUntilIdle()
        viewModel.onIntent(CommunityIntent.LoadNextPage)
        advanceUntilIdle()

        val members = viewModel.state.value.members
        assertEquals(listOf("Arash", "Sara"), members.map { it.firstName })
        assertEquals(listOf(1, 2), repository.requestedPages)
    }

    @Test
    fun loadNextPageShouldNotRunWhenEndReached() = runTest {
        val repository = FakeCommunityRepository(
            pages = mapOf(
                1 to CommunityPage(
                    page = 1,
                    items = listOf(createMember(id = 1))
                )
            )
        )
        val viewModel = createViewModel(repository)

        viewModel.onIntent(CommunityIntent.LoadInitial)
        advanceUntilIdle()
        viewModel.onIntent(CommunityIntent.LoadNextPage)
        advanceUntilIdle()

        assertTrue(viewModel.state.value.isEndReached)
        assertEquals(listOf(1), repository.requestedPages)
    }

    private fun createViewModel(
        repository: FakeCommunityRepository
    ): CommunityViewModel {
        return CommunityViewModel(
            getCommunityMembersPageUseCase = GetCommunityMembersPageUseCase(repository),
            toggleMemberLikeUseCase = ToggleMemberLikeUseCase(repository)
        )
    }

    private fun createMember(
        id: Long,
        firstName: String = "Member $id",
        isLiked: Boolean = false
    ): CommunityMember {
        return CommunityMember(
            id = MemberId(id),
            firstName = firstName,
            topic = "Practice",
            pictureUrl = null,
            nativeLanguages = listOf("fa"),
            learningLanguages = listOf("en"),
            referenceCount = 1,
            isLiked = isLiked
        )
    }

    private class FakeCommunityRepository(
        private val pages: Map<Int, CommunityPage<CommunityMember>> = emptyMap(),
        private val failure: Throwable? = null
    ) : CommunityRepository {

        val requestedPages = mutableListOf<Int>()
        var toggledMemberId: MemberId? = null
        private val likedMemberIds = mutableSetOf<MemberId>()

        override suspend fun getMembersPage(page: Int): CommunityPage<CommunityMember> {
            requestedPages += page
            failure?.let { throw it }
            return pages[page] ?: CommunityPage(page = page, items = emptyList())
        }

        override suspend fun toggleLike(memberId: MemberId): Boolean {
            toggledMemberId = memberId
            return if (memberId in likedMemberIds) {
                likedMemberIds.remove(memberId)
                false
            } else {
                likedMemberIds.add(memberId)
                true
            }
        }
    }
}
