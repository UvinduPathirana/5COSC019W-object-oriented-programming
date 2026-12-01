# Tutorial 8 testing notes

`DigitalProductTest` covers valid and negative price changes and the 0–20% discount boundaries, while `InMemoryProductRepositoryTest` checks ID assignment, missing IDs, and deletion.
`ProductServiceTest` uses a Mockito repository so its failures point to service behavior such as sending a delete for a missing product.
JaCoCo measured 100% line coverage for `ProductService` (15 of 15 lines), and the automated suite leaves the repository's occupied-ID skip and the digital product's JSON construction path uncovered.
