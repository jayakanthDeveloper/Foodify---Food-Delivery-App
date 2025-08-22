package com.tap.Servlets;

import java.io.IOException;
import java.util.List;
import com.tap.DaoImp.OrdersDaoImp;
import com.tap.Models.Orders;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CallViweOrders")
public class ViweOrders extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int userId = Integer.parseInt(req.getParameter("UserId"));
		
		OrdersDaoImp orderImp = new OrdersDaoImp();
		List<Orders> list = orderImp.getOrdersByUserId(userId);
		
		req.setAttribute("OrderList", list);
		
		req.getRequestDispatcher("OrdersHistory.jsp").forward(req, resp);
	}

}
