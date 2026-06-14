package arash.aghelifar.tandem.community.data.di

import arash.aghelifar.tandem.community.data.CommunityRepositoryImpl
import arash.aghelifar.tandem.community.data.local.CommunityLocalDataSource
import arash.aghelifar.tandem.community.data.local.InMemoryCommunityLocalDataSource
import arash.aghelifar.tandem.community.data.remote.CommunityRemoteDataSource
import arash.aghelifar.tandem.community.data.remote.RetrofitCommunityRemoteDataSource
import arash.aghelifar.tandem.community.domain.repository.CommunityRepository
import dagger.Binds
import dagger.Module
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
        dataSource: InMemoryCommunityLocalDataSource
    ): CommunityLocalDataSource

    @Binds
    @Singleton
    abstract fun bindCommunityRepository(
        repository: CommunityRepositoryImpl
    ): CommunityRepository
}
