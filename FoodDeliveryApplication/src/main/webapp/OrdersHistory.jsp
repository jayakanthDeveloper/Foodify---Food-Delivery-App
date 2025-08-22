<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@page import="com.tap.DaoImp.RestaurantDaoImp"%>
<%@ page import="java.util.List" %>
<%@ page import="com.tap.Models.Orders" %>
<%@ page import="java.sql.Timestamp" %>
<%@ page import="java.time.LocalDate" %>
<%@ page import="java.time.LocalTime" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="com.tap.Models.Restaurant" %>
<%@ page import="com.tap.DaoImp.Cart" %>
<%@ page import="com.tap.Models.User" %>
<%@ page import="com.tap.DaoImp.OrdersDaoImp" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Foodify | Order History</title>
		<link rel="icon" href="imageSrc/FoodifyLogohead.png">
	
		<style>
			@import url('https://fonts.cdnfonts.com/css/poppins');
			*{
				 font-family: 'Poppins', sans-serif;
				 margin: 0;
			     padding: 0;
			     box-sizing: border-box;	     
			 }		
					
			html, body {
			    height: 100%;
			    margin: 0;
			    display: flex;
			    flex-direction: column;
			}
		
			.main-content {
			    flex: 1; 
			}
		
		    body {
		      background-color: #f3f3f3;
		      margin: 0;
		      height: 100vh;
		    }
		
		    .order-history {
		    padding-top:100px;
		      max-width: 600px;
		      margin: 0 auto;
		    }
		
		    h2 {
		      text-align: center;
		      margin-bottom: 30px;
		    }
		
		    .order-card {
		      background-color: #fff;
		      border-radius: 10px;
		      padding: 16px;
		      margin-bottom: 25px;
		      box-shadow: 0 2px 8px rgba(0,0,0,0.1);
		    }
		
		    .order-status {
		      font-weight: bold;
		      color: green;
		      margin-bottom: 8px;
		    }
		
		    .order-meta {
		      font-size: 14px;
		      color: #555;
		      margin-bottom: 12px;
		      display: flex;
		      justify-content: space-between;
		    }
		
		    .order-body {
		      display: flex;
		      align-items: center;
		      gap: 15px;
		    }
		
		    .order-body img {
		      width: 80px;
		      height: 80px;
		      object-fit: cover;
		      border-radius: 8px;
		    }
		
		    .order-info {
		      flex: 1;
		    }
		
		    .order-info h3 {
		      margin: 0 0 8px 0;
		      font-size: 18px;
		    }
		
		    .order-actions {
		      margin-top: 10px;
		    }
		
		    .order-actions button {
		      padding: 8px 14px;
		      border: none;
		      border-radius: 6px;
		      cursor: pointer;
		      background-color: #ff6600;
		      color: white;
		      font-weight: bold;
		      margin-right: 10px;
		      transition: background-color 0.2s;
		    }
		
		    .order-actions button:hover {
		      background-color: #e65500;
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
					
			.order-btn {
				padding: 8px 14px;
				border: none;
				border-radius: 6px;
			    cursor: pointer;
				background-color: #ff6600;
			    color: white;
			    font-weight: bold;
			    margin-right: 10px;
			    transition: background-color 0.2s;
			}
					
			.order-btn:hover {
			  background-color: #e65500;
			}
					
			.no-orders {
			    text-align: center;
			    padding: 60px 20px;
			    background-color: #fff;
			    border-radius: 10px;
			    box-shadow: 0 2px 8px rgba(0,0,0,0.1);
			    max-width: 500px;
			    margin: 50px auto;
			}
			
			.no-orders img {
			    width: 150px;
			    height: auto;
			    margin-bottom: 20px;
			    opacity: 0.9;
			}
			
			.no-orders h3 {
			    font-size: 22px;
			    margin-bottom: 10px;
			    color: #333;
			}
			
			.no-orders p {
			    font-size: 15px;
			    color: #555;
			    margin-bottom: 20px;
			}
			
			.explore-btn {
			    display: inline-block;
			    padding: 10px 18px;
			    background-color: #ff6600;
			    color: white;
			    font-weight: bold;
			    border-radius: 6px;
			    text-decoration: none;
			    transition: background-color 0.2s;
			}
			
			.explore-btn:hover {
			    background-color: #e65500;
			}
						
						
			.footer {
			 background-color: #cecaca;
			color: #000000; /* Light text for visibility */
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
	  </head>
	  <body>
	
		<%
		
			OrdersDaoImp orderImp = new OrdersDaoImp();
			
			RestaurantDaoImp restaurantImp = new RestaurantDaoImp();
			Cart cart = (Cart) session.getAttribute("cart");
			User user = (User) session.getAttribute("user");
			List<Orders> list = orderImp.getOrdersByUserId(user.getUserId());
			System.out.println(list);
			
		%>
		
		<nav class="Home-nav">
				<a href="callAllResaturant"><img src="imageSrc/FoodifyLogo.png" id="Foodify-logo" alt=""></a>
				<nav class="a-nav">
					<a href="callAllResaturant">Home</a>
					<%
						if(cart != null){
					%>
						<a href="Cart.jsp">Cart(<%= cart.getQuantity() %>)</a>
					<% 
						}else{
					%>
							<a href="Cart.jsp">Cart</a>
					<%
						}
					%>
						
					
						<a href="CallViweOrders?UserId=<%= user.getUserId() %>">Orders</a>
						<a href="callLogoutServlet">Logout</a>
						<img src="https://cdn-icons-png.flaticon.com/128/149/149071.png" class="profile-icon" width="30px" height="30px" alt="User">
						<span class="username"><%= user.getUserName() %></span>
				
				</nav>
			</nav>
			<div class="main-content">
				<div class="order-history">
			    <h2>Your Order History</h2>
		<%	
			if(!list.isEmpty()){
				
				for(Orders o : list) {
					Restaurant restautant = restaurantImp.getRestaurant(o.getRestaurantId());
					Timestamp timestamp = o.getOrderdate();
					LocalDate date = timestamp.toLocalDateTime().toLocalDate();
					LocalTime time = timestamp.toLocalDateTime().toLocalTime();
					DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy");
					DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm a");
		
					String formattedDate = date.format(dateFormatter);
					String formattedTime = time.format(timeFormatter);
			
		%>
			    <div class="order-card">
			      <div class="order-status"><%= o.getStatus() %></div>
			      <div class="order-meta">
			        <span><%= formattedDate %> | <%= formattedTime %></span>
			        <span>Order ID: <%= o.getOrdersId() %></span>
			        <span>Total: ₹<%= o.getTotalAmount() %></span>
			      </div>
			      <div class="order-body">
			        <img src="<%= restautant.getImagePath() %>" alt="Restaurant Image">
			        <div class="order-info">
			          <h3><%= restautant.getRestaurantName() %></h3>
			          <div class="order-actions">
						    <form action="ViweOrderItem.jsp" style="display:inline;">
						        <input type="hidden" name="orderId" value="<%= o.getOrdersId() %>">
						        <button type="submit" class="order-btn">View Details</button>
						    </form>
						    <form action="ReorderServlet" style="display:inline;">
						        <input type="hidden" name="orderId" value="<%= o.getOrdersId() %>">
						        <button type="submit" class="order-btn">Reorder</button>
						    </form>
					  </div>
			        </div>
			      </div>
			    </div>
			
		
		<%		
			}
		} else { 
		%>
		    <div class="no-orders">
		        <img src="imageSrc/cartEmpty.png" alt="No Orders" />
		        <h3>No orders yet</h3>
		        <p>Looks like you haven’t placed any orders. Start exploring our delicious options now!</p>
		        <a href="callAllResaturant" class="explore-btn">Explore Restaurants</a>
		    </div>
		<% 
			}
		%>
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