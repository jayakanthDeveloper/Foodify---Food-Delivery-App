package com.tap.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import com.tap.DaoImp.UserDaoImp;
import com.tap.Models.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/callUserRegistrationServlet")
public class UserRegistrationServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("FullName");
		String userName = req.getParameter("UserName");
		String password = req.getParameter("Password");
		String email = req.getParameter("Email");
		String phoneNumber = req.getParameter("Phone number");
		String address = req.getParameter("Address");
		String role = req.getParameter("Role");
		
		User user = new User(name, userName, password, email, phoneNumber, address, role);
		
		UserDaoImp userDaoImp = new UserDaoImp();
		
		int res = userDaoImp.addUser(user);
		
		PrintWriter out = resp.getWriter();
		
		if(res==1) {
			req.getRequestDispatcher("Login.jsp").forward(req, resp);;
		}
		else {
			req.getRequestDispatcher("Registration.jsp").forward(req, resp);;
		}
		
	}

}
