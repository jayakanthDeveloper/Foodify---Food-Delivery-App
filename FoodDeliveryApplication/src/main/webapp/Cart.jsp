
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%@ page import="com.tap.DaoImp.Cart" %>
<%@ page import="com.tap.Models.CartItem" %>
<%@ page import="com.tap.Models.Menu" %>
<%@ page import="com.tap.DaoImp.MenuDaoImp" %>
<%@ page import="com.tap.Models.User" %>

<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Foodify | Your Cart</title>
		<link rel="stylesheet" href="Cart.css">
		<link rel="icon" href="imageSrc/FoodifyLogohead.png">
	</head>
	<style>
		@import url('https://fonts.cdnfonts.com/css/poppins');
		
		* {
		    font-family: 'Poppins', sans-serif;
		    margin: 0;
		    padding: 0;
		    box-sizing: border-box;
		}
		
		body {
		    background-color: #f4f4f4;
		}
		
		h1 {
		    text-align: center;
		    color: #333;
		    padding-top: 100px;
		}
		
		.cart-container {
		    max-width: 900px;
		    margin: 0 auto;
		    background-color: #fff;
		    padding: 20px;
		    border-radius: 12px;
		    box-shadow: 0 4px 8px rgba(0,0,0,0.1);
		}
		
		.Home-nav {
		    width: 100%;
		    display: flex;
		    align-items: center;
		    height: 70px;
		    background-color: rgb(251, 251, 251);
		    position: fixed;
		    z-index: 1000;
		    box-shadow: 0 0 4px rgb(181, 170, 170);
		}
		
		a {
		    text-decoration: none;
		}
		
		#Foodify-logo {
		    padding-top: 20px;
		    margin-left: 160px;
		    width: 160px;
		    height: 160px;
		}
		
		.a-nav {
		    height: 50px;
		    margin-left: auto;
		    width: 650px;
		    display: flex;
		    align-items: center;
		}
		
		.a-nav a, .a-nav img {
		    margin-left: 60px;
		    color: rgb(0, 0, 0);
		    font-weight: 500;
		}
		
		.a-nav a:hover {
		    color: red;
		}
		
		.cart-item {
		    display: flex;
		    align-items: center;
		    justify-content: space-between;
		    border-bottom: 1px solid #ddd;
		    padding: 15px 0;
		}
		
		.cart-item img {
		    width: 100px;
		    height: 80px;
		    object-fit: cover;
		    border-radius: 8px;
		}
		
		.item-info {
		    flex: 2;
		    padding: 0 15px;
		}
		
		.item-info p {
		    margin: 5px 0;
		}
		
		.item-controls {
		    display: flex;
		    align-items: center;
		    gap: 8px;
		    margin-top: 10px;
		}
		
		.qty-btn {
		    padding: 5px 10px;
		    font-size: 14px;
		    font-weight: bold;
		    border: none;
		    background-color: #eee;
		    border-radius: 4px;
		    cursor: pointer;
		}
		
		.qty-display {
		    font-size: 16px;
		    padding: 0 5px;
		}
		
		.remove-btn {
		    padding: 6px 12px;
		    font-size: 14px;
		    font-weight: 500;
		    background-color: #dc3545; 
		    color: #fff;
		    border: none;
		    border-radius: 5px;
		    cursor: pointer;
		    transition: background-color 0.3s ease;
		}
		
		.remove-btn:hover {
		    background-color: #f70a26; 
		}
		
		.item-controls button:disabled {
		    background-color: #ccc;
		    cursor: not-allowed;
		}
		
		.action-buttons {
		    display: flex;
		    justify-content: center;
		    align-items: center;
		    gap: 20px;
		    margin-top: 20px;
		}
		
		.action-buttons a,
		.action-buttons input[type="submit"] {
		    background-color: #28a745;
		    color: white;
		    padding: 10px 18px;
		    border: none;
		    border-radius: 6px;
		    font-size: 16px;
		    text-decoration: none;
		    cursor: pointer;
		    display: inline-block;
		}
		
		.action-buttons a:hover,
		.action-buttons input[type="submit"]:hover {
		    background-color: #218838;
		}
		
		.action-buttons input[type="submit"] {
		    font-family: inherit;
		}
		
		.empty-cart {
		    text-align: center;
		    padding: 60px 20px;
		    background-color: #fff;
		    border-radius: 12px;
		    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.05);
		    max-width: 700px;
		    margin: 100px auto;
		}
		
		.empty-cart h2 {
		    color: #555;
		    font-size: 28px;
		    margin-bottom: 10px;
		}
		
		.empty-cart p {
		    font-size: 16px;
		    color: #777;
		    margin-bottom: 25px;
		}
		
		.browse-btn {
		    display: inline-block;
		    background-color: #007bff;
		    color: white;
		    padding: 12px 24px;
		    border-radius: 6px;
		    text-decoration: none;
		    font-weight: 500;
		    transition: background-color 0.3s ease;
		}
		
		.browse-btn:hover {
		    background-color: #0056b3;
		}
			
	</style>

	<body>
	<%
		
			User user = (User) session.getAttribute("user");
			Cart cart = (Cart) session.getAttribute("cart");
		
		%>
		<nav class="Home-nav">
			<a href="callAllResaturant"><img src="imageSrc/FoodifyLogo.png" id="Foodify-logo" alt=""></a>
			<nav class="a-nav">
				<a href="callAllResaturant">Home</a>
				<%
					if(cart != null && cart.getQuantity()>0){
				%>
					<a href="Cart.jsp">Cart(<%= cart.getQuantity() %>)</a>
				<% 
					}else{
				%>
						<a href="Cart.jsp">Cart</a>
				<%
					}
			
				if(user == null){
		%>
					<a href="Login.jsp">Login</a>
					<a href="Registration.jsp">Sign up</a>
			
			<% 		
				}else{
			%>	
					<a href="CallViweOrders?UserId=<%= user.getUserId() %>">Orders</a>
					<a href="callLogoutServlet">Logout</a>
					<img src="https://cdn-icons-png.flaticon.com/128/149/149071.png" class="profile-icon" width="30px" height="30px" alt="User">
					<span class="username"><%= user.getUserName() %></span>
			<% 		
				}
			%>
			</nav>
		</nav>
		
    	<h1 id="yourcart">Your Cart</h1>

	    <div class="cart-container">
	    
	         <% 
	         
	            Integer restaurantId = (Integer)(session.getAttribute("restaurantId"));
	            Menu menu = new Menu();
	            MenuDaoImp menuImp = new MenuDaoImp();
	
	            int menuId;
	            if(cart != null && !cart.getItem().values().isEmpty()){
	                for(CartItem  item : cart.getItem().values() ){
	                    menuId = item.getId();
	                    Menu getmenu = menuImp.getMenu(menuId);
	                    String menuImgPath = getmenu.getImagePath();
	         %> 
	         
		        <div class="cart-item">
		             <img alt="" src="<%= menuImgPath %>"> 
		           
		            <div class="item-info">
		                <p><strong><%= getmenu.getItemName() %></strong></p> 
		                <p>Price: ₹<%= item.getPrice() %></p> 
		                <p>Total: ₹<%= item.getPrice()*item.getQuantity() %></p>
		            </div>
		
		            <div class="item-controls">
					    <form action="callCartItemServlet" method="post" style="display:inline;">
					        <input type="hidden" name="itemId" value="<%= item.getId() %>">
					        <input type="hidden" name="quantity" value="<%= item.getQuantity() - 1 %>">
					        <input type="hidden" name="restaurantId" value="<%= item.getrestaurantId() %>">
					        <input type="hidden" name="action" value="updateItem">
					        <button type="submit" class="qty-btn" <% if(item.getQuantity()==1){ %> disabled <% } %>>-</button>
					    </form>
					
					    <span class="qty-display"><%= item.getQuantity() %></span>
					
					    <form action="callCartItemServlet" method="post" style="display:inline;">
					        <input type="hidden" name="itemId" value="<%= item.getId() %>">
					        <input type="hidden" name="quantity" value="<%= item.getQuantity() + 1 %>">
					        <input type="hidden" name="restaurantId" value="<%= item.getrestaurantId() %>">
					        <input type="hidden" name="action" value="updateItem">
					        <button type="submit" class="qty-btn">+</button>
					    </form>
					
					    <form action="callCartItemServlet" method="post" style="display:inline;">
					        <input type="hidden" name="itemId" value="<%= item.getId() %>">
					        <input type="hidden" name="restaurantId" value="<%= session.getAttribute("restaurantId") %>">
					        <input type="hidden" name="action" value="removeItem">
					        <button type="submit" class="remove-btn" style="background-color: #dc3545;">Remove</button>
					    </form>
					</div>
		        </div>
		        
	        <%  
	        		}
	        %> 
		    	<div style="text-align:right; font-weight:bold; font-size:18px;">Grant Price : <%= cart.gerGrantPrice() %></div>	
	    </div>
    
        
		<div class="action-buttons">
		    <a href="ViweMenuByRestaurantId?restaurantId=<%= session.getAttribute("restaurantId")%>">Add more items</a>
		    
		    <form action="ProceedCheckOut.jsp" method="post">
		        <input type="submit" value="Proceed to checkout"> 
		    </form>
		</div>
		<% 
			} else { 
		%>
			    <div class="empty-cart">
			        <h2>Your cart is empty 🛒</h2>
			        <p>Looks like you haven't added anything yet.</p>
			        <%
			        	if(restaurantId != null){
			        %>
					        <a href="ViweMenuByRestaurantId?restaurantId=<%= session.getAttribute("restaurantId") %>" class="browse-btn">
					            Browse Menu
					        </a>
			        
			        <% 
			        	}else{
			        %>		
			        		 <a href="callAllResaturant" class="browse-btn">
					            Browse Menu
					        </a>
			        <%		
			        	}
			        %>
			    </div>
		<% 
			} 
		%>

	</body>
</html>
