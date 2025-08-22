package com.tap.dao;

import java.util.List;
import com.tap.Models.Menu;

public interface MenuDao {
	
	public int addMenu(Menu menu);
	
	public int updateMenu(Menu menu);
	
	public int deleteMenu(int menuId);
	
	public Menu getMenu(int menuId);
	
	public List<Menu> getAllMenu();
	
	public List<Menu> getAllMenuByRestaurantId(int restaurantId);

}
