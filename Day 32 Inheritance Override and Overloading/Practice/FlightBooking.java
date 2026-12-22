public class FlightBooking extends TicketBooking
{
	public FlightBooking(String route) {
		super(route);
	}

	@Override
	public double bookTicket()
	{
		System.out.println("1 flight ticket costs Rs. 4500.0");
		return 0.0;
	}
	
	@Override
	public double bookTicket(int seats)
	{
		System.out.println("1 flight ticket costs Rs. 4500.0");
		return seats * (4500.0 + 300.0);
	}
	@Override
	public double bookTicket(int seats, String promoCode) {
	    double total = seats * 4800.0;
	    if ("FLYHIGH".equals(promoCode)) {
	        System.out.println("Flat Rs. 1000 off applied!");
	        total -= 1000.0;
	    }
	    return total;
	}	
}
