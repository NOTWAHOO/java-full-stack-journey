

public class DriverPayment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PaymentMethod payment = new UPIPayment("stephensabar@sbi");
		PaymentMethod payment1 = new CreditCardPayment("748945487984213");
		
		System.out.println("\n--- Payment 1 ---");
		payment.proccessPayment(1500.0);
		
		System.out.println("\n--- Payment 2 ---");
		payment1.proccessPayment(5000.0);

	}

}
