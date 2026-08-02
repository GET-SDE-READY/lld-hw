package parking.spots;

import enums.SpotType;
import enums.VehicleType;
import vehicles.Vehicle;

public class CompactSpot extends ParkingSpot {
    public CompactSpot(String spotId) { super(spotId, SpotType.COMPACT); }

    @Override
    public boolean canFitVehicle(Vehicle vehicle) {
        return vehicle.getVehicleType() == VehicleType.MOTORCYCLE ||
                vehicle.getVehicleType() == VehicleType.CAR;
    }
}
