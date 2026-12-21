package com.shopcli.ecommerce.model;

import java.time.LocalDate;
import java.util.List;

import com.shopcli.ecommerce.enums.OrderStatus;

public class Order {
	private int orderId, customerId;
	private double totalAmount;
	private List<CartItem> cartItems;
	private OrderStatus orderStatus;
	private LocalDate orderDate;
	
	public Order(int orderId, int customerId, double totalAmount, List<CartItem> cartItems, OrderStatus orderStatus,
			LocalDate orderDate) {
		super();
		this.orderId = orderId;
		this.customerId = customerId;
		this.totalAmount = totalAmount;
		this.cartItems = cartItems;
		this.orderStatus = orderStatus;
		this.orderDate = orderDate;
	}

	public int getOrderId() {
		return orderId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public List<CartItem> getCartItems() {
		return cartItems;
	}

	public OrderStatus getOrderStatus() {
		return orderStatus;
	}

	public LocalDate getOrderDate() {
		return orderDate;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public void setCartItems(List<CartItem> cartItems) {
		this.cartItems = cartItems;
	}

	public void setOrderStatus(OrderStatus orderStatus) {
		this.orderStatus = orderStatus;
	}

	public void setOrderDate(LocalDate orderDate) {
		this.orderDate = orderDate;
	}

	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", customerId=" + customerId + ", totalAmount=" + totalAmount
				+ ", cartItems=" + cartItems + ", orderStatus=" + orderStatus + ", orderDate=" + orderDate + "]";
	}
	
	
	
	
}
