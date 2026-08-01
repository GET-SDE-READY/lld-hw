package models;

import java.util.ArrayList;
import java.util.List;


public class ParkingLot {
    
    List<ParkingFloor> parkingFloorList;
    List<Ticket> tickets;

    public ParkingLot(List<ParkingFloor> parkingFloorList) {
        this.parkingFloorList = parkingFloorList;
        this.tickets = new ArrayList<>();
    }

    public List<ParkingFloor> getParkingFloorList() {
        return parkingFloorList;
    }

    public void setParkingFloorList(List<ParkingFloor> parkingFloorList) {
        this.parkingFloorList = parkingFloorList;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }
    
}
