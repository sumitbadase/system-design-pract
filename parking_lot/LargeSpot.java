package parking_lot;

class LargeSpot extends ParkingSpot {

    public LargeSpot(int spotId) {
        super(spotId, SpotType.LARGE);
    }

    @Override
    protected boolean canFitVehicle(Vehicle vehicle) {
        return true;
    }
}
