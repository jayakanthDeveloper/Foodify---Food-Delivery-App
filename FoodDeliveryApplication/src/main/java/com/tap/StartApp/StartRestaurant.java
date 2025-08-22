package com.tap.StartApp;

import java.util.List;
import java.util.Scanner;

import com.tap.DaoImp.RestaurantDaoImp;
import com.tap.Models.Restaurant;

public class StartRestaurant {
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
//		System.out.println("Enter resautant name: ");
//		String restaurantName = scan.nextLine();
//		
//		System.out.println("Enter resautant address: ");
//		String address = scan.nextLine();
//		
//		System.out.println("Enter resautant phone Number: ");
//		String phone = scan.nextLine();
//		
//		System.out.println("Enter resautant rating : ");
//		float rating = scan.nextFloat();
//		scan.nextLine();
//		
//		System.out.println("Enter resautant cusineType: ");
//		String  cusineType = scan.nextLine();
//		
//		System.out.println("Enter resautant isActive: ");
//		boolean isActive = scan.nextBoolean();
//		scan.nextLine();
//		
//		System.out.println("Enter resautant eta: ");
//		String eta = scan.nextLine();
//		
//		System.out.println("Enter resautant userId: ");
//		int userId = scan.nextInt();
//		scan.nextLine();
//		
//		System.out.println("Enter resautant imagePath: ");
//		String imagePath = scan.nextLine();
//		
//		Restaurant restaurant = new Restaurant(restaurantName, address, phone, rating, cusineType, isActive, eta, userId, imagePath);
		
		System.out.println("Enter restaurantId: ");
		int restaurantId = scan.nextInt();
		
//		int res = resImp.addRestaurant(restaurant);
		RestaurantDaoImp resImp = new RestaurantDaoImp();
		
		Restaurant res = resImp.getRestaurant(restaurantId);
		System.out.println(res);
		
		res.setRating(4.5f);
		System.out.println(resImp.updateRestaurant(res));
		
//		int res = resImp.deleteRestaurant(restaurantId);
		System.out.println(res);
		
		
		
		
		
		
		
		
		
		
		
//		List<Restaurant> list = resImp.getAllRestaurant();
//		
//		for(Restaurant l :list) {
//			System.out.println(l);
//		}
		
	}

}
