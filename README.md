# Architecture Notes

I use a domain-driven structure with three main areas:

* `domain`: business models, repository contracts, and use cases
* `data`: API, local persistence, DTOs, mappers, and repository implementations
* `presentation`: Compose UI, MVI state, ViewModel, and UI models

## Domain layer

The domain layer contains the main business rules of the community feature.

For this project, I kept the domain layer small and focused. It contains:

* CommunityMember: the main business model for a community member
* MemberId: a small value class to avoid using raw primitive IDs everywhere
* CommunityPage: a simple model for paginated data
* CommunityRepository: the contract that the rest of the app depends on
* use cases for loading members and toggling the liked state

The liked state is part of CommunityMember because the UI needs to show each member with their current reaction state.
I also added `isNew` as a derived property from `referenceCount == 0`, because the challenge defines members with `referenceCnt = 0` as new members. Keeping this rule in the domain model makes the meaning clearer than checking `referenceCount == 0` in different places.


## Data layer

The data layer is responsible for getting community data and preparing it for the rest of the app.

In this step, I added the real remote API layer using Retrofit.

`https://tandem2019.web.app/api/community_{page}.json`

The remote API response is represented as DTO models inside the data layer. These DTOs are mapped into domain models before leaving the repository, so the domain and presentation layers do not depend on the API response format.

The data layer currently contains:

* Retrofit API interface
* remote data source
* DTO models
* DTO-to-domain mapper
* repository implementation
* Hilt modules for wiring network, API, data sources, repository, and use cases

The repository is responsible for combining remote community data with local liked-state data. This keeps the rest of the app simple because it receives a clean `CommunityMember` domain model with `isLiked` already resolved.

Liked-state persistence uses Jetpack DataStore Preferences. Only liked member IDs are stored locally, as strings inside `community_preferences`; the remote API remains the source of truth for member profile data. The DataStore local data source converts those strings back to `MemberId` values and ignores invalid stored IDs safely.

Hilt is used only for dependency wiring. The business logic is still kept inside domain and data classes, so the code remains easy to test with fake implementations.

## Presentation layer

The presentation layer uses a small MVI-style flow. Compose sends `CommunityIntent` values, `CommunityViewModel` owns the `CommunityState`, and the UI renders that state without knowing about Retrofit, DataStore, DTOs, or repository implementations.

Pagination state stays inside the ViewModel. The screen only watches scroll position and asks for `LoadNextPage` when the user gets close to the bottom. The ViewModel depends on domain use cases, so domain-to-UI mapping stays in presentation and API-to-domain mapping stays in data.
