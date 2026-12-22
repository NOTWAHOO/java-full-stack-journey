class DeliveryOrder
{
	public void calculateDeliveryFee(double orderAmount)
	{
		System.out.println("Fee : Rs. 50.0 ");
	}
}

class PrimeOrder extends DeliveryOrder
{
	@Override
	public void calculateDeliveryFee(double orderAmount)
	{
		System.out.println("Prime Member Delivery Fee : Rs. 0.0 ");
	}
}
class ExpressOrder extends DeliveryOrder
{
	@Override
	public void calculateDeliveryFee(double orderAmount)
	{
		System.out.println(" Express Member Delivery Fee : Rs. 120.0 ");
	}
}


public class DriverDelhivery {

	public static void main(String[] args) {
		DeliveryOrder order1 = new PrimeOrder();
		DeliveryOrder order2 = new ExpressOrder();
		
		order1.calculateDeliveryFee(999.0);
		order2.calculateDeliveryFee(999.0);

	}

}
