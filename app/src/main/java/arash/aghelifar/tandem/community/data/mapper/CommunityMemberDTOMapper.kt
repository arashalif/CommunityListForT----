package arash.aghelifar.tandem.community.data.mapper

import arash.aghelifar.tandem.community.data.remote.dto.CommunityMemberDto
import arash.aghelifar.tandem.community.domain.model.CommunityMember
import arash.aghelifar.tandem.community.domain.model.MemberId

fun CommunityMemberDto.toDomain(isLiked: Boolean): CommunityMember {
    return CommunityMember(
        id = MemberId(id),
        firstName = firstName,
        topic = topic,
        pictureUrl = pictureUrl,
        nativeLanguages = natives,
        learningLanguages = learns,
        referenceCount = referenceCnt,
        isLiked = isLiked
    )
}
