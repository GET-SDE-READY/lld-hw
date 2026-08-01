package models;

import java.time.LocalDateTime;

public class Ticket {
    public Vehicle vehicle;
    public LocalDateTime entryTime;
    public int FloorNumber;
    public int slotId;

    public Ticket(Vehicle vehicle, LocalDateTime entryTime, int floorNumber, int slotId) {
        this.vehicle = vehicle;
        this.entryTime = entryTime;
        FloorNumber = floorNumber;
        this.slotId = slotId;
    }
    public Vehicle getVehicle() {
        return vehicle;
    }
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
    public LocalDateTime getEntryTime() {
        return entryTime;
    }
    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }
    public int getFloorNumber() {
        return FloorNumber;
    }
    public void setFloorNumber(int floorNumber) {
        FloorNumber = floorNumber;
    }
    public int getSlotId() {
        return slotId;
    }
    public void setSlotId(int slotId) {
        this.slotId = slotId;
    }
    
    

    
}
