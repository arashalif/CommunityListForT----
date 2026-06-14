package arash.aghelifar.tandem.community.domain.model

import org.junit.Assert.*
import org.junit.Test

class CommunityMemberTest {

    @Test
    fun memeberShouldBeNewWhenRefrenceCountIsZero(){
        val member = createMember(referenceCount = 0)
        assertTrue(member.isNew)
    }

    @Test
    fun memeberShouldNotBeNewWhenRefrenceCountIsNotZero(){
        val member = createMember(referenceCount = 3)
        assertFalse(member.isNew)
    }

    private fun createMember(
        referenceCount: Int
    ): CommunityMember {
        return CommunityMember(
            id = MemberId(1),
            firstName = "Arash",
            topic = "I want to practice English",
            pictureUrl = null,
            nativeLanguages = listOf("fa"),
            learningLanguages = listOf("en"),
            referenceCount = referenceCount,
            isLiked = false
        )
    }

}