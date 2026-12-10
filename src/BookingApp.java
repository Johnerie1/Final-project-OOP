
import java.util.Scanner;

public class BookingApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create seats
        Seat[] seats = {
            new RegularSeat("A1", 200),
            new RegularSeat("A2", 200),
            new RegularSeat("A3", 200),
            new RegularSeat("A4", 200),
            new RegularSeat("A5", 200),

            new VipSeat("B1", 300),
            new VipSeat("B2", 300),
            new VipSeat("B3", 300),
            new VipSeat("B4", 300),
            new VipSeat("B5", 300)
        };

        // Create event
        Event event = new Event(
            "School Concert",
            "December 15, 2026",
            "6:00 PM",
            seats
        );

        int choice = 0;

        // Main menu
        while (choice != 3) {

            System.out.println("\n=== TICKET BOOKING SYSTEM ===");
            System.out.println("Event: " + event.getName());
            System.out.println("Date: " + event.getDate());
            System.out.println("Time: " + event.getTime());

            System.out.println("\n1. View Seats");
            System.out.println("2. Book Seats");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            if (input.hasNextInt()) {
                choice = input.nextInt();
            } else {
                System.out.println("Invalid input! Enter a number.");
                input.next();
                continue;
            }

            switch (choice) {

                case 1:
                    viewSeats(event.getSeats());
                    break;

                case 2:
                    bookSeats(event, input);
                    break;

                case 3:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        input.close();
    }

    // Display all seats
    public static void viewSeats(Seat[] seats) {

        System.out.println("\n=== AVAILABLE SEATS ===");

        for (int i = 0; i < seats.length; i++) {

            System.out.println("Seat Number: " + seats[i].getNumber());
            System.out.println("Seat Type: " + seats[i].getType());
            System.out.println("Price: PHP " + seats[i].getPrice());
            System.out.println("Status: " + seats[i].getStatus());

            System.out.println("----------------------");
        }
    }

    // Book seats
    public static void bookSeats(Event event, Scanner input) {

        System.out.println("\n=== BOOK SEATS ===");
        System.out.println("Enter 0 when finished.");

        Seat[] selectedSeats = new Seat[event.getSeats().length];
        int count = 0;

        while (true) {

            System.out.print("Choose seat (example A1): ");
            String seatNumber = input.next();

            if (seatNumber.equals("0")) {
                break;
            }

            Seat seat = event.findSeat(seatNumber);

            if (seat == null) {
                System.out.println("Seat does not exist!");
            }
            else if (seat.isBooked()) {
                System.out.println("Seat is already booked!");
            }
            else {

                boolean duplicate = false;

                for (int i = 0; i < count; i++) {

                    if (selectedSeats[i] == seat) {
                        duplicate = true;
                    }
                }

                if (duplicate) {
                    System.out.println("You already selected this seat!");
                }
                else {
                    selectedSeats[count] = seat;
                    count++;

                    System.out.println("Seat added!");
                }
            }
        }

        if (count == 0) {
            System.out.println("No seats selected. Booking cancelled.");
            return;
        }

        double total = 0;

        System.out.println("\n=== BOOKING SUMMARY ===");
        System.out.println("Event: " + event.getName());
        System.out.println("Date: " + event.getDate());
        System.out.println("Time: " + event.getTime());

        for (int i = 0; i < count; i++) {

            Bookable bookableSeat = selectedSeats[i];
            bookableSeat.book();

            System.out.println(
                selectedSeats[i].getNumber()
                + " - " + selectedSeats[i].getType()
                + " - PHP " + selectedSeats[i].getPrice()
            );

            total = total + selectedSeats[i].getPrice();
        }

        System.out.println("----------------------");
        System.out.println("Total: PHP " + total);
        System.out.println("Booking successful!");
    }
}
