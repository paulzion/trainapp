package TrainApp;

public class TicketLogic {
    private int availableSeats = 50;
    private final double BASE_FARE = 450.0;

    public void bookTicket(Passenger p, String destination) {
        if (availableSeats > 0) {
            double finalFare = calculateFare(p.getAge());
            availableSeats--;
            
            System.out.println("--- Ticket Confirmed ---");
            System.out.println("Passenger: " + p.getName());
            System.out.println("Destination: " + destination);
            System.out.println("Fare Charged: ₹" + finalFare);
            System.out.println("Remaining Seats: " + availableSeats);
            System.out.println("------------------------\n");
        } else {
            System.out.println("Booking Failed: No seats available for " + destination);
        }
    }

    private double calculateFare(int age) {
        // Simple logic: Seniors (60+) get 50% off
        if (age >= 60) {
            return BASE_FARE * 0.5;
        }
        return BASE_FARE;
    }
}