<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ page import="java.util.List" %>
<%@ page import="com.tap.Models.Menu" %>
<%@ page import="com.tap.Models.User" %>
<%@ page import="com.tap.DaoImp.Cart" %>

<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Foodify | Menu</title>
		<link rel="stylesheet" href="ViweAllMenu.css">
		<link rel="icon" href="imageSrc/FoodifyLogohead.png">
	</head>
	<style>
	
			@import url('https://fonts.cdnfonts.com/css/poppins');
			
			*{
			    
			    font-family: 'Poppins', sans-serif;
			    margin: 0;
			    padding: 0;
			    box-sizing: border-box;
			}
			.Home-nav{
			    width: 100%;
			    display: flex;
			    align-items: center;
			    height: 70px;
			    background-color: rgb(251, 251, 251);
			    position: fixed;
			    z-index: 1000;
			    box-shadow: 0 0 4px rgb(181, 170, 170);
			}
			
			a{
			    text-decoration: none;
			}
			
			#Foodify-logo{
			    padding-top: 20px;
			    margin-left: 160px;
			    width:160px;
			    height:160px;
			}
			
			.a-nav{
			    height: 50px;
			    margin-left: auto;
			    width: 650px;
			    display: flex;
			    align-items: center;
			}
			#menu-head {
				padding-top:100px;
			    margin-left: 45%;
			}

			
			.a-nav a,.a-nav img{
			    margin-left: 60px;
			    color: rgb(0, 0, 0);
			    font-weight: 500;
			}
			
			.a-nav a:hover{
			    color: red;
			}
			
			.card {
			  display: flex;
			  justify-content: space-between;
			  align-items: center;
			  border-bottom: 1px solid #ddd;
			  padding: 16px;
			  max-width: 800px;
			}
			
			.left-content {
			  flex: 1;
			}
			
			.item-name {
			  font-weight: bold;
			  font-size: 1.2rem;
			  margin: 0;
			}
			
			.price {
			  font-weight: bold;
			  margin: 4px 0;
			}
			
			.rating {
			  color: green;
			  font-size: 0.9rem;
			}
			
			.description {
			  font-size: 0.9rem;
			  color: #555;
			}
			
			.right-content {
			  display: flex;
			  flex-direction: column;
			  align-items: center;
			}
			
			.right-content img {
			  width: 120px;
			  height: 90px;
			  object-fit: cover;
			  border-radius: 10px;
			}
			
			.add-btn {
			  background-color: #2e7d32;
			  color: white;
			  border: none;
			  padding: 8px 16px;
			  margin-top: 8px;
			  border-radius: 6px;
			  cursor: pointer;
			  font-weight: bold;
			}
			
			.all-menu{
			    width: 55%;
			    margin: auto;
			    align-items: center;
			}
			
			
			.footer {
			  background-color: #cecaca;
			  color: #000000; 
			  padding: 40px 20px 10px;
			  font-family: sans-serif;
			  font-size: 14px;
			  border-top: 2px solid #ffffff;
			
			}
			
			.footer-links h4,
			.footer-links a,
			.footer-logo p,
			.footer-bottom {
			  color: #000000;
			}
			
			.footer-links a:hover {
			  color: #ffffff;
			}
			
			.footer-bottom {
			  color: #aaa;
			}
			
			
			.footer-content {
			  display: flex;
			  flex-wrap: wrap;
			  justify-content: space-between;
			  max-width: 1200px;
			  margin: auto;
			}
			
			.footer-logo img {
			  width: 120px;
			  margin-bottom: 10px;
			}
			
			.footer-logo p {
			  max-width: 200px;
			  color: #413f3f;
			}
			
			.footer-links {
			  display: flex;
			  gap: 40px;
			}
			
			.footer-links div {
			  display: flex;
			  flex-direction: column;
			}
			
			.footer-links h4 {
			  font-size: 16px;
			  margin-bottom: 8px;
			  color: #000000;
			}
			
			.footer-links a {
			  color: #333333;
			  text-decoration: none;
			  margin-bottom: 6px;
			  transition: color 0.3s ease;
			}
			
			.footer-links a:hover {
			  color: #e1411a;
			}
			
			.footer-bottom {
			  text-align: center;
			  margin-top: 30px;
			  padding-top: 10px;
			  border-top: 1px solid #ddd;
			  color: #777;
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
	
		<h1 id="menu-head">MENU</h1>
		
		<% List<Menu> menu = (List<Menu>)(request.getAttribute("AllMenu")); %>
		<div class="all-menu">
	        <% for(Menu m : menu){ %>
			
			<div class="card">
	            <div class="left-content">
	                <h3 class="item-name"><%= m.getItemName() %></h3>
	                <p class="price">&#8377;<%= m.getPrice() %></p>
	                <p class="rating">&#9733;<%= m.getRating() %></p>
	                <p class="description"><%= m.getDescription() %></p>
	            </div>
	            <div class="right-content">
	                <img src="<%= m.getImagePath() %>">
	                <form action="callCartItemServlet" method="post">
	                	<input type="hidden" name="menuId" value="<%= m.getMenuId() %>">
	                	<input type="hidden" name="quantity" value="1">
	                	<input type="hidden" name="restaurantId" value="<%= m.getRestaurentId() %>">
	                	<input type="hidden" name="action" value="addItem">
		                <button class="add-btn" type="submit" value="addToCart">ADD</button>
	                </form>
	            </div>
	        </div>
		<% } %>
	    </div>
		
	</body>
	<footer class="footer">
	  <div class="footer-content">
	    <div class="footer-logo">
	      <img src="imageSrc/FoodifyLogo.png" alt="Foodify" />
	      <p>Delivering deliciousness to your doorstep.</p>
	    </div>
	
	    <div class="footer-links">
	      <div>
	        <h4>Company</h4>
	        <a href="#">About Us</a>
	        <a href="#">Careers</a>
	        <a href="#">Blog</a>
	      </div>
	      <div>
	        <h4>Support</h4>
	        <a href="#">Help Center</a>
	        <a href="#">Terms</a>
	        <a href="#">Privacy</a>
	      </div>
	      <div>
	        <h4>Follow Us</h4>
	        <a href="#">Instagram</a>
	        <a href="#">Facebook</a>
	        <a href="#">X (Twitter)</a>
	      </div>
	    </div>
	  </div>
	
	  <div class="footer-bottom">
	    &copy; 2025 <strong>Foodify</strong>. All rights reserved.
	  </div>
	</footer>
</html>