package arash.aghelifar.tandem.community.domain.model

data class CommunityMember(
    val id: MemberId,
    val firstName: String,
    val topic: String?,
    val pictureUrl: String?,
    val nativeLanguages: List<String>,
    val learningLanguages: List<String>,
    val referenceCount: Int,
    val isLiked: Boolean
) {
    val isNew: Boolean
        get() = referenceCount == 0
}