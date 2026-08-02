package entity;

import enums.TicketStatus;
import parking.spots.ParkingSpot;
import strategy.FeeCalculationStrategy;
import strategy.HourlyFeeCalculationStrategyImpl;
import vehicles.Vehicle;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {
    private static ParkingLot instance;
    private final String name;
    private final List<Level> levels;
    private final Map<String, ParkingTicket> activeTickets;
    private FeeCalculationStrategy feeStrategy;

    private ParkingLot(String name, List<Level> levels) {
        this.name = name;
        this.levels = levels;
        this.activeTickets = new HashMap<>(); // Standard HashMap (non-thread-safe)
        this.feeStrategy = new HourlyFeeCalculationStrategyImpl();
    }

    public static ParkingLot getInstance(String name, List<Level> levels) {
        if (instance == null) {
            instance = new ParkingLot(name, levels);
        }
        return instance;
    }

    public ParkingTicket parkVehicle(Vehicle vehicle) {
        for (Level level : levels) {
            ParkingSpot spot = level.findAvailableSpot(vehicle);
            if (spot != null && spot.assignVehicle(vehicle)) {
                ParkingTicket ticket = new ParkingTicket(vehicle, spot);
                activeTickets.put(ticket.getTicketId(), ticket);
                System.out.println("Vehicle " + vehicle.getLicensePlate() +
                        " parked at spot " + spot.getSpotId() +
                        ". Ticket ID: " + ticket.getTicketId());
                return ticket;
            }
        }
        System.out.println("No available spot for vehicle: " + vehicle.getLicensePlate());
        return null;
    }

    public double unparkVehicle(String ticketId) {
        ParkingTicket ticket = activeTickets.get(ticketId);
        if (ticket == null || ticket.getStatus() != TicketStatus.ACTIVE) {
            throw new IllegalArgumentException("Invalid or inactive ticket ID.");
        }

        ticket.getAssignedSpot().removeVehicle();
        double fee = feeStrategy.calculateFee(ticket);
        ticket.markPaid(fee);
        activeTickets.remove(ticketId);

        System.out.println("Vehicle " + ticket.getVehicle().getLicensePlate() +
                " unparked from spot " + ticket.getAssignedSpot().getSpotId() +
                ". Total Fee: $" + fee);
        return fee;
    }

    public void setFeeStrategy(FeeCalculationStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
    }
}
