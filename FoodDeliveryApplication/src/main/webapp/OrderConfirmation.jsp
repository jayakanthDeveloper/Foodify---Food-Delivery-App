<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
	<head>
	    <meta charset="UTF-8">
	    <title>Foodify | Order Confirmed</title>
	    <link rel="stylesheet" href="order-confirmed.css">
	    <link rel="icon" href="imageSrc/FoodifyLogohead.png">
	</head>
	<style>
		@import url('https://fonts.cdnfonts.com/css/poppins');
				
				
		body {
		    margin: 0;
		    padding: 0;
		    background-color: #f6f6f6;
		 	font-family: 'Poppins', sans-serif;
		}
		
		.confirmation-container {
		    display: flex;
		    justify-content: center;
		    align-items: center;
		    height: 100vh;
		}
		
		.confirmation-card {
		    background: white;
		    padding: 40px;
		    border-radius: 15px;
		    box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
		    text-align: center;
		    max-width: 400px;
		    width: 100%;
		}
		
		.animation-wrapper {
		    display: flex;
		    justify-content: center;
		    margin-bottom: 20px;
		}
		
		dotlottie-wc {
		    width: 180px;
		    height: 180px;
		}
		
		h1 {
		    color: #2e7d32;
		    font-size: 22px;
		    font-weight: bold;
		    margin-bottom: 10px;
		}
		
		p {
		    color: #555;
		    font-size: 16px;
		    margin-bottom: 30px;
		}
		
		.home-button {
		    display: inline-block;
		    padding: 10px 25px;
		    background-color: #2e7d32;
		    color: white;
		    text-decoration: none;
		    border-radius: 6px;
		    font-weight: bold;
		}
		
		.home-button:hover {
		    background-color: #256b2a;
		}
			
	</style>
	<body>
	    <div class="confirmation-container">
	        <div class="confirmation-card">
	            <div class="animation-wrapper">
	                <dotlottie-wc 
	                    src="https://lottie.host/ea981a76-31a7-4093-86dc-34996dda5250/zYDqpkLOnD.lottie"
	                    speed="0.7" autoplay loop>
	                </dotlottie-wc>
	            </div>
	            <h1>Your order is confirmed</h1>
	            <p>Thank you for ordering with Foodify. Your food is being prepared 🍽️</p>
	            <a href="callAllResaturant" class="home-button">Go to Home</a>
	        </div>
	    </div>
	    <script src="https://unpkg.com/@lottiefiles/dotlottie-wc@0.6.2/dist/dotlottie-wc.js" type="module"></script>
	</body>
</html>
