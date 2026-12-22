package com.shopcli.ecommerce.validation.common;

import java.util.function.Predicate;

public class StringValidation {
	private StringValidation() {}

    public static final Predicate<String> NOT_EMPTY =
            value -> value != null && !(value.trim().length()==0);
    
    public static final Predicate<String> MIN_LENGTH_3 = value -> value != null && value.trim().length() >= 3;

    public static final Predicate<String> MAX_LENGTH_100 = value -> value != null && value.trim().length() <= 100;
}
