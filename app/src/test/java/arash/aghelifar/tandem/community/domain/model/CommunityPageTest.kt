package arash.aghelifar.tandem.community.domain.model

import org.junit.Assert.*
import org.junit.Test

class CommunityPageTest {

    @Test
    fun pageShouldBeLastPageWhenItemsAreLessThanPageSize() {
        val page = CommunityPage(
            page = 1,
            items = List(10) { it },
            pageSize = 20
        )

        assertTrue(page.isLastPage)
    }

    @Test
    fun pageShouldNotBeLastPageWhenItemsAreEqualToPageSize() {
        val page = CommunityPage(
            page = 1,
            items = List(20) { it },
            pageSize = 20
        )

        assertFalse(page.isLastPage)
    }
}