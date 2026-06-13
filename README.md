# Architecture Notes

I use a domain-driven structure with three main areas:

* `domain`: business models, repository contracts, and use cases
* `data`: API, local persistence, DTOs, mappers, and repository implementations
* `presentation`: Compose UI, MVI state, ViewModel, and UI models

