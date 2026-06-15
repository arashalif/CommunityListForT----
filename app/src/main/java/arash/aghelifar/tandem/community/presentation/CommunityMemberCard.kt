package arash.aghelifar.tandem.community.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import arash.aghelifar.tandem.community.R
import arash.aghelifar.tandem.community.ui.theme.AccentAqua
import arash.aghelifar.tandem.community.ui.theme.AccentOrange
import arash.aghelifar.tandem.community.ui.theme.AvatarBackground
import arash.aghelifar.tandem.community.ui.theme.TextMuted
import arash.aghelifar.tandem.community.ui.theme.TextPrimary
import arash.aghelifar.tandem.community.ui.theme.TextSecondary
import coil.compose.AsyncImage

@Composable
fun CommunityMemberCard(
    member: CommunityMemberUiModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 156.dp)
            .background(Color.White)
            .clickable(onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 16.dp),
        verticalAlignment = Alignment.Top
    ) {
        Avatar(member = member)

        Spacer(modifier = Modifier.width(14.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 122.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = member.firstName,
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    if (member.isNew) {
                        NewChip()
                    } else if (member.referenceCount > 0) {
                        Text(
                            text = member.referenceCount.toString(),
                            style = MaterialTheme.typography.labelSmall,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                if (member.topic.isNotBlank()) {
                    Text(
                        text = member.topic,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        lineHeight = 22.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Bottom
            ) {
                LanguageLabel(
                    label = stringResource(R.string.community_label_native),
                    value = member.nativeLanguages,
                    modifier = Modifier.weight(5f)
                )

                Spacer(modifier = Modifier.width(8.dp))

                LanguageLabel(
                    label = stringResource(R.string.community_label_learns),
                    value = member.learningLanguages,
                    modifier = Modifier.weight(5f)
                )

                Spacer(modifier = Modifier.weight(1f))

                ThumbIcon(isLiked = member.isLiked)
            }
        }
    }
}

@Composable
private fun LanguageLabel(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
            color = TextPrimary,
            fontWeight = FontWeight.Black,
            letterSpacing = 0.sp
        )

        Text(
            text = value.uppercase(),
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
            color = TextMuted,
            letterSpacing = 0.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}


@Composable
private fun Avatar(member: CommunityMemberUiModel) {
    Box(
        modifier = Modifier
            .size(122.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(AvatarBackground),
        contentAlignment = Alignment.Center
    ) {
        if (member.pictureUrl.isNullOrBlank()) {
            Text(
                text = member.firstName.firstOrNull()?.uppercase().orEmpty(),
                style = MaterialTheme.typography.headlineMedium,
                color = TextSecondary,
                fontWeight = FontWeight.Bold
            )
        } else {
            AsyncImage(
                model = member.pictureUrl,
                contentDescription = stringResource(
                    R.string.community_member_profile_picture,
                    member.firstName
                ),
                modifier = Modifier.matchParentSize(),
                contentScale = ContentScale.Crop
            )
        }
    }
}


@Composable
private fun NewChip() {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = AccentAqua
    ) {
        Text(
            text = stringResource(R.string.community_badge_new),
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
            style = MaterialTheme.typography.labelMedium,
            color = Color.White,
            fontWeight = FontWeight.Black,
            letterSpacing = 0.sp
        )
    }
}

@Composable
private fun ThumbIcon(isLiked: Boolean) {
    Icon(
        painter = painterResource(id = R.drawable.ic_thumb_up),
        contentDescription = stringResource(
            if (isLiked) R.string.community_member_liked
            else R.string.community_member_not_liked
        ),
        modifier = Modifier.size(18.dp),
        tint = if (isLiked) AccentOrange else TextPrimary
    )
}

