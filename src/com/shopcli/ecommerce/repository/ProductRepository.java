package com.shopcli.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.shopcli.ecommerce.exception.ProductNotFoundException;
import com.shopcli.ecommerce.model.Product;

public class ProductRepository {
	private static Map<Integer, Product> productsMap = new HashMap<Integer, Product>();
	private static int PRODUCT_COUNT=0;
	
	public void addProduct(Product newProduct) {
		PRODUCT_COUNT+=1;
		
		newProduct.setProductId(PRODUCT_COUNT);
		
		productsMap.put(newProduct.getProductId(), newProduct);
	}
	
	public List<Product> getAllProducts(){
		return new ArrayList<>(productsMap.values());
	}
	
	public Product getProductById(int productId) throws ProductNotFoundException {
		Product existingProduct = productsMap.get(productId);
		
		if(existingProduct==null) {
			throw new ProductNotFoundException();
		}
		
		return existingProduct;
	}
	
	public void removeProduct(Product p) throws ProductNotFoundException {
		Product existingProduct = productsMap.get(p.getProductId());
		if(existingProduct!=null) {
			productsMap.remove(p.getProductId());
		}
		else {
			throw new ProductNotFoundException();
		}
	}
	
	public void updateProductName(Product p,String newName) throws ProductNotFoundException {
		Product existingProduct = productsMap.get(p.getProductId());
		if(existingProduct!=null) {
			existingProduct.setProductName(newName);
		}
		else {
			throw new ProductNotFoundException();
		}
	}
	
	public void updateProductBrand(Product p,String newBrandName) throws ProductNotFoundException {
		Product existingProduct = productsMap.get(p.getProductId());
		if(existingProduct!=null) {
			existingProduct.setBrand(newBrandName);
		}
		else {
			throw new ProductNotFoundException();
		}
	}
	
	public void updateProductCategory(Product p,String newCategory) throws ProductNotFoundException {
		Product existingProduct = productsMap.get(p.getProductId());
		if(existingProduct!=null) {
			existingProduct.setCategory(newCategory);
		}
		else {
			throw new ProductNotFoundException();
		}
	}
	
	public void updateProductPrice(Product p,double newPrice) throws ProductNotFoundException {
		Product existingProduct = productsMap.get(p.getProductId());
		if(existingProduct!=null) {
			existingProduct.setPrice(newPrice);
		}
		else {
			throw new ProductNotFoundException();
		}
	}

	public void updateProductQuantity(Product p,int newQuantity) throws ProductNotFoundException  {
		Product existingProduct = productsMap.get(p.getProductId());
		if(existingProduct!=null) {
			existingProduct.setQuantity(newQuantity);
		}
		else {
			throw new ProductNotFoundException();
		}
	}

	public Product searchProductById(int productId) {
		return productsMap.get(productId);
	}
	
	public List<Product> searchProductsByCategory(String category) {
		List<Product> result = new ArrayList<Product>();
		
		for(Product p: productsMap.values()) {
			if(p.getCategory().toLowerCase().equals(category.toLowerCase())) {
				result.add(p);
			}
		}
		
		return result;
	}

	public List<Product> searchProductsByName(String name) {
		List<Product> result = new ArrayList<Product>();
		
		for(Product p: productsMap.values()) {
			if(p.getProductName().toLowerCase().contains(name.toLowerCase())) {
				result.add(p);
			}
		}
		
		return result;
	}
	
	public List<Product> searchProductsByBrandName(String name) {
		List<Product> result = new ArrayList<Product>();
		
		for(Product p: productsMap.values()) {
			if(p.getBrand().toLowerCase().equals(name.toLowerCase())) {
				result.add(p);
			}
		}
		
		return result;
	}
	
	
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
