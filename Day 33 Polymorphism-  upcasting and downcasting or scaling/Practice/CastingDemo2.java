class TicketBookings {
    String route;

    public TicketBookings(String route) {
        this.route = route;
    }

    public void bookTicket() {
        System.out.println("Booking standard ticket for: " + route);
    }
}

class FlightBookings extends TicketBooking {
    public FlightBookings(String route) {
        super(route);
    }

    @Override
    public void bookTicket() {
        System.out.println("Booking Flight for: " + route);
    }

    // Child-specific method (not in TicketBooking)
    public void selectWindowSeat() {
        System.out.println("Window seat 12A selected!");
    }
}

class TrainBookings extends TicketBooking {
    public TrainBookings(String route) {
        super(route);
    }

    @Override
    public void bookTicket() {
        System.out.println("Booking Train for: " + route);
    }

    // Child-specific method
    public void selectBerth() {
        System.out.println("Lower berth selected!");
    }
}

public class CastingDemo2 {
    public static void main(String[] args) {
        // 1. AUTO UPCASTING (Child -> Parent)
        TicketBooking[] bookings = {
            new FlightBooking("Bhubaneswar to Bangalore"),
            new TrainBooking("Rayagada to Bhubaneswar")
        };

        for (TicketBooking b : bookings) {
            // Runtime Polymorphism: calls the actual child's overridden method
            b.bookTicket();

            // 2. SAFE DOWNCASTING (Parent -> Child) using instanceof
            if (b instanceof FlightBooking) {
                FlightBooking f = (FlightBooking) b;
                f.selectWindowSeat();
            } else if (b instanceof TrainBooking) {
                TrainBooking t = (TrainBooking) b;
                t.selectBerth();
            }
            System.out.println("--------------------------------");
        }
    }
}