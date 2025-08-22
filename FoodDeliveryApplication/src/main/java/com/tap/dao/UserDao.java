
package com.tap.dao;

import java.util.List;
import com.tap.Models.User;

public interface UserDao {
	
	public int addUser(User user);
	
	public int updateUser(User user);
	
	public int deleteUser(int userId);
	
	public User getuser(int userId);
	
	public User getuser(String userName);
	
	public List<User> getAllUser();

}















