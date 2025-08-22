package com.tap.DaoImp;

import java.util.HashMap;
import java.util.Map;
import com.tap.Models.CartItem;

public class Cart {

	Map<Integer,CartItem> items;
	
	public Cart() {
		items = new HashMap<>();
	}
	
	
	public Map<Integer,CartItem> getItem() {
		return items;
	}
	
	
	public void addItem(CartItem item) {
		int itemId = item.getId();
		
		if(items.containsKey(itemId)) {
			CartItem existItem = items.get(itemId);
			existItem.setQuantity(existItem.getQuantity() + item.getQuantity());
		}else {
			items.put(itemId, item);
		}
	}
	
	
	public void addItemsFromReorder(int menuId,CartItem item) {
		items.put(menuId, item);	
	}
	
	
	public void updateItem(int itemId , int quantity) {
		if(items.containsKey(itemId)) {
			if(quantity<=0) {
				items.remove(itemId);
			}else {
				items.get(itemId).setQuantity(quantity);
			}
		}
	}
	
	
	public void deleteItem(int itemId) {
		items.remove(itemId);
	}
	
	
	public int gerGrantPrice() {
		int totalPrice = 0;
		for(CartItem item : getItem().values()) {
			totalPrice+= item.getPrice()*item.getQuantity();
		}
		return totalPrice;
	}
	
	
	public void clearCart() {
		items.clear();
	}
	
	
	public int getTotalPrice(int itemId) {
		CartItem existItem = items.get(itemId);
		return existItem.getQuantity()*existItem.getPrice();	
	}
	
	
	public int getQuantity() {
		int quantity = 0;
		for(CartItem item : getItem().values()) {
			quantity += item.getQuantity();
		}
		return quantity;
	}
}
