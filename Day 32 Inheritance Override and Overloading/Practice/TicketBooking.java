public class TicketBooking {
	
	String route;

	public TicketBooking(String route) {
		super();
		this.route = route;
	}
	
	public double bookTicket(int seats)
	{
		System.out.println(" Books 1 standard ticket at a generic price of Rs. 500");
		return seats * 500.0;
	}
	
	public double bookTicket(int seats, String promoCode)
	{
		double baseCost = seats * 500.0;
		if ("SAVE10".equals(promoCode)) {
		    return baseCost - (baseCost * 0.10); // 10% off
		}
		return baseCost;
			
	}

	public double bookTicket() {
		// TODO Auto-generated method stub
		return 0;
	}

}
