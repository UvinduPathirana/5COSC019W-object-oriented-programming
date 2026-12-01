package uk.ac.westminster.productsapi;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.productsapi.exception.ProductNotFoundException;
import uk.ac.westminster.productsapi.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

	@Mock
	private ProductRepository repository;

	@InjectMocks
	private ProductService service;

	private final Product ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
	private final Product monitor = new PhysicalProduct(2L, "Monitor", 249.99, 5.4, "60x40");

	@Test
	void shouldReturnAllProducts() {
		when(repository.findAll()).thenReturn(List.of(ebook, monitor));

		List<Product> products = service.getAllProducts();

		assertEquals(List.of(ebook, monitor), products);
	}

	@Test
	void shouldReturnSummaryForEachProductType() {
		when(repository.findAll()).thenReturn(List.of(ebook, monitor));

		List<String> summaries = service.getAllSummaries();

		assertEquals(List.of("Digital: E-book | Download: /dl/1", "Physical: Monitor | Weight: 5.4kg"), summaries);
	}

	@Test
	void shouldReturnProductById() {
		when(repository.findById(1L)).thenReturn(Optional.of(ebook));

		Product product = service.getProductById(1L);

		assertEquals("E-book", product.getName());
		assertEquals(9.99, product.getPrice(), 0.001);
	}

	@Test
	void shouldThrowExceptionWhenProductNotFound() {
		when(repository.findById(99L)).thenReturn(Optional.empty());

		assertThrows(ProductNotFoundException.class, () -> service.getProductById(99L));
	}

	@Test
	void shouldSaveNewProduct() {
		Product notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);
		Product saved = new DigitalProduct(3L, "Course notes", 4.99, "/dl/2", 1.1);
		when(repository.save(notes)).thenReturn(saved);

		Product result = service.addProduct(notes);

		verify(repository).save(notes);
		assertSame(saved, result);
	}

	@Test
	void shouldDeleteProductWhenFound() {
		when(repository.findById(1L)).thenReturn(Optional.of(ebook));

		service.deleteProduct(1L);

		verify(repository).delete(1L);
	}

	@Test
	void shouldNotDeleteWhenProductMissing() {
		when(repository.findById(99L)).thenReturn(Optional.empty());

		assertThrows(ProductNotFoundException.class, () -> service.deleteProduct(99L));
		verify(repository, never()).delete(any());
	}

}
