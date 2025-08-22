package com.tap.dao;

import java.util.List;
import com.tap.Models.OrderItem;

public interface OrderItemDao {
	
	public int addOrderItem(OrderItem orderItem);
	
	public int updateOrderItem(OrderItem orderItem);
	
	public int deleteOrderItem(int orderItemId);
	
	public OrderItem getOrderItem(int orderItemId);
	
	public List<OrderItem> getOrderItemByOrderId(int orderItemId);
	
	public List<OrderItem> getAllOrderItem();

}
