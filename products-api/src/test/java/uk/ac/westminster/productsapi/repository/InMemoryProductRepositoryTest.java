package uk.ac.westminster.productsapi.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.productsapi.DigitalProduct;
import uk.ac.westminster.productsapi.Product;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InMemoryProductRepositoryTest {

	private InMemoryProductRepository repository;

	@BeforeEach
	void setUp() {
		repository = new InMemoryProductRepository();
	}

	@Test
	void shouldAssignIdWhenSavingNewProduct() {
		Product notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);

		Product saved = repository.save(notes);

		assertNotNull(saved.getId());
		assertSame(notes, repository.findById(saved.getId()).orElseThrow());
	}

	@Test
	void shouldReturnEmptyWhenIdDoesNotExist() {
		assertTrue(repository.findById(99L).isEmpty());
	}

	@Test
	void shouldRemoveSavedProduct() {
		Product saved = repository.save(new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1));

		repository.delete(saved.getId());

		assertTrue(repository.findById(saved.getId()).isEmpty());
		assertFalse(repository.findAll().contains(saved));
	}

}
