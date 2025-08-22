package com.tap.Servlets;

import java.io.IOException;
import com.tap.Models.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/callLogoutServlet")
public class LogoutServlet extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		User attribute = (User) session.getAttribute("user");
		
		session.removeAttribute("user");
		req.getRequestDispatcher("callAllResaturant").forward(req, resp);
		
	}

}
