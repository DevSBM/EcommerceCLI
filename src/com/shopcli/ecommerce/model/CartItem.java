package com.shopcli.ecommerce.model;

public class CartItem {
	private int productId,quantity;
	
	public CartItem(int productId,int quantity) {
		super();
		this.productId = productId;
		this.quantity = quantity;
	}
	public int getProductId() {
		return productId;
	}
	public int getQuantity() {
		return quantity;
	}
	
	
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	@Override
	public String toString() {
		return "CartItem [productId=" + productId + ", quantity=" + quantity + "]";
	}	
}
