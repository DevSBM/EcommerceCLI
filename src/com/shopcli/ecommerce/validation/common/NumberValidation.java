package com.shopcli.ecommerce.validation.common;

import java.util.function.Predicate;

public class NumberValidation {
	private NumberValidation() {}

    public static final Predicate<Integer> POSITIVE_INTEGER =
            number -> number != null && number > 0;

    public static final Predicate<Integer> NON_NEGATIVE_INTEGER =
            number -> number != null && number >= 0;

    public static final Predicate<Double> POSITIVE_DOUBLE =
            number -> number != null &&
                    Double.isFinite(number) &&
                    number > 0;

}
