package com.tap.Servlets;

import java.io.IOException;
import com.tap.DaoImp.Cart;
import com.tap.DaoImp.MenuDaoImp;
import com.tap.Models.CartItem;
import com.tap.Models.Menu;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/callCartItemServlet")
public class CartServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		HttpSession session = req.getSession();
		Cart cart = (Cart)(session.getAttribute("cart"));
		
		Integer sesRestaurantId = (Integer)(session.getAttribute("restaurantId"));
		int newRestaurantId = Integer.parseInt(req.getParameter("restaurantId"));
		
		if(cart == null || sesRestaurantId !=newRestaurantId) {
			cart = new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("restaurantId", newRestaurantId);
		}
				
		String action = req.getParameter("action");
		
		try {
			if(action.equals("addItem")) {
				addItemToCart(req,cart);
			}else if(action.equals("updateItem")) {
				updateItem(req,cart);
			}else if(action.equals("removeItem")) {
				deleteItem(req,cart);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		resp.sendRedirect("Cart.jsp");
	}
	
	
	private void addItemToCart(HttpServletRequest req , Cart cart) {
		
		int itemId = Integer.parseInt(req.getParameter("menuId"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		
		MenuDaoImp menuImp = new MenuDaoImp();
		Menu menu = menuImp.getMenu(itemId);
				
		if(menu != null) {
			CartItem item = new CartItem(menu.getMenuId(), menu.getItemName(), menu.getPrice(), quantity, menu.getRestaurentId());
			cart.addItem(item);
		}
	}
	
	
	private void updateItem(HttpServletRequest req , Cart cart) {
		
		int itemId = Integer.parseInt(req.getParameter("itemId"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));	
		System.out.println("update quantity: " + quantity);
		cart.updateItem(itemId , quantity);	
	}
	
	
	private void deleteItem(HttpServletRequest req , Cart cart) {
		
		int itemId = Integer.parseInt(req.getParameter("itemId"));
		cart.deleteItem(itemId);
	}
	
}
