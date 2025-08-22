package com.tap.Models;

public class Menu {
	
	private int menuId;
	private int restaurentId;
	private String itemName;
	private String description;
	private int price;
	private float rating;
	private boolean isAvailable;
	private String imagePath;
	
	public Menu() {
		super();
	}

	public Menu(int restaurentId, String itemName, String description, int price, float rating, boolean isAvailable,
			String imagePath) {
		super();
		this.restaurentId = restaurentId;
		this.itemName = itemName;
		this.description = description;
		this.price = price;
		this.rating = rating;
		this.isAvailable = isAvailable;
		this.imagePath = imagePath;
	}

	public Menu(int menuId, int restaurentId, String itemName, String description, int price, float rating,
			boolean isAvailable, String imagePath) {
		super();
		this.menuId = menuId;
		this.restaurentId = restaurentId;
		this.itemName = itemName;
		this.description = description;
		this.price = price;
		this.rating = rating;
		this.isAvailable = isAvailable;
		this.imagePath = imagePath;
	}

	
	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}
	
	public void setRestautantId(int restaurentId) {
		this.restaurentId = restaurentId;
	}
	
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public void setPrice(int price) {
		this.price = price;
	}
	
	public void setRating(float rating) {
		this.rating = rating;
	}

	
	public void setIsAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	
	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}
	public int getMenuId() {
		return menuId;
	}
	
	public int getRestaurentId() {
		return restaurentId;
	}
	
	public String getItemName() {
		return itemName;
	}
	
	public String getDescription() {
		return description;
	}
	
	public int getPrice() {
		return price;
	}
	
	public float getRating() {
		return rating;
	}
	
	public boolean getIsAvailable() {
		return isAvailable;
	}
	
	public String getImagePath() {
		return imagePath;
	}

	
	@Override
	public String toString() {
		return "Menu [menuId=" + menuId + ", restautantId=" + restaurentId + ", itemName=" + itemName + ", description="
				+ description + ", price=" + price + ", rating=" + rating + ", isAvailable=" + isAvailable
				+ ", imagePath=" + imagePath + "]";
	}
	
}
