package model;

public class Bus {

    private int busId;
    private String name;
    private String source;
    private String destination;
    private int seats;

    public Bus(int busId, String name, String source, String destination, int seats) {
        this.busId = busId;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.seats = seats;
    }

    // Getters
    public int getId() {
        return busId;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public int getSeats() {
        return seats;
    }

    // Setter (used when seats are updated)
    public void setSeats(int seats) {
        this.seats = seats;
    }
}
