package arash.aghelifar.tandem.community.domain.model

import org.junit.Assert.*
import org.junit.Test

class MemberIdTest {

    @Test
    fun memberIDShouldAcceptPositiveValue(){
        val memberId = MemberId(1)
        assertEquals(1,memberId.value)
    }

    @Test
    fun `member id should not accept zero`() {
        assertThrows(IllegalArgumentException::class.java) {
            MemberId(0)
        }
    }

    @Test
    fun `member id should not accept negative value`() {
        assertThrows(IllegalArgumentException::class.java) {
            MemberId(-1)
        }
    }
}