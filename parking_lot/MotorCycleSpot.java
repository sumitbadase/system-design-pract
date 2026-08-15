package parking_lot;

class MotorcycleSpot extends ParkingSpot {

    public MotorcycleSpot(int spotId) {
        super(spotId, SpotType.MOTORCYCLE);
    }

    @Override
    protected boolean canFitVehicle(Vehicle vehicle) {
        return vehicle.getType() == VehicleType.MOTORCYCLE;
    }
}
