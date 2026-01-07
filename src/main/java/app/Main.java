import model.Bus;
import service.BusService;
import service.BookingService;
import repository.BookingRepository;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BusService busService = new BusService();
        BookingRepository bookingRepository = new BookingRepository();
        BookingService bookingService =
                new BookingService(bookingRepository, busService);

        while (true) {
            System.out.println("\n===== BUS TICKET RESERVATION SYSTEM =====");
            System.out.println("1. Add Bus");
            System.out.println("2. View All Buses");
            System.out.println("3. Book Ticket");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Bus ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Bus Name: ");
                    String name = sc.nextLine();

                    System.out.print("Source: ");
                    String source = sc.nextLine();

                    System.out.print("Destination: ");
                    String destination = sc.nextLine();

                    System.out.print("Total Seats: ");
                    int seats = sc.nextInt();

                    busService.addBus(new Bus(id, name, source, destination, seats));
                    System.out.println("Bus added successfully!");
                    break;

                case 2:
                    busService.viewAllBuses();
                    break;

                case 3:
                    System.out.print("Bus ID: ");
                    int busId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Passenger Name: ");
                    String passenger = sc.nextLine();

                    System.out.print("Seats to book: ");
                    int seatCount = sc.nextInt();

                    bookingService.bookTicket(busId, passenger, seatCount);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
