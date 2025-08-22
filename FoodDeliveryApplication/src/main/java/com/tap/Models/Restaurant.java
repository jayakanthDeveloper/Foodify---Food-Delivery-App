package com.tap.Models;

public class Restaurant {
	
	private int restaurantId;
	private String restaurantName;
	private String address;
	private String phone;
	private float rating;
	private String cusineType;
	private boolean isActive;
	private String eta;
	private int userId;
	private String imagePath;
	
	public Restaurant() {
		super();
	}

	public Restaurant(String restaurantName, String address, String phone, float rating, String cusineType,
			boolean isActive, String eta, int userId, String imagePath) {
		super();
		this.restaurantName = restaurantName;
		this.address = address;
		this.phone = phone;
		this.rating = rating;
		this.cusineType = cusineType;
		this.isActive = isActive;
		this.eta = eta;
		this.userId = userId;
		this.imagePath = imagePath;
	}

	public Restaurant(int restaurantId, String restaurantName, String address, String phone, float rating,
			String cusineType, boolean isActive, String eta, int userId, String imagePath) {
		super();
		this.restaurantId = restaurantId;
		this.restaurantName = restaurantName;
		this.address = address;
		this.phone = phone;
		this.rating = rating;
		this.cusineType = cusineType;
		this.isActive = isActive;
		this.eta = eta;
		this.userId = userId;
		this.imagePath = imagePath;
	}

	
	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}
	
	public void setRestaurantName(String restaurantName) {
		this.restaurantName = restaurantName;
	}
	
	public void setAddress(String address) {
		this.address = address;
	}
	
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	public void setRating(float rating) {
		this.rating = rating;
	}
	
	public void setCusineType(String cusineType) {
		this.cusineType = cusineType;
	}
	
	public void setIsActive(boolean isActive) {
		this.isActive = isActive;
	}
	
	public void setEta(String eta) {
		this.eta = eta;
	}
	
	public void setUserId(int userId) {
		this.userId = userId;
	}
	
	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

	
	public int getRestaurantId() {
		return restaurantId;
	}
	
	public String getRestaurantName() {
		return restaurantName;
	}
	
	public String getAddress() {
		return address;
	}
	
	public String getPhone() {
		return phone;
	}
	
	public float getRating() {
		return rating;
	}
	
	public String getCusineType() {
		return cusineType;
	}
	
	public boolean getIsActive() {
		return isActive;
	}
	
	public String getEta() {
		return eta;
	}
	
	public int getUserId() {
		return userId;
	}
	
	public String getImagePath() {
		return imagePath;
	}

	
	@Override
	public String toString() {
		return "Restaurant [restaurantId=" + restaurantId + ", restaurantName=" + restaurantName + ", address="
				+ address + ", phone=" + phone + ", rating=" + rating + ", cusineType=" + cusineType + ", isActive="
				+ isActive + ", eta=" + eta + ", userId=" + userId + ", imagePath=" + imagePath + "]";
	}
	
}
