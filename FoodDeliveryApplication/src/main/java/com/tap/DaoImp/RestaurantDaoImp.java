package com.tap.DaoImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import com.tap.Helper.DBConnection;
import com.tap.Models.Restaurant;
import com.tap.dao.RestaurantDao;

public class RestaurantDaoImp  implements RestaurantDao{
	
	Connection con = DBConnection.getConnection();
	
	private String INSER_QUERY =  "INSERT INTO `restaurant` (`RestaurantName`,`Address`,`Phone`,`Rating`,`CusineType`,`isActive`,`eta`,`UserId`,`ImagePath`) VALUES (?,?,?,?,?,?,?,?,?)";
	private String GET_USER_QUERY = "SELECT * FROM  `restaurant` WHERE `RestaurantId` = ?";
	private String UPDATE_QUERY = "UPDATE `restaurant` SET `RestaurantName` = ?,`Address` = ?,`Phone`=?,`Rating`=?,`CusineType`=?,`isActive`=?,`eta`=?,`ImagePath`=? WHERE `RestaurantId` = ?";
	private String DELETE_QUERY = "DELETE FROM `restaurant` WHERE `RestaurantId` = ?";
	private String GET_ALL_RESTAURANT = "SELECT * FROM `restaurant`";

	
	@Override
	public int addRestaurant(Restaurant restaurant) {
		
		int res = 0;
		
		try {
			PreparedStatement stmt = con.prepareStatement(INSER_QUERY);
			
			stmt.setString(1, restaurant.getRestaurantName());
			stmt.setString(2, restaurant.getAddress());
			stmt.setString(3, restaurant.getPhone());
			stmt.setFloat(4, restaurant.getRating());
			stmt.setString(5, restaurant.getCusineType());
			stmt.setBoolean(6, restaurant.getIsActive());
			stmt.setString(7, restaurant.getEta());
			stmt.setInt(8, restaurant.getUserId());
			stmt.setString(9, restaurant.getImagePath());
			
			res = stmt.executeUpdate();
	
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
		
	}

	
	@Override
	public int updateRestaurant(Restaurant restaurant) {
		
		int res=0;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(UPDATE_QUERY);
			
			stmt.setString(1, restaurant.getRestaurantName());
			stmt.setString(2, restaurant.getAddress());
			stmt.setString(3, restaurant.getPhone());
			stmt.setFloat(4, restaurant.getRating());
			stmt.setString(5, restaurant.getCusineType());
			stmt.setBoolean(6, restaurant.getIsActive());
			stmt.setString(7, restaurant.getEta());
			stmt.setString(8, restaurant.getImagePath());
			stmt.setInt(9, restaurant.getRestaurantId());
			
			res = stmt.executeUpdate();
			return res;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
		
	}

	
	@Override
	public int deleteRestaurant(int restaurantId) {
		
		int res=0;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(DELETE_QUERY );
			
			stmt.setInt(1, restaurantId);
			
			res = stmt.executeUpdate();
			
			return res;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
		
	}

	
	@Override
	public Restaurant getRestaurant(int restaurantId) {
		
		Restaurant rest=null;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(GET_USER_QUERY);
			
			stmt.setInt(1, restaurantId);
			
			ResultSet set =  stmt.executeQuery();
			
			while(set.next()) {
				
				int restaurant_Id = set.getInt(1);
				String restaurantName = set.getString(2);
				String address = set.getString(3);
				String phone = set.getString(4);
				float rating = set.getFloat(5);
				String cusineType = set.getString(6);
				boolean isActive = set.getBoolean(7);
				String eta = set.getString(8);
				int userId = set.getInt(9);
				String imagePath = set.getString(10);
				
				rest = new Restaurant(restaurant_Id, restaurantName, address, phone, rating, cusineType, isActive, eta, userId, imagePath);
				return rest;
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return rest;
		
	}

	
	@Override
	public List<Restaurant> getAllRestaurant() {
		
		Restaurant rest=null;
		List<Restaurant> list = new ArrayList<Restaurant>();
		
		try {
			Statement stmt = con.createStatement();
			
			ResultSet set = stmt.executeQuery(GET_ALL_RESTAURANT);
			
			while(set.next()) {
				
				int restaurantId = set.getInt(1);
				String restaurantName = set.getString(2);
				String address = set.getString(3);
				String phone = set.getString(4);
				float rating = set.getFloat(5);
				String cusineType = set.getString(6);
				boolean isActive = set.getBoolean(7);
				String eta = set.getString(8);
				int userId = set.getInt(9);
				String imagePath = set.getString(10);
				
				rest = new Restaurant(restaurantId, restaurantName, address, phone, rating, cusineType, isActive, eta, userId, imagePath);
				
				list.add(rest);
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return list;
		
	}

}
