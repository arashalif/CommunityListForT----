package arash.aghelifar.tandem.community.data.mapper

import arash.aghelifar.tandem.community.data.remote.CommunityMemberDto
import arash.aghelifar.tandem.community.domain.model.MemberId
import org.junit.Assert.*
import org.junit.Test

class CommunityMemberDtoMapperTest {

    @Test
    fun mapperShouldConvertDtoToDomainModel() {
        val dto = CommunityMemberDto(
            id = 1,
            firstName = "Arash",
            topic = "English practice",
                    pictureUrl = "https://example.com/avatar.jpg",
            natives = listOf("fa"),
            learns = listOf("en", "de"),
            referenceCnt = 5
        )

        val result = dto.toDomain(isLiked = true)

        assertEquals(MemberId(1), result.id)
        assertEquals("Arash", result.firstName)
        assertEquals("English practice", result.topic)
        assertEquals("https://example.com/avatar.jpg", result.pictureUrl)
        assertEquals(listOf("fa"), result.nativeLanguages)
        assertEquals(listOf("en", "de"), result.learningLanguages)
        assertEquals(5, result.referenceCount)
        assertTrue(result.isLiked)
        assertFalse(result.isNew)
    }

    @Test
    fun mapperShouldMarkMemberAsNewWhenReferenceCountIsZero() {
        val dto = CommunityMemberDto(
            id = 1,
            firstName = "Arash",
            referenceCnt = 0
        )

        val result = dto.toDomain(isLiked = false)

        assertTrue(result.isNew)
        assertFalse(result.isLiked)
    }

}