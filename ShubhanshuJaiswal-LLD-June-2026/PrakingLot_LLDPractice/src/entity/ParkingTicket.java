package entity;

import enums.TicketStatus;
import parking.spots.ParkingSpot;
import vehicles.Vehicle;

import java.time.LocalDateTime;
import java.util.UUID;

public class ParkingTicket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot assignedSpot;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double amount;
    private TicketStatus status;

    public ParkingTicket(Vehicle vehicle, ParkingSpot assignedSpot) {
        this.ticketId = "TKT-" + UUID.randomUUID().toString().substring(0, 8);
        this.vehicle = vehicle;
        this.assignedSpot = assignedSpot;
        this.entryTime = LocalDateTime.now();
        this.status = TicketStatus.ACTIVE;
    }

    public void markPaid(double amount) {
        this.amount = amount;
        this.exitTime = LocalDateTime.now();
        this.status = TicketStatus.PAID;
    }

    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSpot getAssignedSpot() { return assignedSpot; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime() { return exitTime; }
    public double getAmount() { return amount; }
    public TicketStatus getStatus() { return status; }
}
