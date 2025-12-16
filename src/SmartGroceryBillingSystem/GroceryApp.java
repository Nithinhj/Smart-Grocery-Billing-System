package SmartGroceryBillingSystem;

import java.util.Scanner;




public class GroceryApp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		ShoppingCart cart = new ShoppingCart();
		int choice;
		do {
			System.out.println("\n==== SHOPPING CART MENU ====");
			System.out.println("1. Add Grocery Item");
			System.out.println("2. Add Packed Item");
			System.out.println("3. Add Electric Item");
			System.out.println("4. Remove Item by Name");
			System.out.println("5. View Cart");
			System.out.println("6. Calculate Total");
			System.out.println("7. Exit");
			System.out.print("Enter choice: ");
			choice = sc.nextInt();
			sc.nextLine();
			switch (choice) {

			case 1:
				System.out.println("Enter name");
				String name = sc.nextLine();
				System.out.println("Price");
				double price = sc.nextDouble();
				System.out.println("Quantity");
				double quantity = sc.nextDouble();
				System.out.println("Weight");
				double weight = sc.nextDouble();

				cart.addItem(new GroceryItem(name, price, quantity, weight));
				System.out.println("Grocery item added ");
				break;
			case 2:
				System.out.print("Name: ");
				String pName = sc.nextLine();
				System.out.print("Price: ");
				double pPrice = sc.nextDouble();
				System.out.print("Quantity: ");
				double pQty = sc.nextDouble();
				sc.nextLine();
				System.out.print("Expiry Date: ");
				String expiry = sc.nextLine();
				cart.addItem(new PackedItem(pName, pPrice, pQty, expiry));
				System.out.println("Packed item added");
				break;
			case 3:
				System.out.print("Name: ");
				String eName = sc.nextLine();
				System.out.print("Price: ");
				double ePrice = sc.nextDouble();
				System.out.print("Quantity: ");
				double eQty = sc.nextDouble();
				System.out.print("Warranty (months): ");
				double warranty = sc.nextDouble();
				cart.addItem(new ElectricItem(eName, ePrice, eQty, warranty));
				System.out.println("Electric item added ");
				break;
			case 4:
				System.out.println("Enter name to remove");
				String removeItem = sc.nextLine();
				cart.removeItem(removeItem);
				System.out.println("Removed item successfully");
				break;
			case 5:
				cart.viewCart();
				break;
			case 6:
				double total = cart.calculateTotal();
				System.out.println("Toatal :" + total);
				break;
			case 7:
				System.out.println("Exiting...");
				break;
			default:
				System.out.println("Invalid choice");

			}

		} while (choice != 7);
		sc.close();
	}

}
