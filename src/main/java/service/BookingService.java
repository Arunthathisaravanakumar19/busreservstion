package service;

import model.Booking;
import model.Bus;
import repository.BookingRepository;

public class BookingService {

    private BookingRepository bookingRepository;
    private BusService busService;
    private static int bookingCounter = 1;

    public BookingService(BookingRepository bookingRepository, BusService busService) {
        this.bookingRepository = bookingRepository;
        this.busService = busService;
    }

    public void bookTicket(int busId, String passenger, int seats) {

        Bus bus = busService.getBusById(busId);

        if (bus == null) {
            System.out.println("Bus not found!");
            return;
        }

        if (bus.getSeats() < seats) {
            System.out.println("Not enough seats available!");
            return;
        }

        int newSeats = bus.getSeats() - seats;
        busService.updateSeats(busId, newSeats);

        Booking booking = new Booking(
                bookingCounter++,
                busId,
                passenger,
                seats
        );

        bookingRepository.addBooking(booking);
        System.out.println("Ticket booked successfully!");
    }
}
