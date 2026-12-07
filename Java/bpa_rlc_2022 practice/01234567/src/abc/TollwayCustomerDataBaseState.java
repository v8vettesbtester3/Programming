// 01234567

package abc;

import java.util.*;
import java.text.NumberFormat;
import java.io.*;

/**
 * Driver class, used to run the program.
 */
public class TollwayCustomerDataBaseState {

	/**
	 * Starts the program and reads the input file.
	 * @param args
	 */
	public static void main(String args[]) {
		// Open the customer data file.
		BufferedReader in = getReader("Names.txt");

		// Create a list to hold Customer objects.
		ArrayList<Customer> customers = new ArrayList<Customer>();
		
		// Read the first Customer
		Customer cust = readCustomer(in);
		customers.add(cust);
		
		// Continue reading Customers until the end of the file.
		while (cust != null) {
			cust = readCustomer(in);
			if (cust != null) {
				customers.add(cust);
			}
		}
		System.out.println("There are "+customers.size()+" customers.");
		for (Customer c: customers) {
			System.out.println(c.getInfo());
		}
	}

	/**
	 * Reads a line from the input file, creates, fills and returns a
	 * Customer object.
	 * 
	 * @param in
	 * @return Customer object
	 */
	private static Customer readCustomer(BufferedReader in) {
		
		String line = "";
		String[] data;
		
		try {
			line = in.readLine();
		} catch (IOException e) {
			System.out.println("I/O Error.");
			System.exit(0);
		}
		
		
		if (line == null) {
			return null;
		}
		else 
		{
			data = line.split(",");
			
			String Fname = data[0];
			String Lname = data[1];
			Name name = new Name(Fname, Lname);
			
			String make = data[2];
			String model = data[3];
			String plates = data[4];
			CarInfo carinfo = new CarInfo(make, model, plates);
			
			double deposit = Double.parseDouble(data[5]);
			String creditcard = data[6];
			Payment payment = new Payment(deposit, creditcard);
			
			return new Customer(name, carinfo, payment);
		}
	}

	/**
	 * Opens the input file and reads one line
	 * 
	 * @param name
	 * @return Buffered reader connected to the named input file.
	 */
	private static BufferedReader getReader(String name) {
		BufferedReader in = null;
		try {
			File file = new File(name);
			in = new BufferedReader(new FileReader(file));
		}
		catch (FileNotFoundException e) {
			System.out.println("File does not exist.");
			System.exit(0);
		}
		return in;
	}

}

/**
 * Represents a customer record.
 * <p>
 * This class maintains the name, car information and payment information
 * for a given customer.
 * </p>
 * 
 * @author Mickey Mouse
 * @version 1.0
 */

//////Customer Attributes: Name, CarInfo, Payment
class Customer {
	private Name name;
	private CarInfo carinfo;
	private Payment payment;
	
	
	/**
	 * Constructs a new Customer object with specified customer information.
	 * 
	 * @param name
	 * @param carinfo
	 * @param payment
	 */
	public Customer(Name name, CarInfo carinfo, Payment payment) {
		super();
		this.name = name;
		this.carinfo = carinfo;
		this.payment = payment;
	}


/**
 * 
 * @return String giving the name, car information and payment information.
 */
	public String getInfo() {
		return name.getInfo() + "\n" + carinfo.getInfo() + "\n"
				+ payment.getInfo() + "\n";
	}

}

//////Name Attributes: first name, last name
/**
 * This class maintains the first and last name of a customer.
 */
class Name {
	private String Fname;
	private String Lname;

	/**
	 * Constructs a new Name object with the specifed first and last names.
	 * 
	 * @param fname
	 * @param lname
	 */
	public Name(String fname, String lname) {
		super();
		Fname = fname;
		Lname = lname;
	}

	/**
	 * 
	 * @return String representing the first and last names of the customer.
	 */
	public String getInfo() {
		return "Name: "+Fname+" "+Lname;
	}

}

//////CarInfo Attributes: make, model, license_plates
/**
 * This class maintains the car information, consisting of the make,
 * model and license number.
 */
class CarInfo {
private String make;
private String model;
private String plates;

/**
 * 
 * @return String representing the make, model and license plate number
 * of the car.
 */
	public String getInfo() {
		return "Car info: " + make + " " + model + " " + plates;
	}
	
	/**
	 * Constructs a CarInfo object with a specified car make, model and 
	 * payment information.
	 * 
	 * @param make
	 * @param model
	 * @param plates
	 */
	public CarInfo(String make, String model, String plates) {
		super();
		this.make = make;
		this.model = model;
		this.plates = plates;
	}

}

//////Payment Attributes: deposit, credit_card 
/**
 * This class maintains the car payment information consisting of
 * the deposit and credit card number.
 */
class Payment {
	private double deposit;
	private String creditcard;

	/**
	 * Constructs a new Payment object with specified deposit and
	 * credit card number.
	 * 
	 * @param deposit
	 * @param creditcard
	 */
	public Payment(double deposit, String creditcard) {
		super();
		this.deposit = deposit;
		this.creditcard = creditcard;
	}

	/**
	 * 
	 * @return Formatted string with the payment amount and credit card number.
	 */
	public String getInfo() {
		return String.format("payment: $%, .2f %s", deposit, creditcard);
	}

}
