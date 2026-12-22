public class TicketBooking {
	String route;

	public TicketBooking(String route) {
		super();
		this.route = route;
	}
	
	public void bookTicket()
	{
		System.out.println("Booking standard ticket for : " + route);
	}

}
