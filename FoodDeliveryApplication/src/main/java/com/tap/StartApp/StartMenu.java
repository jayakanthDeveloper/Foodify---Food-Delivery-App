package com.tap.StartApp;


import java.util.List;
import java.util.Scanner;

import com.tap.DaoImp.MenuDaoImp;
import com.tap.Models.Menu;

public class StartMenu {
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
//
//		System.out.println("Enter restautant Id: ");
//		int restaurantId = scan.nextInt();
//		scan.nextLine();
//		
//		System.out.println("Enter menu item Name: ");
//		String itemName = scan.nextLine();
//		
//		System.out.println("Enter menu description: ");
//		String description = scan.nextLine();
//		
//		System.out.println("Enter menu price : ");
//		int price = scan.nextInt();
//		
//		System.out.println("Enter menu rating: ");
//		float rating = scan.nextFloat();
//		
//		System.out.println("Enter menu isAvailable: ");
//		boolean isAvailable = scan.nextBoolean();
//		scan.nextLine();
//		
//		System.out.println("Enter resautant imagePath: ");
//		String imagePath = scan.nextLine();
//		
//		Menu menu = new Menu(restaurantId, itemName, description, price, rating, isAvailable, imagePath);
		
		System.out.println("Enter MenuId: ");
		int menuId = scan.nextInt();
		
		MenuDaoImp menuImp = new MenuDaoImp();
		
		
//		int res = menuImp.addMenu(menu);
		
		Menu menu = menuImp.getMenu(menuId);
		System.out.println(menu);
		menu.setPrice(190);
		
		int res = menuImp.updateMenu(menu);
		
		System.out.println(menu);

//		int res = menuImp.deleteMenu(menuId);
//		System.out.println(res);
		
//		System.out.println("Enter RestaurantId: ");
//		int RestaurantId = scan.nextInt();
//		List<Menu> list = menuImp.getAllMenuByRestaurantId(RestaurantId);
//		
//		for(Menu l :list) {
//			System.out.println(l);
//		}
//		
//		scan.close();
		
	}

}
