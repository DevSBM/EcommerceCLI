package com.shopcli.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.shopcli.ecommerce.exception.ProductNotFoundException;
import com.shopcli.ecommerce.model.Product;

// Manages product data 
public class ProductRepository {
	private static Map<Integer, Product> productsMap = new HashMap<Integer, Product>();
	private static int PRODUCT_COUNT=0;
	
	// Adds a new product and assigns it a unique ID.
	public void addProduct(Product newProduct) {
		PRODUCT_COUNT+=1;
		
		newProduct.setProductId(PRODUCT_COUNT);
		
		productsMap.put(newProduct.getProductId(), newProduct);
	}
	
	// Returns all available products.
	public List<Product> getAllProducts(){
		return new ArrayList<>(productsMap.values());
	}
	
	// Finds a product using its ID.
	public Product getProductById(int productId) throws ProductNotFoundException {
		Product existingProduct = productsMap.get(productId);
		
		if(existingProduct==null) {
			throw new ProductNotFoundException();
		}
		
		return existingProduct;
	}
	
	
	// Removes a product
	public void removeProduct(Product p) throws ProductNotFoundException {
		Product existingProduct = productsMap.get(p.getProductId());
		if(existingProduct!=null) {
			productsMap.remove(p.getProductId());
		}
		else {
			throw new ProductNotFoundException();
		}
	}
	
	
	// Updates the name of an existing product.
	public void updateProductName(Product p,String newName) throws ProductNotFoundException {
		Product existingProduct = productsMap.get(p.getProductId());
		if(existingProduct!=null) {
			existingProduct.setProductName(newName);
		}
		else {
			throw new ProductNotFoundException();
		}
	}
	
	// Updates the brand of an existing product.
	public void updateProductBrand(Product p,String newBrandName) throws ProductNotFoundException {
		Product existingProduct = productsMap.get(p.getProductId());
		if(existingProduct!=null) {
			existingProduct.setBrand(newBrandName);
		}
		else {
			throw new ProductNotFoundException();
		}
	}
	
	// Updates the category of an existing product.
	public void updateProductCategory(Product p,String newCategory) throws ProductNotFoundException {
		Product existingProduct = productsMap.get(p.getProductId());
		if(existingProduct!=null) {
			existingProduct.setCategory(newCategory);
		}
		else {
			throw new ProductNotFoundException();
		}
	}
	
	// Updates the price of an existing product.
	public void updateProductPrice(Product p,double newPrice) throws ProductNotFoundException {
		Product existingProduct = productsMap.get(p.getProductId());
		if(existingProduct!=null) {
			existingProduct.setPrice(newPrice);
		}
		else {
			throw new ProductNotFoundException();
		}
	}

	// Updates the available quantity of a product.
	public void updateProductQuantity(Product p,int newQuantity) throws ProductNotFoundException  {
		Product existingProduct = productsMap.get(p.getProductId());
		if(existingProduct!=null) {
			existingProduct.setQuantity(newQuantity);
		}
		else {
			throw new ProductNotFoundException();
		}
	}

	// Searches for a product using its ID.
	public Product searchProductById(int productId) {
		return productsMap.get(productId);
	}
	
	// Finds products belonging to a specific category.
	public List<Product> searchProductsByCategory(String category) {
		List<Product> result = new ArrayList<Product>();
		
		for(Product p: productsMap.values()) {
			if(p.getCategory().toLowerCase().equals(category.toLowerCase())) {
				result.add(p);
			}
		}
		
		return result;
	}

	
	// Finds products whose names contain the given text.
	public List<Product> searchProductsByName(String name) {
		List<Product> result = new ArrayList<Product>();
		
		for(Product p: productsMap.values()) {
			if(p.getProductName().toLowerCase().contains(name.toLowerCase())) {
				result.add(p);
			}
		}
		
		return result;
	}
	
	// Finds products belonging to a specific brand.
	public List<Product> searchProductsByBrandName(String name) {
		List<Product> result = new ArrayList<Product>();
		
		for(Product p: productsMap.values()) {
			if(p.getBrand().toLowerCase().equals(name.toLowerCase())) {
				result.add(p);
			}
		}
		
		return result;
	}
	
	// Returns products within the given price range.
	public List<Product> getProductsInRange(int startingPrice,int endingPrice) {
		List<Product> result = new ArrayList<Product>();
		
		for(Product p: productsMap.values()) {
			if(p.getPrice()>=startingPrice && p.getPrice()<=endingPrice) {
				result.add(p);
			}
		}
		
		return result;
	}
}
