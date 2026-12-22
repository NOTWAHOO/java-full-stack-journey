
public class DriverBooking {
	public static void main(String[] args) {
		TicketBooking booking [] = {	new FlightBooking("Bhubansewar to Bangalore"),
									new TrainBooking("Rayagda to Bhubaneswat")};
		for (int i = 0; i < booking.length; i++)
		{
		booking[i].bookTicket();
		booking[i].bookTicket(3);
		booking[i].bookTicket(2, "FLYHIGH");
		}
		System.out.println();
	}
}
