package model;

public class Booking {

    private int bookingId;
    private int busId;
    private String passengerName;
    private int seats;

    public Booking(int bookingId, int busId, String passengerName, int seats) {
        this.bookingId = bookingId;
        this.busId = busId;
        this.passengerName = passengerName;
        this.seats = seats;
    }

    // Getters
    public int getBookingId() {
        return bookingId;
    }

    public int getBusId() {
        return busId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public int getSeats() {
        return seats;
    }
}
