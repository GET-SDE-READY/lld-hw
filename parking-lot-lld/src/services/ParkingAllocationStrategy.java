package services;

import java.time.LocalDateTime;

import models.ParkingFloor;
import models.ParkingSpace;
import models.Ticket;
import models.Vehicle;

public class ParkingAllocationStrategy {
    
    ParkingLotImpl parkingLotImpl;

    public ParkingAllocationStrategy(ParkingLotImpl parkingFloorList){
        this.parkingLotImpl = parkingFloorList;
    } 
    
    public Ticket getAvailableSlot(Vehicle vehicle){
        
        for(ParkingFloor floor : this.parkingLotImpl.getParkingLot().getParkingFloorList()){
            if(!this.parkingLotImpl.getParkingFloorImpl().checkIsFull(floor.getFloorNumber())){
                for(ParkingSpace space : floor.getParkingSpaceList()){
                    if(space.getSlotType() == vehicle.getVehicleType()){
                        this.parkingLotImpl.getParkingFloorImpl().park(space);
                        Ticket t = new  Ticket(vehicle, LocalDateTime.now(), floor.getFloorNumber(), space.getSlotId());
                        this.parkingLotImpl.getParkingLot().getTickets().add(t);
                        return t;
                    }
                }
            }
        }
        return null;
    }
}
