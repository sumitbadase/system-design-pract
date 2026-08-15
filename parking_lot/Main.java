package parking_lot;

public class Main {
    public static void main(String[] args) {
         PricingStrategy pricingStrategy =
                new HourlyPricingStrategy();
         ParkingLot parkingLot =
                new ParkingLot(
                        "Pune Parking",
                        pricingStrategy
                );
        ParkingFloor floor1 =
                new ParkingFloor(1);

        floor1.addParkingSpot(
                new MotorcycleSpot(1)
        );

        floor1.addParkingSpot(
                new CompactSpot(2)
        );

        floor1.addParkingSpot(
                new CompactSpot(3)
        );

        floor1.addParkingSpot(
                new LargeSpot(4)
        );
        parkingLot.addFloor(floor1);
        Vehicle car =
                new Car("MH12AB1234");

        Ticket ticket =
                parkingLot.parkVehicle(car);
        System.out.println(
                "Ticket ID: " + ticket.getTicketId()
        );

        System.out.println(
                "Spot: " + ticket.getParkingSpot().getSpotId()
        );

         // Car exits
        double price =
                parkingLot.exitVehicle(
                        ticket.getTicketId()
                );

        System.out.println(
                "Parking fee: " + price
        );
    }
}
