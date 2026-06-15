package arash.aghelifar.tandem.community

import arash.aghelifar.tandem.community.data.CommunityRepositoryImplTest
import arash.aghelifar.tandem.community.data.local.DataStoreCommunityLocalDataSourceTest
import arash.aghelifar.tandem.community.data.mapper.CommunityMemberDtoMapperTest
import arash.aghelifar.tandem.community.data.remote.CommunityApiTest
import arash.aghelifar.tandem.community.data.remote.RetrofitCommunityRemoteDataSourceTest
import arash.aghelifar.tandem.community.domain.model.CommunityMemberTest
import arash.aghelifar.tandem.community.domain.model.CommunityPageTest
import arash.aghelifar.tandem.community.domain.model.MemberIdTest
import arash.aghelifar.tandem.community.domain.usecase.GetCommunityMembersPageUseCaseTest
import arash.aghelifar.tandem.community.domain.usecase.ToggleMemberLikeUseCaseTest
import arash.aghelifar.tandem.community.presentation.CommunityViewModelTest
import org.junit.runner.RunWith
import org.junit.runners.Suite

@RunWith(Suite::class)
@Suite.SuiteClasses(
    ExampleUnitTest::class,
    CommunityRepositoryImplTest::class,
    DataStoreCommunityLocalDataSourceTest::class,
    CommunityMemberDtoMapperTest::class,
    CommunityApiTest::class,
    RetrofitCommunityRemoteDataSourceTest::class,
    CommunityMemberTest::class,
    CommunityPageTest::class,
    MemberIdTest::class,
    GetCommunityMembersPageUseCaseTest::class,
    ToggleMemberLikeUseCaseTest::class,
    CommunityViewModelTest::class
)
class AllUnitTests
