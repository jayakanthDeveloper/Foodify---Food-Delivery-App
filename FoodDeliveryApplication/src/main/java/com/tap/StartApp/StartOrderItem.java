package com.tap.StartApp;

import java.util.List;
import java.util.Scanner;

import com.tap.DaoImp.OrderItemDaoImp;

import com.tap.Models.OrderItem;


public class StartOrderItem {
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
//		System.out.println("Enter orders orderId: ");
//		int orderId = scan.nextInt();
//		
//		System.out.println("Enter orders menuId: ");
//		int menuId = scan.nextInt();
//		
//		System.out.println("Enter orders quantity: ");
//		int quantity = scan.nextInt();
//		
//		System.out.println("Enter orders totalPrice: ");
//		int totalPrize = scan.nextInt();
//		
//
//
//		OrderItem orderItem = new OrderItem(orderId, menuId, quantity, totalPrize);
		
		OrderItemDaoImp orderImp = new OrderItemDaoImp();
		
//		int res = orderImp.addOrderItem(orderItem);
		
		System.out.println("Enter OrderItemId: ");
		int orderId = scan.nextInt();
//		
//		OrderItem orderItem = orderImp.getOrderItem(orderItemId);
//		
//		System.out.println(orderItem);
//
//		orderItem.setTotalPrize(300);
//		
//		orderImp.updateOrderItem(orderItemId);
//		System.out.println(orderItem);
		

//		List<OrderItem> list =null;
//		list = orderImp.getAllOrderItem();
//		for(OrderItem l :list) {
//			System.out.println(l);
//		}
		
		List<OrderItem> list =null;
		list = orderImp.getOrderItemByOrderId(orderId);
		for(OrderItem l :list) {
			System.out.println(l);
		}

		
//		int res = orderImp.deleteOrderItem(orderItemId);
//		System.out.println(res);
//		
//		list = orderImp.getAllOrderItem();
//	
//		for(OrderItem l :list) {
//			System.out.println(l);
//		}
	}

}
