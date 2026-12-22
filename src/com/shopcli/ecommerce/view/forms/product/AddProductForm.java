package com.shopcli.ecommerce.view.forms.product;

import com.shopcli.ecommerce.model.Product;
import com.shopcli.ecommerce.view.forms.Form;

import static com.shopcli.ecommerce.validation.ProductValidation.*;
import static com.shopcli.ecommerce.validation.common.StringValidation.*;
import static com.shopcli.ecommerce.validation.common.NumberValidation.*;

public class AddProductForm implements Form<Product> {

    public Product collectDetails() {

    System.out.println("\n===== ADD PRODUCT =====");

    String name = input.readString("Product name: ",VALID_PRODUCT_NAME, "Product name must contain 3-100 characters.");
    String category = input.readString("Category: ",NOT_EMPTY,"Category can't be empty");
    String brand = input.readString("Brand: ",NOT_EMPTY,"Brand can't be empty");
    double price = input.readDouble("Price: ",POSITIVE_DOUBLE,"Price must be greater than 0");
    int quantity = input.readInt("Quantity: ",NON_NEGATIVE_INTEGER,"Price must be greater than 0");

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