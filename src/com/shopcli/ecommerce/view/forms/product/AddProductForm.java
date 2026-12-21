package com.shopcli.ecommerce.view.forms.product;

import com.shopcli.ecommerce.model.Product;
import com.shopcli.ecommerce.view.forms.Form;

public class AddProductForm implements Form<Product> {

    public Product collectDetails() {

    System.out.println("\n===== ADD PRODUCT =====");

    String name = input.readString("Product name: ");
    String category = input.readString("Category: ");
    String brand = input.readString("Brand: ");
    double price = input.readDouble("Price: ");
    int quantity = input.readInt("Quantity: ");

    return new Product(
        0,
        name,
        category,
        brand,
        price,
        quantity
    );
    }
    
}