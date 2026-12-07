// Contestant Number = 01234567

package abc;

import java.text.DecimalFormat;
import java.util.Random;
import java.util.Scanner;

public class PointOfSale {
	// Variables used in multiple methods
	static DecimalFormat moneyFormat;
	static Scanner sc;

	/**
	 * Runs when the program starts.
	 *
	 * @param args Input arguments when running the program. Not used.
	 */
	public static void main(String[] args) {
		moneyFormat = new DecimalFormat("$0.00");
		sc = new Scanner(System.in);
		// Generate password
		Random rand = new Random();
		int pw = rand.nextInt(10) + 10; // [10, 20)
		// Have user enter password
		boolean goodPW = false;
		while (!goodPW) {
			int total = 0;
			System.out.print("Enter password (" + pw + "): ");
			String input = sc.nextLine().trim();
			for (int i = 0; i < input.length(); i++) // for each input char
			{
				try {
					int value = Integer.parseInt(input.substring(i, i + 1));
					total += value;
				} catch (NumberFormatException ex) {
				}
			}
			if (total == pw)
				goodPW = true;
			else
				System.out.println("Error: Incorrect password");
		}
		System.out.println();
		// Run the main part of PointOfSale
		while (true) // for each customer
		{
			double subtotal = 0;
			boolean finishedWithCustomer = false;
			while (!finishedWithCustomer) // while the customer isn't yet finished
			{
				// Display the menu
				System.out.println("Menu:");
				System.out.println("1) Regular Coffee ($7.99)");
				System.out.println("2) Breakfast Croissant ($5.99)");
				System.out.println("9) Total the order");
				System.out.println("0) Exit");
				System.out.println("Subtotal: " + moneyFormat.format(subtotal));
				String input;
				boolean goodInput = false;
				while (!goodInput) // while the user hasn't typed a valid menu selection
				{
					System.out.print("Your selection: ");
					input = sc.nextLine().trim();
					switch (input) {
					case "1":
						subtotal += getOptions("Regular Coffee", 7.99, "cream", 0.1, "sugar", 0.15);
						goodInput = true;
						break;
					case "2":
						subtotal += getOptions("Breakfast Croissant", 5.99, "ham", 0.5, "cheese", 0.25);
						goodInput = true;
						break;
					case "9":
						showTotal(subtotal);
						goodInput = true;
						finishedWithCustomer = true;
						break;
					case "0":
						System.out.println("\nGoodbye!");
						System.exit(0);
					default:
						System.out.println("Error: Invalid input");
					}
				}
			}
		}
	}

	/**
	 * Offers the user 2 options and calculates the total item price based on the
	 * selected options.
	 *
	 * @param itemName  The name of the item.
	 * @param itemPrice The starting price of the item.
	 * @param opt1Name  The first option.
	 * @param opt1Price The price of the first option.
	 * @param opt2Name  The second option.
	 * @param opt2Price The price of the second option.
	 * @return The total price of the item based on the selected options.
	 */
	public static double getOptions(String itemName, double itemPrice, String opt1Name, double opt1Price,
			String opt2Name, double opt2Price) {
		System.out.println();
		System.out.println(itemName);
		boolean goodInput = false;
		while (!goodInput) // while we don't have good input for option 1
		{
			System.out.print("Do you want " + opt1Name + " for " + moneyFormat.format(opt1Price) + " more (y/n)? ");
			String input = sc.nextLine().trim().toLowerCase();
			if (input.startsWith("y")) {
				itemPrice += opt1Price;
				goodInput = true;
			} else if (input.startsWith("n")) {
				goodInput = true;
			} else {
				System.out.println("Error: Invalid input");
			}
		}
		goodInput = false;
		while (!goodInput) // while we don't have good input for option 2
		{
			System.out.print("Do you want " + opt2Name + " for " + moneyFormat.format(opt2Price) + " more (y/n)? ");
			String input = sc.nextLine().trim().toLowerCase();
			if (input.startsWith("y")) {
				itemPrice += opt2Price;
				goodInput = true;
			} else if (input.startsWith("n")) {
				goodInput = true;
			} else {
				System.out.println("Error: Invalid input");
			}
		}
		System.out.println("Adding " + itemName + " for " + moneyFormat.format(itemPrice) + ".\n");
		return itemPrice;
	}

	/**
	 * Shows the subtotal, tax, and total to the user.
	 *
	 * @param subtotal The subtotal to start with in the calculations.
	 */
	public static void showTotal(double subtotal) {
		System.out.println();
		System.out.println("Subtotal:\t" + moneyFormat.format(subtotal));
		System.out.println("Tax (10%):\t" + moneyFormat.format(subtotal * 0.1));
		System.out.println("Total:\t\t" + moneyFormat.format(subtotal * 1.1));
		System.out.println("Please have the customer pay " + moneyFormat.format(subtotal * 1.1) + ".  Thank you!");
		System.out.println();
	}

}
