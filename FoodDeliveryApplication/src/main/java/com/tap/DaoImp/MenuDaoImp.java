package com.tap.DaoImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import com.tap.Helper.DBConnection;
import com.tap.Models.Menu;
import com.tap.dao.MenuDao;

public class MenuDaoImp implements MenuDao {
	
	Connection con = DBConnection.getConnection();
	
	private String INSER_QUERY =  "INSERT INTO `menu` (`RestaurantId`,`ItemName`,`Description`,`Price`,`Rating`,`isAvailable`,`ImagePath`) VALUES (?,?,?,?,?,?,?)";
	private String GET_USER_QUERY = "SELECT * FROM  `menu` WHERE `MenuId` = ?";
	private String UPDATE_QUERY = "UPDATE `menu` SET `RestaurantId` = ?,`ItemName` = ?,`Description`=?,`Price`=?,`Rating`=?,`isAvailable`=?,`ImagePath`=? WHERE `MenuId` = ?";
	private String DELETE_QUERY = "DELETE FROM `menu` WHERE `MenuId` = ?";
	private String GET_ALL_MENU = "SELECT * FROM `menu`";
	private String GET_ALL_MENU_BY_RESTAURANTID = "SELECT * FROM `menu` WHERE `RestaurantId`=?";

	@Override
	public int addMenu(Menu menu) {
		
		int res = 0;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(INSER_QUERY);
			
			stmt.setInt(1, menu.getRestaurentId());
			stmt.setString(2, menu.getItemName());
			stmt.setString(3, menu.getDescription());
			stmt.setInt(4, menu.getPrice());
			stmt.setFloat(5, menu.getRating());
			stmt.setBoolean(6, menu.getIsAvailable());
			stmt.setString(7, menu.getImagePath());
			
			res = stmt.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
	}

	
	@Override
	public int updateMenu(Menu menu) {
		
		int res=0;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(UPDATE_QUERY);
			
			stmt.setInt(1, menu.getRestaurentId());
			stmt.setString(2, menu.getItemName());
			stmt.setString(3, menu.getDescription());
			stmt.setInt(4, menu.getPrice());
			stmt.setFloat(5, menu.getRating());
			stmt.setBoolean(6, menu.getIsAvailable());
			stmt.setString(7, menu.getImagePath());
			stmt.setInt(8, menu.getMenuId());
			
			res = stmt.executeUpdate();
			return res;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
	}

	
	@Override
	public int deleteMenu(int menuId) {
		
		int res=0;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(DELETE_QUERY);
			
			stmt.setInt(1, menuId);
			
			res = stmt.executeUpdate();
			return res;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
	}

	
	@Override
	public Menu getMenu(int menuId) {
		
		Menu rest = null;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(GET_USER_QUERY);
			
			stmt.setInt(1, menuId);
			
			ResultSet set =  stmt.executeQuery();
			
			while(set.next()) {
				
				int menu_Id = set.getInt(1);
				int restaurentId = set.getInt(2);
				String itemName = set.getString(3);
				String description = set.getString(4);
				int price = set.getInt(5);
				float rating = set.getFloat(6);
				boolean isAvailable = set.getBoolean(7);
				String imagePath = set.getString(8);
				
				rest = new Menu(menu_Id, restaurentId, itemName, description, price, rating, isAvailable, imagePath);
				return rest;
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return rest;
	}
	

	@Override
	public List<Menu> getAllMenu() {
		
		List<Menu> list = new ArrayList<Menu>();
		
		try {
			
			Statement stmt = con.createStatement();
			ResultSet set = stmt.executeQuery(GET_ALL_MENU);
			
			while(set.next()) {
				
				int menu_Id = set.getInt(1);
				int restaurentId = set.getInt(2);
				String itemName = set.getString(3);
				String description = set.getString(4);
				int price = set.getInt(5);
				float rating = set.getFloat(6);
				boolean isAvailable = set.getBoolean(7);
				String imagePath = set.getString(8);
				
				Menu menu = new Menu(menu_Id, restaurentId, itemName, description, price, rating, isAvailable, imagePath);
				
				list.add(menu);
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
			
		}
		
		return list;
		
	}


	@Override
	public List<Menu> getAllMenuByRestaurantId(int restaurantId) {
		
		List<Menu> list = new ArrayList<Menu>();
		
		try {
			PreparedStatement stmt = con.prepareStatement(GET_ALL_MENU_BY_RESTAURANTID);
			
			stmt.setInt(1, restaurantId);
			
			ResultSet set = stmt.executeQuery();
			
			while(set.next()) {
				
				int menu_Id = set.getInt(1);
				int restaurentId = set.getInt(2);
				String itemName = set.getString(3);
				String description = set.getString(4);
				int price = set.getInt(5);
				float rating = set.getFloat(6);
				boolean isAvailable = set.getBoolean(7);
				String imagePath = set.getString(8);
				
				Menu menu = new Menu(menu_Id, restaurentId, itemName, description, price, rating, isAvailable, imagePath);
				
				list.add(menu);
				
			}
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return list;
	}

}
