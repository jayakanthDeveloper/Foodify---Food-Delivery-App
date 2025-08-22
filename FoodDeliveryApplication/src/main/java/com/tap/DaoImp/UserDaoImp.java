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
import com.tap.Models.User;
import com.tap.dao.UserDao;

public class UserDaoImp implements UserDao {

	Connection con = DBConnection.getConnection();
	
	private String INSER_QUERY = "INSERT INTO user (`Name`,`UserName`,`Password`,`Email`,`PhoneNumber`,`Address`,`Role`,`CreatedDate`,`LastLoginDate`) VALUES (?,?,?,?,?,?,?,?,?)";
	private String UPDATE_QUERY = "UPDATE `user` SET `Name` = ?,`Password`=?,`Address`=?,`Role`=? WHERE `UserId` = ? ";
	private String GET_QUERY = "SELECT * FROM `user` WHERE `UserId` = ?";
	private String DELETE_QUERY = "DELETE FROM `user` WHERE `UserId`=?";
	private String GET_ALL_USER_QUERY = "SELECT * FROM `user`";
	private String GET_QUERY_BY_USERNAME = "SELECT * FROM `user` WHERE `UserName` = ?";;

	
	@Override
	public int addUser(User user) {
		
		 int res =0;
		 
		 try {
			 
			PreparedStatement stmt = con.prepareStatement(INSER_QUERY);
			
			stmt.setString(1, user.getName());
			stmt.setString(2, user.getUserName());
			stmt.setString(3, user.getPassword());
			stmt.setString(4, user.getEmail());
			stmt.setString(5, user.getPhoneNumber());
			stmt.setString(6, user.getAddress());
			stmt.setString(7, user.getRole());
			stmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			stmt.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
			
			res = stmt.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		 
		return res;
		
	}

	
	@Override
	public int updateUser(User user) {
		
		int res =0;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(UPDATE_QUERY);
			
			stmt.setString(1, user.getName());
			stmt.setString(2, user.getPassword());
			stmt.setString(3, user.getAddress());
			stmt.setString(4, user.getRole());
			stmt.setInt(5, user.getUserId());
			
			res = stmt.executeUpdate();
			return res;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
		
	}

	
	@Override
	public int deleteUser(int userId) {
		
		int res = 0;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(DELETE_QUERY);
			
			stmt.setInt(1, userId);
			
			res = stmt.executeUpdate();
			return res;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
		
	}

	
	@Override
	public User getuser(int Id) {
		
		User user = null;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(GET_QUERY);
			
			stmt.setInt(1, Id);
			
			ResultSet set = stmt.executeQuery();
			
			while(set.next()) {
				
				int userId = set.getInt(1);
				String name = set.getString(2);
				String userName = set.getString(3);
				String password = set.getString(4);
				String email = set.getString(5);
				String phoneNUmber = set.getString(6);
				String address = set.getString(7);
				String role = set.getString(8);
				Timestamp createdDate = set.getTimestamp(9);
				Timestamp lastLoginDate = set.getTimestamp(10);
				
				user = new User(userId, name, userName, password, email, phoneNUmber, address, role, createdDate, lastLoginDate);
				return user;
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return user;
		
	}

	


	@Override
	public User getuser(String user_Name) {
		User user = null;
		
		try {
			
			PreparedStatement stmt = con.prepareStatement(GET_QUERY_BY_USERNAME);
			
			stmt.setString(1, user_Name);
			
			ResultSet set = stmt.executeQuery();
			
			while(set.next()) {
				
				int userId = set.getInt(1);
				String name = set.getString(2);
				String userName = set.getString(3);
				String password = set.getString(4);
				String email = set.getString(5);
				String phoneNUmber = set.getString(6);
				String address = set.getString(7);
				String role = set.getString(8);
				Timestamp createdDate = set.getTimestamp(9);
				Timestamp lastLoginDate = set.getTimestamp(10);
				
				user = new User(userId, name, userName, password, email, phoneNUmber, address, role, createdDate, lastLoginDate);
				return user;
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return user;
	}

	@Override
	public List<User> getAllUser() {
		
		User user =null;
		List<User> list = new ArrayList<User>();
		
		try {
			
			Statement stmt = con.createStatement();
			
			ResultSet set = stmt.executeQuery(GET_ALL_USER_QUERY);
			
			while(set.next()) {
				
				int userId = set.getInt(1);
				String name = set.getString(2);
				String userName = set.getString(3);
				String password = set.getString(4);
				String email = set.getString(5);
				String phoneNUmber = set.getString(6);
				String address = set.getString(7);
				String role = set.getString(8);
				Timestamp createdDate = set.getTimestamp(9);
				Timestamp lastLoginDate = set.getTimestamp(10);
				
				user = new User(userId, name, userName, password, email, phoneNUmber, address, role, createdDate, lastLoginDate);
				list.add(user);
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return list;
		
	}
}
