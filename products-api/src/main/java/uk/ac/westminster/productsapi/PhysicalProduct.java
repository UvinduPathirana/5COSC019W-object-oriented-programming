package uk.ac.westminster.productsapi;

// A PhysicalProduct IS-A Product because it has an id, name and price and can be sold like any other product.
// A ShoppingCart is NOT a Product: it HAS products (HAS-A), but you can't sell a cart, so it should hold a List<Product> instead of extending Product.
public class PhysicalProduct extends Product implements Discountable{
    private double weightKg;
    private String dimensions;
    private double discountedPrice;

    public PhysicalProduct(){}

    public PhysicalProduct(Long id, String name, double price, double weightKg, String dimensions){
        super(id, name, price);
        this.weightKg = weightKg;
        this.dimensions = dimensions;
        this.discountedPrice = price;
    }

    @Override
    public String getSummary(){
        return "Physical: " + getName() + " | Weight: " + weightKg + "kg";
    }

    @Override
    public void applyDiscount(double rate){
        // shipping is never discounted so max 20%
        double capped = Math.min(rate, 0.20);
        this.discountedPrice = getPrice() * (1 - capped);
    }

    @Override
    public double getDiscountedPrice(){
        return discountedPrice;
    }

    public double getWeightKg(){
        return weightKg;
    }

    public String getDimensions(){
        return dimensions;
    }
}
