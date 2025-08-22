package com.tap.dao;

import java.util.List;
import com.tap.Models.Restaurant;

public interface RestaurantDao {
	
	public int addRestaurant(Restaurant restaurant);
	
	public int updateRestaurant(Restaurant restaurant);
	
	public int deleteRestaurant(int restaurantId);
	
	public Restaurant getRestaurant(int restaurantId);
	
	public List<Restaurant> getAllRestaurant();

}
