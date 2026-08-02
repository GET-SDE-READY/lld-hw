package strategy;

import entity.ParkingTicket;
import java.time.Duration;
import java.time.LocalDateTime;


//hourly basis
public class HourlyFeeCalculationStrategyImpl implements  FeeCalculationStrategy{

    @Override
    public double calculateFee(ParkingTicket ticket) {
        LocalDateTime exitTime = ticket.getExitTime() != null ? ticket.getExitTime() : LocalDateTime.now();
        long hours = Math.max(1, Duration.between(ticket.getEntryTime(), exitTime).toHours());

        switch (ticket.getVehicle().getVehicleType()) {
            case MOTORCYCLE: return hours * 10.0;
            case CAR:
            case VAN:        return hours * 20.0;
            case TRUCK:      return hours * 40.0;
            default:         return hours * 15.0;
        }
    }
}
