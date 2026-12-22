package com.shopcli.ecommerce.model;

public class Product {
	private int id, quantity;
	private String productName, category, brand;
	private double price;
	
	public Product(int id, String productName, String category,
            String brand, double price, int quantity) {
		super();
		this.id = id;
		this.productName = productName;
		this.category = category;
		this.brand = brand;
		this.quantity = quantity;
		this.price = price;
	}
	
	public int getProductId() {
		return id;
	}

	public int getQuantity() {
		return quantity;
	}

	public String getProductName() {
		return productName;
	}

	public String getCategory() {
		return category;
	}

	public String getBrand() {
		return brand;
	}

	public double getPrice() {
		return price;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	public void setProductId(int productId) {
		this.id = productId;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", quantity=" + quantity + ", productName=" + productName + ", category="
				+ category + ", brand=" + brand + ", price=" + price + "]";
	}
}
