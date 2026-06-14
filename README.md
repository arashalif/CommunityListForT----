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
