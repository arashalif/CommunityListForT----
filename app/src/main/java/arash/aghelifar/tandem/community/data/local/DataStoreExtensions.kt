package arash.aghelifar.tandem.community.data.local

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore

val Context.communityDataStore by preferencesDataStore(
    name = "community_preferences"
)
