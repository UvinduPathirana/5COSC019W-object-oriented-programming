package uk.ac.westminster.productsapi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DigitalProductTest {

	private DigitalProduct ebook;

	@BeforeEach
	void setUp() {
		ebook = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
	}

	@Test
	void shouldUpdatePriceWhenValid() {
		ebook.setPrice(7.49);

		assertEquals(7.49, ebook.getPrice(), 0.001);
	}

	@Test
	void shouldRejectNegativePrice() {
		assertThrows(IllegalArgumentException.class, () -> ebook.setPrice(-0.01));
		assertEquals(9.99, ebook.getPrice(), 0.001);
	}

	@Test
	void shouldApplyTenPercentDiscount() {
		ebook.applyDiscount(0.10);

		assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
	}

	@Test
	void shouldAcceptZeroDiscount() {
		ebook.applyDiscount(0);

		assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
	}

	@Test
	void shouldAcceptTwentyPercentDiscount() {
		ebook.applyDiscount(0.20);

		assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
	}

	@Test
	void shouldRejectNegativeDiscount() {
		assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(-0.01));
	}

	@Test
	void shouldRejectDiscountAboveTwentyPercent() {
		assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(0.21));
	}

	@Test
	void shouldKeepPriceAfterRejectingDiscount() {
		assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(0.21));

		assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
	}

}
