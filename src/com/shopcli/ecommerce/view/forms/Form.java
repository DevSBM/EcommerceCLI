package com.shopcli.ecommerce.view.forms;

import java.util.Scanner;

import com.shopcli.ecommerce.view.forms.utils.InputHelper;

public interface Form <T> {
	Scanner sc = new Scanner(System.in);
	InputHelper input = new InputHelper(sc);
	
	public T collectDetails();
}
