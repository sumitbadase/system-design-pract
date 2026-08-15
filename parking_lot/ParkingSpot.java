package parking_lot;

/**
 * ParkingSpot
 */
abstract class ParkingSpot {

    private final int spotId;
    private final SpotType spotType;

    private Vehicle vehicle;

    public ParkingSpot(int spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
    }

    public boolean isAvailable() {
        return vehicle == null;
    }

    public void parkVehicle(Vehicle vehicle) {

        if (!isAvailable()) {
            throw new IllegalStateException("Spot already occupied");
        }

        if (!canFitVehicle(vehicle)) {
            throw new IllegalArgumentException(
                    "Vehicle cannot fit in this spot"
            );
        }

        this.vehicle = vehicle;
    }

    public void removeVehicle() {
        this.vehicle = null;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getSpotId() {
        return spotId;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    protected abstract boolean canFitVehicle(Vehicle vehicle);
}
