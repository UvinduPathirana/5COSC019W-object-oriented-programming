package uk.ac.westminster.productsapi;

public class DigitalProduct extends Product {

	private String downloadUrl;
	private double fileSizeMB;

	// no-arg constructor — Jackson needs this to build
	// an object from an incoming JSON request body
	public DigitalProduct() {
	}

	public DigitalProduct(Long id, String name, double price,
			String downloadUrl, double fileSizeMB) {
		super(id, name, price); // MUST be the first statement
		this.downloadUrl = downloadUrl;
		this.fileSizeMB = fileSizeMB;
	}

	@Override
	public String getSummary() {
		return "Digital: " + getName()
				+ " | Download: " + downloadUrl;
	}

	public String getDownloadUrl() {
		return downloadUrl;
	}

	public double getFileSizeMB() {
		return fileSizeMB;
	}

}
