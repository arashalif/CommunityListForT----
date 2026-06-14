package arash.aghelifar.tandem.community.data.remote

data class CommunityMemberDto(
    val id: Long,
    val firstName: String,
    val topic: String? = null,
    val pictureUrl: String? = null,
    val natives: List<String> = emptyList(),
    val learns: List<String> = emptyList(),
    val referenceCnt: Int = 0
)
