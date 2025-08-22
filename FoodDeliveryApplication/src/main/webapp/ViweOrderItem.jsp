<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.tap.Models.*, com.tap.DaoImp.*,com.tap.DaoImp.OrderItemDaoImp" %>
<%@ page import="java.time.format.DateTimeFormatter, java.sql.Timestamp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Foodify | Order Details</title>
<link rel="icon" href="imageSrc/FoodifyLogohead.png">
<style>
    @import url('https://fonts.cdnfonts.com/css/poppins');

    body {
        font-family: 'Poppins', sans-serif;
        background-color: #f3f3f3;
        margin: 0;
        padding: 0;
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

			.a-nav a,.a-nav img{
			    margin-left: 60px;
			    color: rgb(0, 0, 0);
			    font-weight: 500;
			}
			
			.a-nav a:hover{
			    color: red;
			}
		.orderItem{
			
			padding-top: 100px;
		
		}
    .order-details-container {
        max-width: 700px;
        margin:0px auto 50px ;
        background: #fff;
        border-radius: 10px;
        padding: 20px;
        box-shadow: 0 2px 8px rgba(0,0,0,0.1);
    }

    .restaurant-header {
        font-size: 22px;
        font-weight: bold;
        margin-bottom: 10px;
    }

    .order-meta {
        font-size: 14px;
        color: #666;
        margin-bottom: 20px;
    }

    .order-meta span {
        margin-right: 15px;
    }

    .items-list {
        margin-top: 15px;
        border-top: 1px solid #ddd;
        padding-top: 10px;
    }

    .item {
        display: flex;
        align-items: center;
        justify-content: space-between;
        padding: 8px 0;
        border-bottom: 1px solid #eee;
    }

    .item img {
        width: 60px;
        height: 60px;
        object-fit: cover;
        border-radius: 6px;
        margin-right: 10px;
    }

    .item-info {
        flex: 1;
        display: flex;
        align-items: center;
    }

    .item-name {
        font-size: 15px;
        font-weight: 500;
    }

    .item-price {
        font-weight: bold;
        color: #333;
    }

    .summary {
        margin-top: 15px;
        font-size: 15px;
    }

    .summary div {
        display: flex;
        justify-content: space-between;
        margin-bottom: 6px;
    }

    .delivery-info {
        margin-top: 20px;
        padding-top: 10px;
        border-top: 1px solid #ddd;
        font-size: 14px;
    }

    .delivery-info strong {
        display: block;
        margin-bottom: 5px;
    }
    
    .back-btn-container {
    text-align: center;
    margin-top: 20px;
}

.order-btn {
    display: inline-block;
    padding: 8px 14px;
    border: none;
    border-radius: 6px;
    cursor: pointer;
    background-color: #ff6600;
    color: white;
    font-weight: bold;
    text-decoration: none;
    transition: background-color 0.2s;
    margin-bottom: 30px;
}

.order-btn:hover {
    background-color: #e65500;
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
</head>
<body>

<%
    int orderId = Integer.parseInt(request.getParameter("orderId"));
    OrdersDaoImp orderDao = new OrdersDaoImp();
    Orders order = orderDao.getOrders(orderId);

    RestaurantDaoImp restaurantDao = new RestaurantDaoImp();
    Restaurant restaurant = restaurantDao.getRestaurant(order.getRestaurantId());

    OrderItemDaoImp orderItemImp = new OrderItemDaoImp();
    List<OrderItem> items = orderItemImp.getOrderItemByOrderId(orderId);

    Timestamp ts = order.getOrderdate();
    String dateStr = ts.toLocalDateTime().format(DateTimeFormatter.ofPattern("MMM d, yyyy"));
    String timeStr = ts.toLocalDateTime().format(DateTimeFormatter.ofPattern("hh:mm a"));
    MenuDaoImp menuImp = new MenuDaoImp();
    UserDaoImp userImp = new UserDaoImp();
    
    Cart cart = (Cart) session.getAttribute("cart");
	User user = (User) session.getAttribute("user");
    

%>
	<nav class="Home-nav">
			<a href="ViweAllRestaurant.jsp"><img src="imageSrc/FoodifyLogo.png" id="Foodify-logo" alt=""></a>
			<nav class="a-nav">
				<a href="ViweAllRestaurant.jsp">Home</a>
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
	<div class="orderItem">
<div class="order-details-container">
    <div class="restaurant-header"><%= restaurant.getRestaurantName() %></div>
    <div class="order-meta">
        <span>Order ID: <%= order.getOrdersId() %></span>
        <span><%= dateStr %> | <%= timeStr %></span>
        <span>Status: <%= order.getStatus() %></span>
    </div>

    <div class="items-list">
        <% for(OrderItem item : items) { 
			    
        
        %>
            <div class="item">
                <div class="item-info">
                    <img src="<%= menuImp.getMenu(item.getMenuId()).getImagePath() %>" alt="">
                    <span class="item-name"><%= item.getQuantity() %>x <%= menuImp.getMenu(item.getMenuId()).getItemName() %></span>
                </div>
                <div class="item-price">₹<%=  item.getQuantity()*( menuImp.getMenu(item.getMenuId()).getPrice()) %></div>
            </div>
        <% } %>
    </div>

    <div class="summary">
        <div><span>Item Total:</span><span class="item-price">₹<%= order.getTotalAmount() %></span></div>
        <div><span>Paid via:</span><span><%= order.getPaymentMode() %></span></div>
    </div>

    <div class="delivery-info">
        <strong>Delivery To:</strong>
        <div><%= userImp.getuser(order.getUserId()).getName() %></div>
        <div><%= userImp.getuser(order.getUserId()).getAddress() %></div>
        <div>Ph: <%= userImp.getuser(order.getUserId()).getPhoneNumber() %></div>
    </div>
</div>
	</div>
	<div class="back-btn-container">
	    <a href="OrdersHistory.jsp" class="order-btn">← Back to Orders</a>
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
