package com.tap.Servlets;

import java.io.IOException;
import java.util.List;
import com.tap.DaoImp.RestaurantDaoImp;
import com.tap.Models.Restaurant;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/callAllResaturant")
public class ViweResturant extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		RestaurantDaoImp imp = new RestaurantDaoImp();
		List<Restaurant> list = imp.getAllRestaurant();
		
		req.setAttribute("RestaurantList", list);
		
		req.getRequestDispatcher("ViweAllResturant.jsp").forward(req, resp);;
				
	}
}







