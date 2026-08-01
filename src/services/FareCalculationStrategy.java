package services;

import java.time.Duration;
import java.time.LocalDateTime;

import models.ParkingFloor;
import models.ParkingSpace;
import models.Ticket;

public class FareCalculationStrategy {
    double standard_base_rate = 30;
    
    ParkingLotImpl parkingLotImpl;


    public FareCalculationStrategy(ParkingLotImpl parkingLotImpl){
        this.parkingLotImpl = parkingLotImpl;

    }
    private boolean isTicketValid(Ticket ticket){
        for(Ticket t: this.parkingLotImpl.getParkingLot().getTickets()){
            if(t.getFloorNumber() == ticket.getFloorNumber() && ticket.getSlotId() == ticket.getSlotId()){
                return true;
            }
        }
        return false;
    }

    public double getFare(Ticket ticket){
        if(!isTicketValid(ticket)){
            return -1;
        }
        for(ParkingFloor floor : this.parkingLotImpl.getParkingLot().getParkingFloorList()){
            if(floor.getFloorNumber() == ticket.getFloorNumber()){
                for(ParkingSpace space: floor.getParkingSpaceList()){
                    if(space.getSlotId() == ticket.getSlotId()){
                        this.parkingLotImpl.getParkingLot().getTickets().remove(ticket);
                        this.parkingLotImpl.getParkingFloorImpl().unPark(space);
                        break;
                    }
                }
                break;
            }
        }

        LocalDateTime startTime = ticket.getEntryTime();
        LocalDateTime now = LocalDateTime.now();
        long hours = Duration.between(startTime, now).toHours();
        if(hours == 0){
            return standard_base_rate;
        }
        return hours*standard_base_rate;
        
    }

}
