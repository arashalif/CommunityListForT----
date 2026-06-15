package arash.aghelifar.tandem.community.presentation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import arash.aghelifar.tandem.community.domain.model.MemberId
import arash.aghelifar.tandem.community.ui.theme.TandemCommunityTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CommunityScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun tappingMemberCardShouldSendToggleLikeIntent() {
        val memberId = MemberId(1)
        val intents = mutableListOf<CommunityIntent>()

        composeRule.setContent {
            TandemCommunityTheme {
                CommunityScreen(
                    state = CommunityState(
                        members = listOf(
                            CommunityMemberUiModel(
                                id = memberId,
                                firstName = "Arash",
                                topic = "English practice",
                                pictureUrl = null,
                                nativeLanguages = "FA",
                                learningLanguages = "EN",
                                referenceCount = 1,
                                isNew = false,
                                isLiked = false
                            )
                        ),
                        isEndReached = true
                    ),
                    onIntent = intents::add
                )
            }
        }

        composeRule
            .onNodeWithText("Arash")
            .assertIsDisplayed()
            .performClick()

        assertEquals(
            listOf(CommunityIntent.ToggleLike(memberId)),
            intents
        )
    }
}
