package com.shopcli.ecommerce.repository;

import java.util.ArrayList;
import java.util.List;

import com.shopcli.ecommerce.enums.OrderStatus;
import com.shopcli.ecommerce.model.Order;


// Manages order records and their status.
public class OrderRepository {
	private List<Order> orders = new ArrayList<Order>();
	
	// Adds a new order to the order history.
	public void addOrder(Order order) {
		orders.add(order);
		System.out.println("Order is added to history.");
	}

	// Returns all stored orders.
	public List<Order> getOrders() {
		return orders;
	}
	
	// Returns all orders placed by a specific customer.
	public List<Order> getOrdersByCustomer(int customerId) {
		
		List<Order> filteredOrders = new ArrayList<>();

		for (Order order : orders) {
		    if (order.getCustomerId() == customerId) {
		        filteredOrders.add(order);
		    }
		}
		
		return filteredOrders;
	}
	
	// Updates the status of an order using its ID.
	public void updateStatusForOrder(int orderId,OrderStatus newOrderStatus) {
		int idx = -1;
		for(int i=0;i<orders.size();i++) {
			if(orders.get(i).getOrderId()==orderId) {
				idx=i;
				break;
			}
		}
		if(idx==-1) {
			System.out.println("Order is not found");
			return;
		}
		orders.get(idx).setOrderStatus(newOrderStatus);
		System.out.println("New order status updated for order: "+orderId);
	}
}
