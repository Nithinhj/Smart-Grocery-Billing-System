package SmartGroceryBillingSystem;



public class PackedItem extends Item implements Discountable{
	private String expiryDate;
	
	public PackedItem(String name,double price,double quantity,String expiryDate) {
		super(name, price, quantity);
		this.expiryDate=expiryDate;
		
	}

	public String getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(String expairyDate) {
		this.expiryDate = expairyDate;
	}
	
	@Override
	public double getDiscount() {
		double totalAmount=getPrice()*getQuantity();
		return totalAmount*0.05;
	}

	@Override
	public String toString() {
		return 	   "Item     :"+getName()+"\n"+
				   "Quantity :"+getQuantity()+"\n"+
				   " Price   :" +getPrice()+ "\n"+
				   " Expairy :"+getExpiryDate();
	}

	
}
