package parking_lot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class ParkingLot {
    private final String name;
    private final List<ParkingFloor> floors;
    private final Map<String, Ticket> activeTickets;
    private final PricingStrategy pricingStrategy;

    public ParkingLot(String name, PricingStrategy pricingStrategy){
        this.name = name;
        this.floors = new ArrayList<>();
        this.activeTickets = new HashMap<>();
        this.pricingStrategy = pricingStrategy;
    }


    public void addFloor(ParkingFloor floor) {
        floors.add(floor);
    }

    public Ticket parkVehicle(Vehicle vehicle){
        for(ParkingFloor floor : floors){
            Optional<ParkingSpot> spot = floor.findAvailableSpot(vehicle);
            
            if(spot.isPresent()){
                ParkingSpot parkingSpot = spot.get();
                parkingSpot.parkVehicle(vehicle);
                String ticketId = UUID.randomUUID().toString();
                Ticket ticket = new Ticket(ticketId, vehicle, parkingSpot, floor.getFloorNumber());
                activeTickets.put(ticketId, ticket);
                return ticket;
            }
        }
        throw new IllegalStateException(
                "No parking spot available"
        );
    }

    public double exitVehicle(String ticketId){
        Ticket ticket = activeTickets.get(ticketId);
        if(ticket == null){
            throw new IllegalArgumentException(
                    "Invalid ticket"
            );
        }
        ticket.closeTicket();
        double price = pricingStrategy.calculatePrice(ticket);
        ticket.getParkingSpot().removeVehicle();
        return price;
    }
}
