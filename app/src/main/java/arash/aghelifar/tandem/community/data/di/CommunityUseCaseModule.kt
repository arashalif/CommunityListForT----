package arash.aghelifar.tandem.community.data.di

import arash.aghelifar.tandem.community.domain.repository.CommunityRepository
import arash.aghelifar.tandem.community.domain.usecase.GetCommunityMembersPageUseCase
import arash.aghelifar.tandem.community.domain.usecase.ToggleMemberLikeUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object CommunityUseCaseModule {

    @Provides
    fun provideGetCommunityMembersPageUseCase(
        repository: CommunityRepository
    ): GetCommunityMembersPageUseCase {
        return GetCommunityMembersPageUseCase(repository)
    }

    @Provides
    fun provideToggleMemberLikeUseCase(
        repository: CommunityRepository
    ): ToggleMemberLikeUseCase {
        return ToggleMemberLikeUseCase(repository)
    }
}
