package com.tap.Servlets;

import java.io.IOException;
import com.tap.DaoImp.Cart;
import com.tap.DaoImp.OrderItemDaoImp;
import com.tap.DaoImp.OrdersDaoImp;
import com.tap.Models.CartItem;
import com.tap.Models.OrderItem;
import com.tap.Models.Orders;
import com.tap.Models.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CallProceedToCheckout")
public class ProceedCheckOut  extends HttpServlet{
	
	private OrdersDaoImp orderImp;
	private OrderItemDaoImp orderItemImp;
	
	@Override
	public void init() throws ServletException {
		try {
			orderImp = new OrdersDaoImp();
			orderItemImp = new OrderItemDaoImp();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		Cart cart = (Cart) session.getAttribute("cart");
		User user = (User) session.getAttribute("user");
		
		if(cart != null && user != null && !cart.getItem().isEmpty()) {
			
			String address = req.getParameter("address");
			String paymentMode = req.getParameter("paymentMode");
			
			Orders order = new Orders(user.getUserId(), (Integer)(session.getAttribute("restaurantId")), cart.gerGrantPrice(), "order confirmed", paymentMode);
			int orderId = orderImp.addOrders(order);
			
			for(CartItem cartItem : cart.getItem().values()) {
				OrderItem orderItem = new OrderItem(orderId, cartItem.getId(), cartItem.getQuantity(), cart.getTotalPrice(cartItem.getId()));
				orderItemImp.addOrderItem(orderItem);
			}
			
			session.removeAttribute("cart");
			
			resp.sendRedirect("OrderConfirmation.jsp");
			
		}else if(user == null){
			req.getRequestDispatcher("Login.jsp").forward(req, resp);
		}else {
			req.getRequestDispatcher("Cart.jsp").forward(req, resp);
			
		}

	}

}
