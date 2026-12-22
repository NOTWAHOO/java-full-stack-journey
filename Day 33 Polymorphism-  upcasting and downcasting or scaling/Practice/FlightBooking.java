public class FlightBooking extends TicketBooking{

	public FlightBooking(String route) {
		super(route);
	}
	@Override
	public void bookTicket()
	{
		System.out.println("Booking Flight for : " + route);
		
	}
	public void selectWindowSeat()
	{
		System.out.println("Window seat 12A selected!");
	}

}
