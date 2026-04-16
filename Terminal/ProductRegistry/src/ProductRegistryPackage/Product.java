package ProductRegistryPackage;

public class Product {
	private String name;
	private float price;

	public Product(String name, float price) {
		this.name  = name;
		this.price = price;
	}

	public float getPrice() {
		return this.price;
	}

	public String getProductInformation() {
		return String.format("Product: %s costs $%.2f", this.name, this.price);
	}
}
