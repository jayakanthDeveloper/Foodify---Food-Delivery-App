package com.tap.Servlets;

import java.io.IOException;
import java.util.List;
import com.tap.DaoImp.Cart;
import com.tap.DaoImp.MenuDaoImp;
import com.tap.DaoImp.OrderItemDaoImp;
import com.tap.DaoImp.OrdersDaoImp;
import com.tap.Models.CartItem;
import com.tap.Models.Menu;
import com.tap.Models.OrderItem;
import com.tap.Models.Orders;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ReorderServlet")
public class ReorderServlet extends HttpServlet{
	
	private OrderItemDaoImp orderItemImp;
	private MenuDaoImp menuDaoImp;
	private OrdersDaoImp ordersDaoImp;
	private Cart cart;
	private HttpSession session;
	List<OrderItem> orderItemList;

	@Override
	public void init() throws ServletException {
		orderItemImp = new OrderItemDaoImp();
		menuDaoImp = new MenuDaoImp();
		ordersDaoImp = new OrdersDaoImp();
		cart = new Cart();
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		session = req.getSession();
		session.setAttribute("cart", cart);
		
		int orderId = Integer.parseInt(req.getParameter("orderId"));
		
		Orders order = ordersDaoImp.getOrders(orderId);
		orderItemList = orderItemImp.getOrderItemByOrderId(orderId);
		
		session.setAttribute("restaurantId", order.getRestaurantId());
		
		for(OrderItem oi :orderItemList) {			
			Menu menu = menuDaoImp.getMenu(oi.getMenuId());
			
			CartItem cartItem = new CartItem(oi.getMenuId(), menu.getItemName(), menu.getPrice(), oi.getQuantity() ,order.getRestaurantId());
			cart.addItemsFromReorder(oi.getMenuId(), cartItem);
		}
		
		resp.sendRedirect("Cart.jsp");
	}

}
