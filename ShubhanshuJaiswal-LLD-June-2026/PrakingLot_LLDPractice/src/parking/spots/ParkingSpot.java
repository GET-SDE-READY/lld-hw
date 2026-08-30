package parking.spots;

import enums.SpotType;
import vehicles.Vehicle;

public abstract class ParkingSpot {
    private final String spotId;
    private final SpotType spotType;
    private boolean isOccupied = false;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
    }

    public abstract boolean canFitVehicle(Vehicle vehicle);

    public boolean assignVehicle(Vehicle vehicle) {
        if (isOccupied || !canFitVehicle(vehicle)) {
            return false;
        }
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
        return true;
    }

    public void removeVehicle() {
        this.parkedVehicle = null;
        this.isOccupied = false;
    }

    public boolean isOccupied() { return isOccupied; }
    public String getSpotId() { return spotId; }
    public SpotType getSpotType() { return spotType; }
    public Vehicle getParkedVehicle() { return parkedVehicle; }
}
