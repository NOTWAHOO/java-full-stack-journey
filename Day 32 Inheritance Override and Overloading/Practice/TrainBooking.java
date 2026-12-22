public class TrainBooking extends TicketBooking
{

	public TrainBooking(String route) {
		super(route);
	}
	 @Override
	 public double bookTicket()
	 {
		 return 850.0;
	 }
	 @Override
	 public double bookTicket(int seats)
	 {
		 return seats * 850.0;
	 }
}
