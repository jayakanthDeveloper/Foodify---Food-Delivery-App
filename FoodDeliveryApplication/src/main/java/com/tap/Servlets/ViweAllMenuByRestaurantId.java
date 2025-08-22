package com.tap.Servlets;

import java.io.IOException;
import java.util.List;
import com.tap.DaoImp.MenuDaoImp;
import com.tap.Models.Menu;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ViweMenuByRestaurantId")
public class ViweAllMenuByRestaurantId extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
		
		MenuDaoImp menuImp = new MenuDaoImp();
		List<Menu> menu = menuImp.getAllMenuByRestaurantId(restaurantId);
		
		req.setAttribute("AllMenu", menu);

		req.getRequestDispatcher("ViweMenuByRestaurantId.jsp").forward(req, resp);;
	}

}
