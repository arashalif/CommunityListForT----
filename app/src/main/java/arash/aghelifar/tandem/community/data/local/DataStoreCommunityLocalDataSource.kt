package arash.aghelifar.tandem.community.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import arash.aghelifar.tandem.community.domain.model.MemberId
import javax.inject.Inject
import kotlinx.coroutines.flow.first

class DataStoreCommunityLocalDataSource @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : CommunityLocalDataSource {

    override suspend fun getLikedMemberIds(): Set<MemberId> {
        val storedIds = dataStore.data.first()[LIKED_MEMBER_IDS].orEmpty()

        return storedIds.mapNotNull { storedId ->
            storedId.toLongOrNull()?.let { id ->
                runCatching { MemberId(id) }.getOrNull()
            }
        }.toSet()
    }

    override suspend fun toggleLike(memberId: MemberId): Boolean {
        var isLiked = false

        dataStore.edit { preferences ->
            val memberIdValue = memberId.value.toString()
            val currentIds = preferences[LIKED_MEMBER_IDS].orEmpty()

            val updatedIds = if (memberIdValue in currentIds) {
                isLiked = false
                currentIds - memberIdValue
            } else {
                isLiked = true
                currentIds + memberIdValue
            }

            preferences[LIKED_MEMBER_IDS] = updatedIds
        }

        return isLiked
    }

    private companion object {
        val LIKED_MEMBER_IDS = stringSetPreferencesKey("liked_member_ids")
    }
}
