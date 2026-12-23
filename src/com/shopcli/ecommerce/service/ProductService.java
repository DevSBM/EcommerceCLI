package com.shopcli.ecommerce.service;

import java.util.ArrayList;
import java.util.List;

import com.shopcli.ecommerce.enums.SearchProductBy;
import com.shopcli.ecommerce.exception.ProductNotFoundException;
import com.shopcli.ecommerce.model.Product;
import com.shopcli.ecommerce.repository.ProductRepository;

//Requirements
//Admin should be able to:
//1. Add a new product.
//2. View all products.
//3. Search product by ID.
//4. Search products by name.
//5. Search products by category.
//6. Update product price.
//7. Update product quantity.
//8. Delete a product

public class ProductService {
	private ProductRepository productRepository;
	
	public ProductService() {
		super();
		this.productRepository = new ProductRepository();
	}

	public void addProduct(Product product) {
		productRepository.addProduct(product);
		System.out.println(product.toString());
		System.out.println("New product is added!!");
	}
	
	public List<Product> getAllProducts() {
		return productRepository.getAllProducts();
	}
	
	public Product getProductById(int productId) throws ProductNotFoundException {
		Product p = productRepository.getProductById(productId);
		return p;
	}
	
	public List<Product> searchProducts(SearchProductBy type,String value) {
		List<Product> result = new ArrayList<>();
		
		switch(type) {
			case ID:
			{
				try {
					int productId = Integer.parseInt(value);
					result.add(productRepository.searchProductById(productId));
					
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
				break;
			}
			case NAME:
			{
				try {
					result.addAll(productRepository.searchProductsByName(value));
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
				break;
			}
			case CATEGORY:
			{
				try {
					result.addAll(productRepository.searchProductsByCategory(value));
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
				break;
			}
			case BRAND:
			{
				try {
					result.addAll(productRepository.searchProductsByBrandName(value));
				} catch (Exception e) {
					System.out.println(e.getMessage());
				}
				break;
			}
		}
		
		printProducts(result);
		return result;
	}
	
	public void printProducts(List<Product> products) {
		for(Product p: products) {
			System.out.println(p);
		}
	}
	
	
	public List<Product> searchProductsByPriceRange(int startPrice,int endPrice) {
		List<Product> result = productRepository.getProductsInRange(startPrice, endPrice);
		printProducts(result);
		
		return result;
	}
	
	public void updateProductName(Product product, String name) {
		try {
			productRepository.updateProductName(product, name);
			System.out.println("Product name updated successfully!");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public void updateProductBrand(Product product, String newBrandName) {
		try {
			productRepository.updateProductBrand(product, newBrandName);
			System.out.println("Product brand updated successfully!");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public void updateProductCategory(Product product, String category) {
		try {
			productRepository.updateProductCategory(product, category);
			System.out.println("Product category updated successfully!");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public void updateProductPrice(Product product, double price) {
		try {
			productRepository.updateProductPrice(product, price);
			System.out.println("Product price updated successfully!");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public void updateProductQuantity(Product product, int quantity) {
		try {
			productRepository.updateProductQuantity(product, quantity);
			System.out.println("Product quantity updated successfully!");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public void deleteProduct(int productId) {
		try {
			Product p = productRepository.getProductById(productId);
			productRepository.removeProduct(p);
			System.out.println("Product with id: "+p.getProductId()+" and name: "+ p.getProductName() +" is deleted");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
//	To-Do: Implement increase & decrease product quantity
}
