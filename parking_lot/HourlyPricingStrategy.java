package parking_lot;

import java.time.Duration;
import java.time.LocalDateTime;

class HourlyPricingStrategy implements PricingStrategy {

    @Override
    public double calculatePrice(Ticket ticket) {

        LocalDateTime exitTime = ticket.getExitTime();

        long hours = Duration.between(
                ticket.getEntryTime(),
                exitTime
        ).toHours();

        // Minimum one hour
        hours = Math.max(1, hours);

        switch (ticket.getVehicle().getType()) {

            case MOTORCYCLE:
                return hours * 20;

            case CAR:
                return hours * 40;

            case TRUCK:
                return hours * 60;

            default:
                throw new IllegalArgumentException(
                        "Unknown vehicle type"
                );
        }
    }
}
