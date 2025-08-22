<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Foodify | Checkout</title>
		<link rel="stylesheet" href="style.css">
		<link rel="icon" href="imageSrc/FoodifyLogohead.png">
		<style>
				@import url('https://fonts.cdnfonts.com/css/poppins');
				
				
		    body {
		        font-family: 'Poppins', sans-serif;
		        background-color: #f9f9f9;
		        margin: 0;
		        padding: 0;
		    }
		
		    .checkout-container {
		        max-width: 600px;
		        margin: 100px auto;
		        background-color: #fff;
		        padding: 40px 30px;
		        box-shadow: 0 8px 16px rgba(0,0,0,0.1);
		        border-radius: 10px;
		    }
		
		    .checkout-container h1 {
		        text-align: center;
		        margin-bottom: 30px;
		        color: #333;
		    }
		
		    .form-group {
		        margin-bottom: 20px;
		    }
		
		    label {
		        display: block;
		        margin-bottom: 8px;
		        font-weight: 500;
		        color: #333;
		    }
		
		    input[type="text"],select {
			    width: 100%;
			    padding: 12px 14px;
			    border: 1px solid #ccc;
			    border-radius: 6px;
			    font-size: 14px;
			    font-family: inherit;
			    line-height: 1.5;
			    box-sizing: border-box;
			    appearance: none; 
			}
			
		    input[type="submit"] {
		        width: 100%;
		        padding: 12px;
		        background-color: #28a745;
		        color: #fff;
		        border: none;
		        border-radius: 6px;
		        font-size: 16px;
		        font-weight: 600;
		        cursor: pointer;
		        transition: background-color 0.3s ease;
		    }
		
		    input[type="submit"]:hover {
		        background-color: #218838;
		    }
		</style>
	</head>
	<body>
	
	    <div class="checkout-container">
	        <h1>Checkout</h1>
	        <form action="CallProceedToCheckout" method="post">
	            <div class="form-group">
	                <label for="address">Delivery Address</label>
	                <input type="text" name="address" id="address" required>
	            </div>
	
	            <div class="form-group">
	                <label for="paymentMode">Payment Mode</label>
	                <select name="paymentMode" id="paymentMode" required>
	                    <option value="">-- Select Payment Method --</option>
	                    <option value="CashOnDelivery">Cash on Delivery</option>
	                    <option value="UPI">UPI</option>
	                    <option value="Credit Card">Credit Card</option>
	                    <option value="Debit Card">Debit Card</option>
	                    <option value="Net Banking">Net Banking</option>
	                    <option value="Wallets">Wallets</option>
	                </select>
	            </div>
	
	            <input type="submit" value="Place Order">
	        </form>
	    </div>
	
	</body>
</html>
