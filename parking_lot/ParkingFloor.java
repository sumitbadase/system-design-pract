package parking_lot;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class ParkingFloor{
    private final int floorNumber;
    private final List<ParkingSpot> parkingSpots;

    public ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.parkingSpots = new ArrayList<>();
    }

    public void addParkingSpot(ParkingSpot spot) {
        parkingSpots.add(spot);
    }

    public Optional<ParkingSpot> findAvailableSpot(Vehicle vehicle){
        return parkingSpots.stream()
                        .filter(ParkingSpot::isAvailable)
                        .filter(spot -> spot.canFitVehicle(vehicle))
                        .findFirst(); 
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public long getAvailableSpots(){
        return parkingSpots.stream()
                        .filter(ParkingSpot::isAvailable)
                        .count();
    }
}