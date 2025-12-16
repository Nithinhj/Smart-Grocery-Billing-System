package SmartGroceryBillingSystem;

import java.util.ArrayList;


public class ShoppingCart {
	private ArrayList<Item> items;
	public ShoppingCart() {
		items= new ArrayList<>();
	}
	public void addItem(Item item) {
		items.add(item);
		
	}
	public void removeItem(Item item) {
		items.remove(item);
		
	}
	public void removeItem(String name) {
		for(Item item:items) {
			if(item.getName().equalsIgnoreCase(name)) {
				items.remove(item);
				break;
			}
		}
	
	}
	public void viewCart() {
		for(Item item:items) {
			System.out.println(item);

			
		}
	}
	/*public double calculateTotal(Item item) {
		double total=item.getPrice()*item.getQuantity();
		return total;
	}*/
	 public double calculateTotal() {
		 double grandTotal = 0;
		 for(Item item:items) {
			 double baseAmount=item.getPrice()*item.getQuantity();
			 double discount=0;
			 
			 if(item instanceof Discountable) {
				 Discountable d=(Discountable)item;
				 discount=d.getDiscount();
				 
				
				 
			 }
			 grandTotal+=(baseAmount-discount);
		 }
		 return grandTotal;
	 }
	

}
