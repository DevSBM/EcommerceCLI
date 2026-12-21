package com.shopcli.ecommerce.view.forms.product;

import com.shopcli.ecommerce.view.forms.Form;

public class DeleteProductForm implements Form<Integer> {

	@Override
	public Integer collectDetails() {
		int productId = input.readInt("Enter product id to delete: ");
		return productId;
	}

}
