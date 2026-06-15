package arash.aghelifar.tandem.community.presentation

import arash.aghelifar.tandem.community.domain.model.CommunityMember

fun CommunityMember.toUiModel(): CommunityMemberUiModel {
    return CommunityMemberUiModel(
        id = id,
        firstName = firstName,
        topic = topic.orEmpty(),
        pictureUrl = pictureUrl,
        nativeLanguages = nativeLanguages.joinToString(", "),
        learningLanguages = learningLanguages.joinToString(", "),
        referenceCount = referenceCount,
        isNew = isNew,
        isLiked = isLiked
    )
}
