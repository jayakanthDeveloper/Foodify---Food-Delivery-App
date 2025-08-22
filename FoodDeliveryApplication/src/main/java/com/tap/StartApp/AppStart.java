package com.tap.StartApp;

import java.util.List;
import java.util.Scanner;
import com.tap.DaoImp.UserDaoImp;
import com.tap.Models.User;


public class AppStart {
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
//		System.out.println("Enter user name: ");
//		String name = scan.nextLine();
//		
//		System.out.println("Enter user userName: ");
//		String userName = scan.nextLine();
//		
//		System.out.println("Enter user email: ");
//		String email = scan.nextLine();
//		
//		System.out.println("Enter user password: ");
//		String password = scan.nextLine();
//		
//		System.out.println("Enter user phone number: ");
//		String phoneNumber = scan.nextLine();
//		
//		System.out.println("Enter user address: ");
//		String address = scan.nextLine();
//		
//		System.out.println("Enter user role: ");
//		String role = scan.nextLine();
//		
//		User user = new User(name, userName, password, email, phoneNumber, address , role);
//		
		System.out.println("Enter userId: ");
		int userId = scan.nextInt();
		
		UserDaoImp userImp = new UserDaoImp();
		User user = userImp.getuser(userId);
//		
		System.out.println(user);
//		System.out.println(user.getUserName());
//		System.out.println(user.getPassword());
		user.setPassword("1234");
		System.out.println(userImp.updateUser(user));
		System.out.println(user);
		
//		System.out.println(userImp.deleteUser(userId));
		
//		List<User> list = userImp.getAllUser();
//		
//		for(User l : list ) {
//			System.out.println(l);
//		}
		
		
		
	}

}
