package SmartGroceryBillingSystem;



public class ElectricItem extends Item  implements Discountable{
	private double warrantyMonth;
	public ElectricItem(String name,double price,double quantity,double warrantyMonth) {
		super(name, price, quantity);
		this.warrantyMonth=warrantyMonth;
		
		
	}
	public double getWarrantyMonth() {
		return warrantyMonth;
	}
	public void setWarrantyMonth(double warrantyMonth) {
		this.warrantyMonth = warrantyMonth;
	}
	@Override
	public double getDiscount() {
		double totalAmount=getPrice()*getQuantity();
		return totalAmount*0.10;
	}
	
	@Override
	public String toString() {
		return 	   "Item            :"+getName()+"\n"+
				   "Quantity        :"+getQuantity()+"\n"+
				   " Price          :" +getPrice()+ "\n"+
				   " Warranty Month :"+getWarrantyMonth();
	}

}
