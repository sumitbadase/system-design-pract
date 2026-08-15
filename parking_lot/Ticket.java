package parking_lot;

import java.time.LocalDateTime;

public class Ticket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;
    private final int floorNumber;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public Ticket(
            String ticketId,
            Vehicle vehicle,
            ParkingSpot parkingSpot,
            int floorNumber) {

        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.floorNumber = floorNumber;
        this.entryTime = LocalDateTime.now();
    }

    public void closeTicket(){
        this.exitTime = LocalDateTime.now();
    }

     public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public String getTicketId() {
        return ticketId;
    }
}
