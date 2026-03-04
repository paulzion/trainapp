package TrainApp;

public class TrainApp {
    public static void main(String[] args) {
        TicketLogic southernRailways = new TicketLogic();

        Passenger p1 = new Passenger("Paul Zion", 23, "Male");
        Passenger p2 = new Passenger("John Doe", 65, "Male"); // Senior citizen

        System.out.println("Initiating booking process...\n");
        
        southernRailways.bookTicket(p1, "Chennai Central");
        southernRailways.bookTicket(p2, "Madurai Junction");
        
        System.out.println("All transactions completed.");
    }
}