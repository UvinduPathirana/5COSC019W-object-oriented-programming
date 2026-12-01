package uk.ac.westminster.productsapi;

import org.springframework.stereotype.Service;
import uk.ac.westminster.productsapi.exception.ProductNotFoundException;
import uk.ac.westminster.productsapi.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

	private final ProductRepository repository;

	public ProductService(ProductRepository repository) {
		this.repository = repository;
	}

	public List<Product> getAllProducts() {
		return repository.findAll();
	}

	public List<String> getAllSummaries() {
		List<String> summaries = new ArrayList<>();
		for (Product product : repository.findAll()) {
			summaries.add(product.getSummary());
		}
		return summaries;
	}

	public Product getProductById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new ProductNotFoundException(id));
	}

	public Product addProduct(Product product) {
		return repository.save(product);
	}

	public void deleteProduct(Long id) {
		getProductById(id);
		repository.delete(id);
	}

}
