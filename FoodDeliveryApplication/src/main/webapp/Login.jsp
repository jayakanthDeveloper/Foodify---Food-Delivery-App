<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Foodify | Login</title>
		<link rel="icon" href="imageSrc/FoodifyLogohead.png">
	</head>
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
		
		#img {
		    position: relative;
		    width: 60%;
		    background: linear-gradient(to bottom right, rgba(0,0,0,0.4), rgba(0,0,0,0.6)),
		                url('imageSrc/registerpagefoodimg.jpeg') center/cover no-repeat;
		    color: white;
		    display: flex;
		    justify-content: center;
		    align-items: center;
		    padding: 40px;
		}
		
		.image-text {
		    text-align: center;
		    font-size: 40px;
		    font-weight: bold;
		    line-height: 1.3;
		    max-width: 80%;
		    text-shadow: 2px 2px 8px rgba(0,0,0,0.6);
		    animation: fadeInUp 1s ease-in-out;
		}
		
		.image-text span {
		    color: #ff6600; 
		}
		
		.form_div {
		    width: 40%;
		    background-color: #f9f9f9;
		    display: flex;
		    justify-content: center;
		    align-items: center;
		}
		
		form {
		    background-color: white;
		    padding: 30px 40px;
		    border-radius: 15px;
		    width: 100%;
		    max-width: 350px;
		    box-shadow: 0px 4px 30px rgba(0,0,0,0.1);
		    animation: fadeIn 0.6s ease-in-out;
		}
		
		h1 {
		    text-align: center;
		    margin-bottom: 25px;
		    font-size: 26px;
		    color: #ff6600;
		}
		
		label {
		    font-size: 14px;
		    font-weight: 500;
		}
		
		input {
		    height: 40px;
		    width: 100%;
		    padding: 0 10px;
		    margin: 8px 0 18px 0;
		    border: 1px solid #ccc;
		    border-radius: 8px;
		    outline: none;
		    transition: all 0.3s ease-in-out;
		}
		
		input:focus {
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
	<body>
	    <div class="main">
	        <div id="img">
	            <div class="image-text">
	                Welcome to <span>Foodify</span><br>
	                Taste the Best, Delivered Fresh!
	            </div>
	        </div>
	        <div class="form_div">
	            <form action="callLogin" method="post">
	                <h1>Login</h1>
	                <label>UserName</label>
	                <input type="text" name="UserName" required>
	                
	                <label>Password</label>
	                <input type="password" name="Password" required>
	                
	                <button type="submit">Login</button>
	                
	                <p>New User? <a href="Registration.jsp">Register</a></p>
	            </form>
	        </div>
	    </div>
	</body>
</html>
