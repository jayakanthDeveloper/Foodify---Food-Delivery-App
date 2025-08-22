package com.tap.DaoImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import com.tap.Helper.DBConnection;
import com.tap.Models.Orders;
import com.tap.dao.OrdersDao;

public class OrdersDaoImp implements OrdersDao{
	
	Connection con = DBConnection.getConnection();
	
	private String INSER_QUERY =  "INSERT INTO `orders` (`userId`,`restaurantId`,`orderdate`,`totalAmount`,`status`,`paymentMode`) VALUES (?,?,?,?,?,?)";
	private String GET_ORDERS_QUERY = "SELECT * FROM  `orders` WHERE `ordersId` = ?";
	private String UPDATE_QUERY = "UPDATE `orders` SET `status`=? ,`paymentMode` WHERE `ordersId` = ?";
	private String DELETE_QUERY = "DELETE FROM `orders` WHERE `ordersId` = ?";
	private String GET_ALL_ORDERS = "SELECT * FROM `orders`";
	private String GET_ALL_ORDERS_BY_USERID = "SELECT * FROM `orders` WHERE `userId` = ?";

	
	@Override
	public int addOrders(Orders orders) {
		
		int res = 0;
		int orderId = 0;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(INSER_QUERY, Statement.RETURN_GENERATED_KEYS);
			
			stmt.setInt(1, orders.getUserId());
			stmt.setInt(2, orders.getRestaurantId());
			stmt.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
			stmt.setInt(4, orders.getTotalAmount());
			stmt.setString(5, orders.getStatus());
			stmt.setString(6, orders.getPaymentMode());
			
			res = stmt.executeUpdate();
			ResultSet set = stmt.getGeneratedKeys();
			while(set.next()) {
				orderId = set.getInt(1);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return orderId;
		
	}

	
	@Override
	public int updateOrders(Orders orders) {
		
		int res=0;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(UPDATE_QUERY);
			
			stmt.setString(1, orders.getStatus());
			stmt.setString(2, orders.getPaymentMode());
			stmt.setInt(3, orders.getOrdersId());
			
			res = stmt.executeUpdate();
			return res;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
		
	}

	
	@Override
	public int deleteOrders(int ordersId) {
		
		int res=0;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(DELETE_QUERY);
			
			stmt.setInt(1, ordersId);
			
			res = stmt.executeUpdate();
			return res;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
		
	}

	
	@Override
	public Orders getOrders(int ordersId) {
		
		Orders rest = null;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(GET_ORDERS_QUERY);
			
			stmt.setInt(1, ordersId);
			
			ResultSet set =  stmt.executeQuery();
			   
			while(set.next()) {
				
				int orders_Id = set.getInt(1);
				int userId = set.getInt(2);
				int restaurantId = set.getInt(3);
				Timestamp orderdate = set.getTimestamp(4);
				int totalAmount = set.getInt(5);
				String status= set.getString(6);
				String paymentMode = set.getString(7);
				
				rest = new Orders(orders_Id, userId, restaurantId, orderdate, totalAmount, status, paymentMode);
				return rest;
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return rest;
		
	}

	

	
	@Override
	public List<Orders> getAllOrders() {
		
		List<Orders> list = new ArrayList<Orders>();
		
		try {
			
			Statement stmt = con.createStatement();
			
			ResultSet set = stmt.executeQuery(GET_ALL_ORDERS);
			
			while(set.next()) {
				
				int orders_Id = set.getInt(1);
				int userId = set.getInt(2);
				int restaurantId = set.getInt(3);
				Timestamp orderdate = set.getTimestamp(4);
				int totalAmount = set.getInt(5);
				String status= set.getString(6);
				String paymentMode = set.getString(7);
				
				Orders order = new Orders(orders_Id, userId, restaurantId, orderdate, totalAmount, status, paymentMode);
				list.add(order);
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return list;
		
	}


	@Override
	public List<Orders> getOrdersByUserId(int userId) {
		
		List<Orders> list = new ArrayList<Orders>();
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(GET_ALL_ORDERS_BY_USERID);
			
			stmt.setInt(1, userId);
			
			ResultSet set =  stmt.executeQuery();
			
			
			while(set.next()) {
				
				int orders_Id = set.getInt(1);
				int user_Id = set.getInt(2);
				int restaurantId = set.getInt(3);
				Timestamp orderdate = set.getTimestamp(4);
				int totalAmount = set.getInt(5);
				String status= set.getString(6);
				String paymentMode = set.getString(7);
				
				Orders order = new Orders(orders_Id, user_Id, restaurantId, orderdate, totalAmount, status, paymentMode);
				list.add(order);
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

}
