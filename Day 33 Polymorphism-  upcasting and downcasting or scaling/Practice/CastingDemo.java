public class CastingDemo {
	

	private static final FlightBooking b = null;

	public static void main(String[] args) {
		TicketBooking[] bookings = { new FlightBooking("Bhubaneswar to Banglore"),
									new TrainBooking("Rayagada to Bhubaneswar")};
		
		for (TicketBooking b : bookings)
			b.bookTicket();
		
		if (b instanceof FlightBooking)
		{
			FlightBooking f = (FlightBooking) b;
			f.selectWindowSeat();
		}
		else if (b instanceof TrainBooking)
		{
			TrainBooking t = (TrainBooking) b;
			t.selectBerth();		
		}
		System.out.println("----------------------------");
		}
 	}


