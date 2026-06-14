package arash.aghelifar.tandem.community.data.local

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import arash.aghelifar.tandem.community.domain.model.MemberId
import java.io.File
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class DataStoreCommunityLocalDataSourceTest {

    private lateinit var dataSource: DataStoreCommunityLocalDataSource
    private lateinit var dataStoreFile: File
    private lateinit var dataStoreScope: CoroutineScope

    @Before
    fun setup() {
        dataStoreFile = File.createTempFile("community_preferences", ".preferences_pb")
        dataStoreFile.delete()
        dataStoreScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

        val dataStore = PreferenceDataStoreFactory.create(
            scope = dataStoreScope,
            produceFile = { dataStoreFile }
        )

        dataSource = DataStoreCommunityLocalDataSource(dataStore)
    }

    @After
    fun tearDown() {
        dataStoreScope.cancel()
        dataStoreFile.delete()
    }

    @Test
    fun getLikedMemberIdsShouldReturnEmptySetByDefault() = runTest {
        val result = dataSource.getLikedMemberIds()

        assertEquals(emptySet<MemberId>(), result)
    }

    @Test
    fun toggleLikeShouldPersistLikedMemberId() = runTest {
        dataSource.toggleLike(MemberId(1))

        val result = dataSource.getLikedMemberIds()

        assertEquals(setOf(MemberId(1)), result)
    }

    @Test
    fun toggleLikeShouldRemoveAlreadyLikedMemberId() = runTest {
        dataSource.toggleLike(MemberId(1))
        dataSource.toggleLike(MemberId(1))

        val result = dataSource.getLikedMemberIds()

        assertEquals(emptySet<MemberId>(), result)
    }

    @Test
    fun toggleLikeShouldReturnTrueWhenMemberBecomesLiked() = runTest {
        val result = dataSource.toggleLike(MemberId(1))

        assertTrue(result)
    }

    @Test
    fun toggleLikeShouldReturnFalseWhenMemberBecomesUnliked() = runTest {
        dataSource.toggleLike(MemberId(1))

        val result = dataSource.toggleLike(MemberId(1))

        assertFalse(result)
    }
}
