package arash.aghelifar.tandem.community.presentation

import arash.aghelifar.tandem.community.domain.model.MemberId

data class CommunityMemberUiModel(
    val id: MemberId,
    val firstName: String,
    val topic: String,
    val pictureUrl: String?,
    val nativeLanguages: String,
    val learningLanguages: String,
    val referenceCount: Int,
    val isNew: Boolean,
    val isLiked: Boolean
)
