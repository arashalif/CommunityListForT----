package arash.aghelifar.tandem.community.domain.model

data class CommunityPage<T>(
    val page: Int,
    val items: List<T>,
    val pageSize: Int = 20
) {
    val isLastPage: Boolean
        get() = items.size < pageSize
}