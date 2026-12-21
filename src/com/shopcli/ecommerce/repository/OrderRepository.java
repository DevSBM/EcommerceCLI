package com.shopcli.ecommerce.repository;

import java.util.ArrayList;
import java.util.List;

import com.shopcli.ecommerce.enums.OrderStatus;
import com.shopcli.ecommerce.model.Order;

public class OrderRepository {
	private List<Order> orders = new ArrayList<Order>();
	
	public void addOrder(Order order) {
		orders.add(order);
		System.out.println("Order is added to history.");
	}

	public List<Order> getOrders() {
		return orders;
	}
	
	public List<Order> getOrdersByCustomer(int customerId) {
		
		List<Order> filteredOrders = new ArrayList<>();

		for (Order order : orders) {
		    if (order.getCustomerId() == customerId) {
		        filteredOrders.add(order);
		    }
		}
		
		return filteredOrders;
	}
	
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
