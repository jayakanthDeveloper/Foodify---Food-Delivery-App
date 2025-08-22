<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
  
<%@ page import="java.util.List" %>
<%@ page import="com.tap.Models.Restaurant" %>
<%@ page import="com.tap.Models.User" %>
<%@ page import="com.tap.DaoImp.Cart" %>

<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Foodify</title>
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
		
		
		
		html {
		  scroll-behavior: smooth;
		}
		
		#Foodify-logo{
		    padding-top: 20px;
		    margin-left: 160px;
		    width:160px;
		    height:160px;
		}
		.main{
		    height: 100vh;
		    width: 100vw;
		    overflow: hidden;
		}
		
		.main-page{
		    width: 99vw;
		    overflow: hidden;
		 }
		  
		.Hero{
		    width: 80%;
		    margin: auto;
		  }
		  
		.main-hero{
		  margin-top: 30px;
		  padding-left: 30px;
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
		
		.a-nav{
		    height: 50px;
		    margin-left: auto;
		    width: 650px;
		    display: flex;
		    align-items: center;
		}
		
		.a-nav a,.a-nav img{
		    margin-left: 60px;
		    color: rgb(0, 0, 0);
		    font-weight: 500;
		}
		
		.a-nav a:hover{
		    color: red;
		}
		
		.main-hero{
		    display: flex;
		    margin-left: auto;
		}
		
		#main-hero-img img{
		    padding-top: 50px;
		    width: 650px;
		    height : 550px;
		}
		
		
		.hero-sec{
		    margin-top: 130px;
		    line-height: 70px;
		    margin-bottom: 60px;
		}
		
		h2{
		    font-size: 50px;
		}
		
		h1{
		    
		    font-size: 70px;
		    color: red;
		}
		
		
		#home-biriyani{
		    position: absolute;
		    margin-top: 8%;
		}
		#home-biriyani img{
		    width: 180px;
		}
		
		#home-leg{
		    position: absolute;
		    margin-top: 35%;
		    margin-left: 93%;
		    width: 100px;
		    overflow: hidden;
		}
		#home-leg img{
		    padding: 0;
		    width: 180px;
		}
		
		#home-cake{
		   position: absolute;
		    margin-top: 39%;
		    margin-left: 23%;
		    width: 160px;
		    overflow: hidden;
		    height: 150px;
		}
		
		#home-cake img{
		    padding: 0;
		    width: 180px;
		}
		
		.card-div{
			display: flex;
		    justify-content: space-evenly;
		    padding-top: 30px;
		    flex-wrap: wrap;
		    gap: 40px;
		    width: 1200px;
		    margin: auto;	
		}
		
		.card{
			width: 350px;
		    height: 390px;
		    overflow: hidden;
		    border-radius: 20px;
		    color: black;
		}
		
		.card {
		    box-shadow: 0px 0px 10px rgba(0, 0, 0, 0.575);
		    transform: translateY(-8px);	
		  display: block;
		  overflow: hidden;
		  border-radius: 10px;
		  transition: transform 0.3s ease;
		}
		.card img {
		  width: 100%;
		  height: auto;
		  transition: transform 0.3s ease;
		}
		.card:hover img {
		  transform: scale(1.1);
		}
		
		.card img{
			width: 100%;
		    height: 64%;
		}
		
		.viewAllRestaurant-div{
		    background-color: rgba(128, 128, 128, 0.064);
		    padding-bottom: 90px;
		}
		
		#exp-h3{
		    font-size: 25px;
		    padding-top: 10px;
		    margin-left: 10%;
		}
		
		.rest-det{
		    padding-top: 10px;
		    padding: 10px;
		    height: 130px;
		}
		
		.rat-eta{
		    margin-top: 15px;
		    display: flex;
		    justify-content: space-between;
		}
		
		#address{
		    color: gray;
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
		
		<div class="main-page">
  			<div class="main" id="main-page">
			
				<div id="home-biriyani">
					<img src="imageSrc/biriyani.png" alt="" >
				</div>
				<div id="home-leg">
					<img src="imageSrc/leg pice.png" alt="" >
				</div>
				<div id="home-cake">
					<img src="imageSrc/homeCake.png" alt="" >
				</div>
			
				<nav class="Home-nav">
					<a href=""><img src="imageSrc/FoodifyLogo.png" id="Foodify-logo" alt=""></a>
					<nav class="a-nav">
						<a href="#main-page">Home</a>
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
				
				<div class="Hero">
					<div class="main-hero">
					
						<div>
							<section class="hero-sec">
								<h2>
									Your Favorite
								</h2>
								<h1>
									Restaurants.
								</h1>
								<h2>
									One Click Away.
								</h2>
							</section>
							<p>Explore the best local flavors and national favorites—all in one place.</p>
							<p>Bringing your favorite dishes together on a single platform, just a few clicks away.</p>
						</div>
						<div id="main-hero-img">
							<img src="imageSrc/burger.png" alt="">
						</div>
						
					</div>
				</div>
			</div> 
						
		
		<%
			List<Restaurant> list = (List<Restaurant>) (request.getAttribute("RestaurantList"));
		%> 
		
			<div style="height: 2px; background-color: #eee; margin: 10px 0;"></div>
			
			<div class="viewAllRestaurant-div">
			
				<h3 id="exp-h3">Explore Restaurants</h3>
				<div class="card-div">
					 <%	for(Restaurant l:list) { %> 
						
							<a href="ViweMenuByRestaurantId?restaurantId=<%= l.getRestaurantId() %>" class="card">
							
								<img alt="" src="<%= l.getImagePath() %>">
								<div class="rest-det">
									<strong><%= l.getRestaurantName() %></strong>
									<p><%= l.getCusineType() %></p>
									<p id="address"> <%= l.getAddress() %></p>
									<div class="rat-eta">
										<p>&#11088; <%= l.getRating() %></p>
										<p>&#9201; <%= l.getEta() %></p>
									</div>
								</div>
								
							</a>
							
						<%}%> 
				</div>
				
			</div>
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