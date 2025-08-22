package com.tap.StartApp;

import java.util.List;
import java.util.Scanner;
import com.tap.DaoImp.OrdersDaoImp;
import com.tap.Models.Orders;

public class StartOrders {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
//		
//		System.out.println("Enter orders userId: ");
//		int userId = scan.nextInt();
//		
//		System.out.println("Enter orders restaurantId: ");
//		int restaurantId = scan.nextInt();
//		scan.nextLine();
//		
//		System.out.println("Enter orders total Amount : ");
//		int totalAmount = scan.nextInt();
//		scan.nextLine();
//
//		System.out.println("Enter orders status: ");
//		String status = scan.nextLine();
//		
//		System.out.println("Enter orders paymentMode: ");
//		String paymentMode = scan.nextLine();
//
//		Orders orders = new Orders(userId, restaurantId, totalAmount, status, paymentMode);
		
		OrdersDaoImp ordersImp = new OrdersDaoImp();
		
//		int res = menuImp.addOrders(orders);
		
//		System.out.println("Enter OrdersId: ");
//		int ordersId = scan.nextInt();
		
		System.out.println("Enter UserId: ");
		int userId = scan.nextInt();
		
		List<Orders> orders = ordersImp.getOrdersByUserId(userId);
		
		for(Orders o : orders) {
			System.out.println(o);
		}
		
//		System.out.println(orders);
		
//		orders.setStatus("Delivered");
		

//		int res = ordersImp.updateOrders(orders);
		
//		System.out.println(orders);

//		int res = ordersImp.deleteOrders(ordersId);
//		System.out.println(res);
		
		
//		List<Orders> list = ordersImp.getAllOrders();
//		
//		for(Orders l :list) {
//			System.out.println(l);
//		}
				

	}

}
