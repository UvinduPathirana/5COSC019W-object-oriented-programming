package uk.ac.westminster.productsapi;

public interface Discountable {

	// no bodies, no fields - any class that implements this has to provide both
	void applyDiscount(double rate);

	double getDiscountedPrice();

}
