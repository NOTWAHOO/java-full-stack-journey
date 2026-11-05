

public class DriverIDiscount {
	public static void main(String[] args) {
		//IDiscount discount = new IDiscount(); // interface class cannot be created new object
		IDiscount discount = new FlightBooking(); // but can call child class
		int result = discount.calculateDiscount(200, 10);
		System.out.println(result);
	}

}
