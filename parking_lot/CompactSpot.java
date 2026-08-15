package parking_lot;

class CompactSpot extends ParkingSpot {

    public CompactSpot(int spotId) {
        super(spotId, SpotType.COMPACT);
    }

    @Override
    protected boolean canFitVehicle(Vehicle vehicle) {
        return vehicle.getType() == VehicleType.MOTORCYCLE
                || vehicle.getType() == VehicleType.CAR;
    }
}
