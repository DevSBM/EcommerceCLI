package com.shopcli.ecommerce.validation.common;

import java.util.function.Predicate;

public class EmailValidation {
	private EmailValidation() {}

    public static final Predicate<String> VALID_EMAIL =
            email -> email != null &&
                    email.matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
                    );
}
