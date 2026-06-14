package arash.aghelifar.tandem.community.data.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import arash.aghelifar.tandem.community.data.CommunityRepositoryImpl
import arash.aghelifar.tandem.community.data.local.CommunityLocalDataSource
import arash.aghelifar.tandem.community.data.local.DataStoreCommunityLocalDataSource
import arash.aghelifar.tandem.community.data.local.communityDataStore
import arash.aghelifar.tandem.community.data.remote.CommunityRemoteDataSource
import arash.aghelifar.tandem.community.data.remote.RetrofitCommunityRemoteDataSource
import arash.aghelifar.tandem.community.domain.repository.CommunityRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class CommunityDataModule {

    @Binds
    @Singleton
    abstract fun bindCommunityRemoteDataSource(
        dataSource: RetrofitCommunityRemoteDataSource
    ): CommunityRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindCommunityLocalDataSource(
        dataSource: DataStoreCommunityLocalDataSource
    ): CommunityLocalDataSource

    @Binds
    @Singleton
    abstract fun bindCommunityRepository(
        repository: CommunityRepositoryImpl
    ): CommunityRepository

    companion object {
        @Provides
        @Singleton
        @JvmStatic
        fun provideCommunityDataStore(
            @ApplicationContext context: Context
        ): DataStore<Preferences> {
            return context.communityDataStore
        }
    }
}
