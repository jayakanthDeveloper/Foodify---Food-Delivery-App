<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Foodify | Register</title>
		<link rel="icon" href="imageSrc/FoodifyLogohead.png">
		<style>
			@import url('https://fonts.cdnfonts.com/css/poppins');
			
			* {
			    margin: 0;
			    padding: 0;
			    box-sizing: border-box;
			    font-family: 'Poppins', sans-serif;
			}
			
			.main {
			    height: 100vh;
			    display: flex;
			}
			
			/* LEFT IMAGE SECTION */
			#img {
			    position: relative;
			    width: 55%;
			    background: url('imageSrc/registerpagefoodimg.jpeg') center/cover no-repeat;
			    display: flex;
			    justify-content: center;
			    align-items: center;
			}
			
			/* TEXT OVER IMAGE */
			.image-text {
			    position: absolute;
			    color: white;
			    font-size: 38px;
			    font-weight: bold;
			    text-align: center;
			    max-width: 80%;
			    text-shadow: 2px 2px 8px rgba(0,0,0,0.6);
			    animation: fadeInUp 1s ease-in-out;
			}
			
			#img::before {
			    content: "";
			    position: absolute;
			    top: 0;
			    left: 0;
			    width: 100%;
			    height: 100%;
			    background: rgba(0,0,0,0.4); /* black with 40% opacity */
			    z-index: 1;
			}
			
			.image-text {
			    position: relative;
			    z-index: 2; /* ensures text stays above overlay */
			}
			
			.image-text span {
			    color: #ff6600;
			}
			
			/* RIGHT FORM SECTION */
			.form_div {
			    width: 45%;
			    background-color: #f9f9f9;
			    display: flex;
			    justify-content: center;
			    align-items: center;
			    /* border: 1px solid; */
			}
			
			form {
			    line-height: 10px;
			    padding-top: 5px;
			    height: 650px;
			    background-color: white;
			    padding:20px;
			    border-radius: 15px;
			    width: 100%;
			    max-width: 450px;
			    box-shadow: 0px 4px 30px rgba(0,0,0,0.1);
			    animation: fadeIn 0.6s ease-in-out;
			}
			
			h1 {
			    text-align: center;
			    margin-bottom: 20px;
			    font-size: 26px;
			    color: #ff6600;
			}
			
			label {
			    font-size: 14px;
			    font-weight: 500;
			}
			
			input, select {
			    height: 40px;
			    width: 100%;
			    padding: 0 10px;
			    margin: 8px 0 16px 0;
			    border: 1px solid #ccc;
			    border-radius: 8px;
			    outline: none;
			    transition: all 0.3s ease-in-out;
			}
			
			input:focus, select:focus {
			    border-color: #ff6600;
			    box-shadow: 0px 0px 6px rgba(255,102,0,0.3);
			}
			
			button {
			    font-weight: bold;
			    background-color: #ff6600;
			    width: 100%;
			    color: white;
			    border: none;
			    border-radius: 8px;
			    height: 40px;
			    cursor: pointer;
			    font-size: 16px;
			    transition: 0.3s ease-in-out;
			}
			
			button:hover {
			    background-color: #e65500;
			    transform: translateY(-2px);
			    box-shadow: 0px 3px 10px rgba(0,0,0,0.2);
			}
			
			p {
			    font-size: 14px;
			    text-align: center;
			    margin-top: 15px;
			}
			
			p a {
			    color: #ff6600;
			    text-decoration: none;
			    font-weight: bold;
			}
			
			p a:hover {
			    text-decoration: underline;
			}
			
			/* ANIMATIONS */
			@keyframes fadeIn {
			    from {opacity: 0; transform: translateY(20px);}
			    to {opacity: 1; transform: translateY(0);}
			}
			
			@keyframes fadeInUp {
			    from {opacity: 0; transform: translateY(40px);}
			    to {opacity: 1; transform: translateY(0);}
			}
		</style>
	</head>
	<body>
	    <div class="main">
	        
	        <div class="form_div">
	            <form action="callUserRegistrationServlet" method="post">
	                <h1>Register</h1>
	                <label>Full Name</label>
	                <input type="text" name="FullName" required>
	                
	                <label>Email</label>
	                <input type="email" name="Email" required>
	                
	                <label>UserName</label>
	                <input type="text" name="UserName" required>
	                
	                <label>Password</label>
	                <input type="password" name="Password" required>
	                
	                <label>Phone Number</label>
	                <input type="number" name="Phone number" required>
	                
	                <label>Address</label>
	                <input type="text" name="Address" required>
	                         
	                <label>Role</label>
	                <select name="Role" required>
	                    <option value="">-- Select Role --</option>
	                   <option value="Customer">Customer</option>
	                            <option value="Restaurant admin">Restaurant admin</option>
	                            <option value="Delivery Agent">Delivery Agent</option>
	                            <option value="Super Admin">Super Admin</option>
	                </select>
	                
	                <button type="submit">Sign Up</button>
	                
	                <p>Already have an account? <a href="Login.jsp">Login</a></p>
	            </form>
	        </div>
	        <div id="img">
	            <div class="image-text">
	                Welcome to <span>Foodify</span><br>
	                Fresh Food, Faster Service!
	            </div>
	        </div>
	    </div>
	</body>
</html>
