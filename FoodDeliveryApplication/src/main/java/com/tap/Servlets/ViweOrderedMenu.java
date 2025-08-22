package com.tap.Servlets;

import java.io.IOException;
import java.util.List;
import com.tap.DaoImp.OrderItemDaoImp;
import com.tap.Models.OrderItem;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/callViweOrderMenu")
public class ViweOrderedMenu extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int orderId = Integer.parseInt(req.getParameter("orderId"));
		
		OrderItemDaoImp orderItemImp = new OrderItemDaoImp();
		List<OrderItem> list = orderItemImp.getOrderItemByOrderId(orderId);
		
		req.setAttribute("orderItems", list);
		
		req.getRequestDispatcher("ViweOrderItem.jsp").forward(req, resp);
	}

}
