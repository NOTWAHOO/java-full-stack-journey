

public class UPIPayment extends PaymentMethod
{
	private String upiId;

	public UPIPayment(String upiId) {
		super();
		this.upiId = upiId;
	}
	@Override
	public void proccessPayment(double amount)
	{
		System.out.println("Processing UPI payment of Rs. " +amount);
		System.out.println("Routing to VPA : " + upiId + "(zero platform fee applied)");
	}
	

}
