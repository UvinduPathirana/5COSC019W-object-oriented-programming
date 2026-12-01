package uk.ac.westminster.productsapi.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.productsapi.DigitalProduct;
import uk.ac.westminster.productsapi.PhysicalProduct;
import uk.ac.westminster.productsapi.Product;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryProductRepository implements ProductRepository {

	private final Map<Long, Product> store = new LinkedHashMap<>();
	private long nextId = 1L;

	public InMemoryProductRepository() {
		save(new DigitalProduct(null, "Clean Code (E-book)", 29.99,
				"/downloads/clean-code.pdf", 4.2));
		save(new PhysicalProduct(null, "27-inch Monitor", 249.99,
				5.4, "61cm x 41cm x 18cm"));
	}

	@Override
	public synchronized List<Product> findAll() {
		return new ArrayList<>(store.values());
	}

	@Override
	public synchronized Optional<Product> findById(Long id) {
		return Optional.ofNullable(store.get(id));
	}

	@Override
	public synchronized Product save(Product product) {
		if (product.getId() == null) {
			while (store.containsKey(nextId)) {
				nextId++;
			}
			product.setId(nextId);
			nextId++;
		}
		store.put(product.getId(), product);
		return product;
	}

	@Override
	public synchronized void delete(Long id) {
		store.remove(id);
	}

}
