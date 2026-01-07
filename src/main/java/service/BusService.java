package service;

import model.Bus;
import repository.BusRepository;

import java.util.List;

public class BusService {

    private BusRepository busRepository = new BusRepository();

    public void addBus(Bus bus) {
        busRepository.addBus(bus);
    }

    public void viewAllBuses() {
        List<Bus> buses = busRepository.getAllBuses();
        if (buses.isEmpty()) {
            System.out.println("No buses available.");
            return;
        }
        for (Bus b : buses) {
            System.out.println(
                    b.getId() + " | " + b.getName() + " | " +
                    b.getSource() + " -> " + b.getDestination() +
                    " | Seats: " + b.getSeats()
            );
        }
    }

    public Bus getBusById(int id) {
        return busRepository.getBusById(id);
    }

    public void updateSeats(int busId, int seats) {
        busRepository.updateSeats(busId, seats);
    }
}
