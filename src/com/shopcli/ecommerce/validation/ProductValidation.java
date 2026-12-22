package com.shopcli.ecommerce.validation;

import java.util.function.Predicate;

import static com.shopcli.ecommerce.validation.common.StringValidation.*;

public class ProductValidation {
	private ProductValidation() {}

    public static final Predicate<String> VALID_PRODUCT_NAME = NOT_EMPTY.and(MIN_LENGTH_3).and(MAX_LENGTH_100);
}
