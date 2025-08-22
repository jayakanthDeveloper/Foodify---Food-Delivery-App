package com.tap.Models;

public class CartItem {
	
	int id;
	String name;
	int price;
	int quantity;
	int restaurantId;
	
	public CartItem() {
		super();
	}

	public CartItem(int id, String name, int price, int quantity ,int restaurantId) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
		this.restaurantId = restaurantId;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}


	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getPrice() {
		return price;
	}

	public int getQuantity() {
		return quantity;
	}
	
	public int getrestaurantId() {
		return restaurantId;
	}


	@Override
	public String toString() {
		return "CartItem [id=" + id + ", name=" + name + ", price=" + price + ", quantity=" + quantity
				+ ", restaurantId=" + restaurantId + "]";
	}

}
