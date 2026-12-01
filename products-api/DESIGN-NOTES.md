# Tutorial 7 design notes

The constructor in `ProductService.java` applies dependency inversion by accepting the `ProductRepository` interface.
A unit test can pass a fake repository to that constructor and check how the service handles a missing product without starting Spring.
Switching to database storage would require a new `ProductRepository` implementation and Spring bean configuration, so the same service and controller would work with either storage option.
