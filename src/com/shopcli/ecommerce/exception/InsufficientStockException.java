package com.shopcli.ecommerce.exception;

import com.shopcli.ecommerce.model.Product;

public class InsufficientStockException extends Exception {
	public InsufficientStockException(Product p) {
		super("Insufficent stock for product. " + p.toString() + " Reduce quantity or remove the product from cart.");
	}
}
