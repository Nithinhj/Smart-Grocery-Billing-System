package SmartGroceryBillingSystem;


public class GroceryItem extends Item implements Discountable{
	private double weightKg;
	
	public GroceryItem(String name,double price,double quantity,double weightKg) {
		super(name, price, quantity);
this.weightKg=weightKg;

	}

	public double getWeightKg() {
		return weightKg;
	}

	public void setWeightKg(double weightKg) {
		this.weightKg = weightKg;
	}
	@Override
	public double  getDiscount() {
		double totalAmount=getPrice()*getQuantity();
		return totalAmount*0.02;
		
		
	}

	@Override
	public String toString() {
		return "Item     :"+getName()+"\n"+
			   "Quantity :"+getQuantity()+"\n"+
			   " Price   :" +getPrice()+ "\n"+
			   " Weight  :"+getWeightKg();
	}	

}
