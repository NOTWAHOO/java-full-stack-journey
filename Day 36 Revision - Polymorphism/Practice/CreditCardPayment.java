

public class CreditCardPayment extends PaymentMethod {
	private String cardNumber;

	public CreditCardPayment(String cardNumber) {
		super();
		this.cardNumber = cardNumber;
	}

	@Override
	public void proccessPayment(double amount) {
		double surcharge = amount * 0.02;
		double total = amount + surcharge;
		System.out.println(
				"Proccessing Credit Card payment via card endign in " + cardNumber.substring(cardNumber.length() - 4));
		System.out.println("Base Amount : Rs. " + amount + "| Surcharge (2%) Rs. " + surcharge);
		System.out.println("Final debited amount : Rs. " + total);
	}

}
