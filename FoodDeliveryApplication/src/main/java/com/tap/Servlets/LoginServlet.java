package com.tap.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import com.tap.DaoImp.Cart;
import com.tap.DaoImp.UserDaoImp;
import com.tap.Models.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/callLogin")
public class LoginServlet extends HttpServlet {
	
	private static int attempCount = 3;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		Cart cart = (Cart) session.getAttribute("cart");
		
		String userName = req.getParameter("UserName");
		String password = req.getParameter("Password");
		
		UserDaoImp userImp = new UserDaoImp();
		User user = userImp.getuser(userName);
		PrintWriter out = resp.getWriter();
		
		if(user==null){
			out.println("Invalid user, Please register");
			return;
		}
		
		String uName = user.getUserName();
		String pWord = user.getPassword();
		
		
		if(userName.equalsIgnoreCase(uName) && password.equalsIgnoreCase(pWord)) {
			session.setAttribute("user", user);
			req.getRequestDispatcher("callAllResaturant").forward(req, resp);;
		}else if(attempCount > 0){
			attempCount--;
			req.getRequestDispatcher("Login.html").include(req, resp);;
		}else {
			out.println("Hey, " + userName + " you are bolocked, contact admin.");
		}
	}

}
