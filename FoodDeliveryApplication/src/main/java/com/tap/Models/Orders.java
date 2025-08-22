package com.tap.Models;

import java.sql.Timestamp;

public class Orders {
	
	private int ordersId;
	private int userId;
	private int restaurantId;
	private Timestamp orderdate;
	private int totalAmount;
	private String status;
	private String paymentMode;
	
	public Orders() {
		super();
	}

	public Orders(int userId, int restaurantId, int totalAmount, String status, String paymentMode) {
		super();
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.totalAmount = totalAmount;
		this.status = status;
		this.paymentMode = paymentMode;
	}

	public Orders(int ordersId, int userId, int restaurantId, Timestamp orderdate, int totalAmount, String status,
			String paymentMode) {
		super();
		this.ordersId = ordersId;
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.orderdate = orderdate;
		this.totalAmount = totalAmount;
		this.status = status;
		this.paymentMode = paymentMode;
	}

	
	public void setOrdersId(int ordersId) {
		this.ordersId = ordersId;
	}
	
	public void setUserId(int userId) {
		this.userId = userId;
	}
	
	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}
	
	public void setOrderdate(Timestamp orderdate) {
		this.orderdate = orderdate;
	}
	
	public void setTotalAmount(int totalAmount) {
		this.totalAmount = totalAmount;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}
	
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	
	
	public int getOrdersId() {
		return ordersId;
	}
	
	public int getUserId() {
		return userId;
	}
	
	public int getRestaurantId() {
		return restaurantId;
	}
	
	public Timestamp getOrderdate() {
		return orderdate;
	}
	
	public int getTotalAmount() {
		return totalAmount;
	}
	
	public String getStatus() {
		return status;
	}
	
	public String getPaymentMode() {
		return paymentMode;
	}

	
	@Override
	public String toString() {
		return "Orders [ordersId=" + ordersId + ", userId=" + userId + ", restaurantId=" + restaurantId + ", orderdate="
				+ orderdate + ", totalAmount=" + totalAmount + ", status=" + status + ", paymentMode=" + paymentMode
				+ "]";
	}

}
