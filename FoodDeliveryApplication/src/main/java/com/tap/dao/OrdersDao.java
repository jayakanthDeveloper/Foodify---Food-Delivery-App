package com.tap.dao;

import java.util.List;
import com.tap.Models.Orders;

public interface OrdersDao {
	
	public int addOrders(Orders orders);
	
	public int updateOrders(Orders orders);
	
	public int deleteOrders(int ordersId);
	
	public Orders getOrders(int ordersId);
	
	public List<Orders> getOrdersByUserId(int userId);
	
	public List<Orders> getAllOrders();

}
