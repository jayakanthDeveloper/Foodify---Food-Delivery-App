package com.tap.DaoImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import com.tap.Helper.DBConnection;
import com.tap.Models.OrderItem;
import com.tap.dao.OrderItemDao;

public class OrderItemDaoImp implements OrderItemDao {
	
	Connection con = DBConnection.getConnection();
	
	private String INSER_QUERY =  "INSERT INTO `ordersItem` (`orderId`,`menuId`,`quantity`,`totalPrize`) VALUES (?,?,?,?)";
	private String GET_ORDERITEM_QUERY = "SELECT * FROM  `ordersItem` WHERE `orderItemId` = ?";
	private String UPDATE_QUERY = "UPDATE `ordersItem` SET `quantity`=? WHERE `orderItemId` = ?";
	private String DELETE_QUERY = "DELETE FROM `ordersItem` WHERE `orderItemId` = ?";
	private String GET_ALL_ORDERITEMS = "SELECT * FROM `ordersItem`";
	private String GET_ALL_ORDERITEMS_BY_ORDERID = "SELECT * FROM `ordersItem` WHERE `orderId` = ?";

	@Override
	public int addOrderItem(OrderItem orderItem) {
		
		int res = 0;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(INSER_QUERY);
			
			stmt.setInt(1, orderItem.getOrderId());
			stmt.setInt(2, orderItem.getMenuId());
			stmt.setInt(3, orderItem.getQuantity());
			stmt.setInt(4, orderItem.getTotalPrize());

			res = stmt.executeUpdate();
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
	}

	
	@Override
	public int updateOrderItem(OrderItem orderItem) {
		
		int res=0;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(UPDATE_QUERY);
			
			stmt.setInt(1, orderItem.getQuantity());
			stmt.setInt(2, orderItem.getOrderItemId());
			
			res = stmt.executeUpdate();
			return res;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
		
	}

	
	@Override
	public int deleteOrderItem(int orderItemId) {
		
		int res=0;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(DELETE_QUERY);
			
			stmt.setInt(1, orderItemId);
			
			res = stmt.executeUpdate();
			return res;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
	}

	
	@Override
	public OrderItem getOrderItem(int orderItemId) {
		
		OrderItem orderItem = null;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(GET_ORDERITEM_QUERY);
			
			stmt.setInt(1, orderItemId);
			
			ResultSet set =  stmt.executeQuery();
			   
			while(set.next()) {
				
				int orderItem_Id = set.getInt(1);
				int orderId = set.getInt(2);
				int menuId = set.getInt(3);
				int quantity = set.getInt(4);
				int totalPrize = set.getInt(5);
				
				orderItem = new OrderItem(orderItem_Id, orderId, menuId, quantity, totalPrize);
				return orderItem;
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return orderItem;
	}

	
	@Override
	public List<OrderItem> getAllOrderItem() {
		
		List<OrderItem> list = new ArrayList<OrderItem>();
		
		try {
			Statement stmt = con.createStatement();
			
			ResultSet set = stmt.executeQuery(GET_ALL_ORDERITEMS);
			
			while(set.next()) {
				
				int orderItem_Id = set.getInt(1);
				int orderId = set.getInt(2);
				int menuId = set.getInt(3);
				int quantity = set.getInt(4);
				int totalPrize = set.getInt(5);
				
				OrderItem orderItem = new OrderItem(orderItem_Id, orderId, menuId, quantity, totalPrize);
				list.add(orderItem);
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}


	@Override
	public List<OrderItem> getOrderItemByOrderId(int orderId) {
		
		List<OrderItem> list = new ArrayList<OrderItem>();
		
		try {
			PreparedStatement stmt = con.prepareStatement(GET_ALL_ORDERITEMS_BY_ORDERID);
			
			stmt.setInt(1, orderId);
			
			ResultSet set =  stmt.executeQuery();
			
			while(set.next()) {
				
				int orderItemId = set.getInt(1);
				int order_Id = set.getInt(2);
				int menuId = set.getInt(3);
				int quantity = set.getInt(4);
				int totalPrize = set.getInt(5);
				
				OrderItem orderItem = new OrderItem(orderItemId, order_Id, menuId, quantity, totalPrize);
				list.add(orderItem);
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}

}
