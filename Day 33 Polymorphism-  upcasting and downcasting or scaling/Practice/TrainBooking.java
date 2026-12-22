public class TrainBooking extends TicketBooking {

	public TrainBooking(String route) {
		super(route);
		// TODO Auto-generated constructor stub
	}
	@Override
	public void bookTicket()
	{
		System.out.println("Booking Train for : " + route);
	}
	public void selectBerth()
	{
		System.out.println("Lower berth selected!");
	}
	
}
